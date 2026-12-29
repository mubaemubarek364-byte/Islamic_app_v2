package com.example.alarm

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.content.res.AssetFileDescriptor
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioManager
import android.media.MediaPlayer
import android.media.ToneGenerator
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.PowerManager
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat
import com.example.MainActivity
import com.example.data.DhikrItem
import com.example.data.DhikrLibrary
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Plays authentic human-voice Arabic Hisn al-Muslim Azkar MP3 recordings
 * bundled offline in assets/dhikr/ — zero robotic TTS.
 */
class DhikrVoiceService : Service() {

    companion object {
        const val ACTION_SPEAK_NEXT = "com.example.ACTION_DHIKR_SPEAK_NEXT"
        const val ACTION_SPEAK_SINGLE = "com.example.ACTION_DHIKR_SPEAK_SINGLE"
        const val ACTION_STOP_DHIKR = "com.example.ACTION_DHIKR_STOP"
        const val EXTRA_DHIKR_ID = "extra_dhikr_id"
        const val EXTRA_IS_PREVIEW = "extra_is_preview"

        private const val CHANNEL_ID = "dhikr_voice_reminder_v2"
        private const val NOTIFICATION_ID = 7803
        private const val SAFETY_TIMEOUT_MS = 300_000L // 5 min (covers 90s recitation x 3)
        private const val REPEAT_GAP_MS = 700L

        private val _playingDhikrId = MutableStateFlow<Int?>(null)
        val playingDhikrId: StateFlow<Int?> = _playingDhikrId.asStateFlow()

        private val _isPlaying = MutableStateFlow(false)
        val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

        fun speakSingle(context: Context, dhikrId: Int? = null, isPreview: Boolean = true) {
            val intent = Intent(context, DhikrVoiceService::class.java).apply {
                action = if (dhikrId != null) ACTION_SPEAK_SINGLE else ACTION_SPEAK_NEXT
                if (dhikrId != null) putExtra(EXTRA_DHIKR_ID, dhikrId)
                putExtra(EXTRA_IS_PREVIEW, isPreview)
            }
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    context.startForegroundService(intent)
                } else {
                    context.startService(intent)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        fun stop(context: Context) {
            _playingDhikrId.value = null
            _isPlaying.value = false
            try {
                context.stopService(Intent(context, DhikrVoiceService::class.java))
            } catch (_: Exception) {
            }
        }
    }

    private var mediaPlayer: MediaPlayer? = null
    private var currentAfd: AssetFileDescriptor? = null
    private var wakeLock: PowerManager.WakeLock? = null
    private var audioManager: AudioManager? = null
    private var audioFocusRequest: AudioFocusRequest? = null
    private val mainHandler = Handler(Looper.getMainLooper())
    private var autoStopRunnable: Runnable? = null
    private var pendingReplayRunnable: Runnable? = null
    private var pendingStartRunnable: Runnable? = null
    private var remainingRepeats = 0
    private var currentItem: DhikrItem? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == ACTION_STOP_DHIKR) {
            stopAndFinish()
            return START_NOT_STICKY
        }

        val isPreview = intent?.getBooleanExtra(EXTRA_IS_PREVIEW, false) ?: false
        val requestedId = intent?.getIntExtra(EXTRA_DHIKR_ID, -1) ?: -1
        val item: DhikrItem = if (intent?.action == ACTION_SPEAK_SINGLE && requestedId > 0) {
            DhikrLibrary.findById(requestedId) ?: DhikrReminderScheduler.nextDhikrToPlay(this)
        } else {
            DhikrReminderScheduler.nextDhikrToPlay(this)
        }

        createNotificationChannel()
        val notification = buildNotification(item)
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                ServiceCompat.startForeground(
                    this,
                    NOTIFICATION_ID,
                    notification,
                    ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK
                )
            } else {
                startForeground(NOTIFICATION_ID, notification)
            }
        } catch (_: Exception) {
            try {
                startForeground(NOTIFICATION_ID, notification)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        acquireWakeLock()
        if (!isPreview) {
            gentleChimeAndVibrate()
        }

        val prefs = getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        val repeatCount = if (isPreview) {
            1
        } else {
            prefs.getInt(DhikrReminderScheduler.KEY_REPEAT_COUNT, 1).coerceIn(1, 3)
        }

        currentItem = item
        remainingRepeats = repeatCount
        _playingDhikrId.value = item.id
        _isPlaying.value = true

        pendingStartRunnable?.let { mainHandler.removeCallbacks(it) }
        pendingReplayRunnable?.let { mainHandler.removeCallbacks(it) }
        releasePlayer()

        val startDelayMs = if (isPreview) 50L else 380L
        pendingStartRunnable = Runnable {
            playAssetOnce(item)
        }.also {
            mainHandler.postDelayed(it, startDelayMs)
        }

        autoStopRunnable?.let { mainHandler.removeCallbacks(it) }
        autoStopRunnable = Runnable { stopAndFinish() }.also {
            mainHandler.postDelayed(it, SAFETY_TIMEOUT_MS)
        }

        return START_NOT_STICKY
    }

    private fun requestFocus() {
        try {
            val am = getSystemService(Context.AUDIO_SERVICE) as AudioManager
            audioManager = am
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val attrs = AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ALARM)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build()
                val req = AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK)
                    .setAudioAttributes(attrs)
                    .setOnAudioFocusChangeListener { /* let alarm recitation finish smoothly */ }
                    .build()
                audioFocusRequest = req
                am.requestAudioFocus(req)
            } else {
                @Suppress("DEPRECATION")
                am.requestAudioFocus(
                    null,
                    AudioManager.STREAM_ALARM,
                    AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK
                )
            }
        } catch (_: Exception) {
        }
    }

    private fun abandonFocus() {
        try {
            val am = audioManager ?: return
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                audioFocusRequest?.let { am.abandonAudioFocusRequest(it) }
            } else {
                @Suppress("DEPRECATION")
                am.abandonAudioFocus(null)
            }
        } catch (_: Exception) {
        }
        audioFocusRequest = null
    }

    private fun playAssetOnce(item: DhikrItem) {
        releasePlayer()
        requestFocus()
        try {
            val afd = assets.openFd(item.assetPath)
            currentAfd = afd
            val player = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_ALARM)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .build()
                )
                setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                isLooping = false
                setVolume(1.0f, 1.0f)
                setOnPreparedListener { mp ->
                    try {
                        _playingDhikrId.value = item.id
                        _isPlaying.value = true
                        mp.start()
                    } catch (_: Exception) {
                        stopAndFinish()
                    }
                }
                setOnCompletionListener {
                    remainingRepeats--
                    if (remainingRepeats > 0 && currentItem != null) {
                        val replayItem = currentItem!!
                        releasePlayer()
                        pendingReplayRunnable?.let { mainHandler.removeCallbacks(it) }
                        pendingReplayRunnable = Runnable {
                            playAssetOnce(replayItem)
                        }.also {
                            mainHandler.postDelayed(it, REPEAT_GAP_MS)
                        }
                    } else {
                        stopAndFinish()
                    }
                }
                setOnErrorListener { _, _, _ ->
                    stopAndFinish()
                    true
                }
                prepareAsync()
            }
            mediaPlayer = player
        } catch (e: Exception) {
            e.printStackTrace()
            stopAndFinish()
        }
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Voice Dhikr Reminders",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Authentic human-voice offline Arabic Azkar reminders"
                setSound(null, null)
                enableVibration(true)
                lockscreenVisibility = Notification.VISIBILITY_PUBLIC
            }
            manager.createNotificationChannel(channel)
        }
    }

    private fun buildNotification(item: DhikrItem): Notification {
        val prefs = getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        val appLang = prefs.getString("language", "en") ?: "en"

        val title = when (appLang) {
            "am" -> "የዚክር ማስታወሻ • ${item.amharicTranslit}"
            "ar" -> "تذكير بالذكر • صوت بشري"
            else -> "Dhikr Reminder • ${item.latin}"
        }
        val body = when (appLang) {
            "am" -> "${item.arabic}\n${item.amharicTranslit}\nትርጉም: ${item.amharicMeaning}"
            "ar" -> "${item.arabic}\n${item.amharicMeaning}"
            else -> "${item.arabic}\n${item.amharicMeaning}\n${item.englishMeaning}"
        }

        val openIntent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val openPi = PendingIntent.getActivity(
            this,
            9101,
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val stopIntent = Intent(this, DhikrVoiceService::class.java).apply {
            action = ACTION_STOP_DHIKR
        }
        val stopPi = PendingIntent.getService(
            this,
            9102,
            stopIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val nextIntent = Intent(this, DhikrVoiceService::class.java).apply {
            action = ACTION_SPEAK_NEXT
            putExtra(EXTRA_IS_PREVIEW, true)
        }
        val nextPi = PendingIntent.getService(
            this,
            9103,
            nextIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle(title)
            .setContentText(item.arabic)
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .setVisibility(Notification.VISIBILITY_PUBLIC)
            .setAutoCancel(true)
            .setContentIntent(openPi)
            .addAction(
                android.R.drawable.ic_media_next,
                when (appLang) {
                    "am" -> "ቀጣይ"
                    "ar" -> "التالي"
                    else -> "Next"
                },
                nextPi
            )
            .addAction(
                android.R.drawable.ic_menu_close_clear_cancel,
                when (appLang) {
                    "am" -> "አቁም"
                    "ar" -> "إيقاف"
                    else -> "Stop"
                },
                stopPi
            )
            .build()
    }

    private fun gentleChimeAndVibrate() {
        try {
            val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                (getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager).defaultVibrator
            } else {
                @Suppress("DEPRECATION")
                getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator.vibrate(VibrationEffect.createOneShot(220, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vibrator.vibrate(220)
            }
        } catch (_: Exception) {
        }
        try {
            val toneGen = ToneGenerator(AudioManager.STREAM_ALARM, 55)
            toneGen.startTone(ToneGenerator.TONE_PROP_BEEP, 130)
            mainHandler.postDelayed({
                try {
                    toneGen.release()
                } catch (_: Exception) {
                }
            }, 250L)
        } catch (_: Exception) {
        }
    }

    private fun acquireWakeLock() {
        try {
            if (wakeLock?.isHeld == true) return
            val pm = getSystemService(Context.POWER_SERVICE) as PowerManager
            wakeLock = pm.newWakeLock(
                PowerManager.PARTIAL_WAKE_LOCK,
                "IslamicApp:DhikrVoiceWakeLock"
            ).apply {
                acquire(SAFETY_TIMEOUT_MS + 10_000L)
            }
        } catch (_: Exception) {
        }
    }

    private fun releasePlayer() {
        try {
            mediaPlayer?.setOnCompletionListener(null)
            mediaPlayer?.setOnPreparedListener(null)
            mediaPlayer?.setOnErrorListener(null)
            if (mediaPlayer?.isPlaying == true) {
                mediaPlayer?.stop()
            }
        } catch (_: Exception) {
        }
        try {
            mediaPlayer?.reset()
            mediaPlayer?.release()
        } catch (_: Exception) {
        }
        mediaPlayer = null
        try {
            currentAfd?.close()
        } catch (_: Exception) {
        }
        currentAfd = null
    }

    private fun stopAndFinish() {
        autoStopRunnable?.let { mainHandler.removeCallbacks(it) }
        pendingStartRunnable?.let { mainHandler.removeCallbacks(it) }
        pendingReplayRunnable?.let { mainHandler.removeCallbacks(it) }
        currentItem = null
        remainingRepeats = 0
        _playingDhikrId.value = null
        _isPlaying.value = false
        releasePlayer()
        abandonFocus()
        try {
            if (wakeLock?.isHeld == true) {
                wakeLock?.release()
            }
        } catch (_: Exception) {
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            stopForeground(STOP_FOREGROUND_REMOVE)
        } else {
            @Suppress("DEPRECATION")
            stopForeground(true)
        }
        stopSelf()
    }

    override fun onDestroy() {
        autoStopRunnable?.let { mainHandler.removeCallbacks(it) }
        pendingStartRunnable?.let { mainHandler.removeCallbacks(it) }
        pendingReplayRunnable?.let { mainHandler.removeCallbacks(it) }
        currentItem = null
        remainingRepeats = 0
        _playingDhikrId.value = null
        _isPlaying.value = false
        releasePlayer()
        abandonFocus()
        try {
            if (wakeLock?.isHeld == true) {
                wakeLock?.release()
            }
        } catch (_: Exception) {
        }
        super.onDestroy()
    }
}
