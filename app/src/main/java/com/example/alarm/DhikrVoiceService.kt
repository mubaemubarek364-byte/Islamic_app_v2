package com.example.alarm

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.PowerManager
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.core.app.NotificationCompat
import com.example.MainActivity
import com.example.data.DhikrItem
import com.example.data.DhikrLibrary
import java.util.Locale

class DhikrVoiceService : Service() {

    companion object {
        const val ACTION_SPEAK_NEXT = "com.example.ACTION_DHIKR_SPEAK_NEXT"
        const val ACTION_SPEAK_SINGLE = "com.example.ACTION_DHIKR_SPEAK_SINGLE"
        const val ACTION_STOP_DHIKR = "com.example.ACTION_DHIKR_STOP"
        const val EXTRA_DHIKR_ID = "extra_dhikr_id"
        const val EXTRA_IS_PREVIEW = "extra_is_preview"

        private const val CHANNEL_ID = "dhikr_voice_reminder_v1"
        private const val NOTIFICATION_ID = 7802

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
            try {
                context.stopService(Intent(context, DhikrVoiceService::class.java))
            } catch (_: Exception) {
            }
        }
    }

    private var tts: TextToSpeech? = null
    private var wakeLock: PowerManager.WakeLock? = null
    private val mainHandler = Handler(Looper.getMainLooper())
    private var autoStopRunnable: Runnable? = null
    private var remainingUtterances = 0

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
        startForeground(NOTIFICATION_ID, buildNotification(item))

        acquireWakeLock()
        if (!isPreview) {
            gentleChimeAndVibrate()
        }

        speakDhikrItem(item, isPreview)

        autoStopRunnable?.let { mainHandler.removeCallbacks(it) }
        autoStopRunnable = Runnable { stopAndFinish() }.also {
            mainHandler.postDelayed(it, 60_000L)
        }

        return START_NOT_STICKY
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Voice Dhikr Reminders",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Periodic spoken Dhikr reminders"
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
            "ar" -> "تذكير بالذكر"
            else -> "Dhikr Reminder • ${item.latin}"
        }
        val body = when (appLang) {
            "am" -> "${item.arabic}\n${item.amharicMeaning}"
            "ar" -> item.arabic
            else -> "${item.arabic}\n${item.englishMeaning}"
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
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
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
                vibrator.vibrate(VibrationEffect.createOneShot(250, VibrationEffect.DEFAULT_AMPLITUDE))
            } else {
                @Suppress("DEPRECATION")
                vibrator.vibrate(250)
            }
        } catch (_: Exception) {
        }
        try {
            val toneGen = ToneGenerator(AudioManager.STREAM_ALARM, 65)
            toneGen.startTone(ToneGenerator.TONE_PROP_BEEP, 160)
            mainHandler.postDelayed({
                try {
                    toneGen.release()
                } catch (_: Exception) {
                }
            }, 300L)
        } catch (_: Exception) {
        }
    }

    private fun speakDhikrItem(item: DhikrItem, isPreview: Boolean) {
        releaseTts()
        val prefs = getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        val voiceLang = prefs.getString(DhikrReminderScheduler.KEY_VOICE_LANG, "ar") ?: "ar"
        val repeatCount = if (isPreview) 1 else prefs.getInt(DhikrReminderScheduler.KEY_REPEAT_COUNT, 1).coerceIn(1, 3)

        mainHandler.post {
            tts = TextToSpeech(this) { status ->
                if (status != TextToSpeech.SUCCESS) {
                    mainHandler.postDelayed({ stopAndFinish() }, 1500L)
                    return@TextToSpeech
                }
                val engine = tts ?: return@TextToSpeech
                val attrs = AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ALARM)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build()
                engine.setAudioAttributes(attrs)
                engine.setSpeechRate(0.88f)
                engine.setPitch(1.0f)

                val arabicLocale = Locale("ar")
                val arabicCheck = engine.isLanguageAvailable(arabicLocale)
                val hasArabic = arabicCheck == TextToSpeech.LANG_AVAILABLE ||
                        arabicCheck == TextToSpeech.LANG_COUNTRY_AVAILABLE ||
                        arabicCheck == TextToSpeech.LANG_COUNTRY_VAR_AVAILABLE

                val segments = mutableListOf<Pair<Locale, String>>()
                for (i in 1..repeatCount) {
                    when (voiceLang) {
                        "en" -> segments.add(Locale.US to "${item.latin}. ${item.englishMeaning}")
                        "both" -> {
                            if (hasArabic) {
                                segments.add(arabicLocale to item.arabic)
                            } else {
                                segments.add(Locale.US to item.latin)
                            }
                            segments.add(Locale.US to item.englishMeaning)
                        }
                        else -> { // "ar" default, gracefully falls back to spoken transliteration if no Arabic voice pack
                            if (hasArabic) {
                                segments.add(arabicLocale to item.arabic)
                            } else {
                                segments.add(Locale.US to item.latin)
                            }
                        }
                    }
                }

                remainingUtterances = segments.size
                engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {}
                    override fun onDone(utteranceId: String?) {
                        remainingUtterances--
                        if (remainingUtterances <= 0) {
                            mainHandler.post { stopAndFinish() }
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        remainingUtterances--
                        if (remainingUtterances <= 0) {
                            mainHandler.post { stopAndFinish() }
                        }
                    }
                })

                val delayStartMs = if (isPreview) 100L else 420L
                mainHandler.postDelayed({
                    try {
                        val activeEngine = tts ?: return@postDelayed
                        segments.forEachIndexed { idx, (locale, text) ->
                            activeEngine.language = locale
                            val mode = if (idx == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
                            if (idx > 0) {
                                activeEngine.playSilentUtterance(550L, TextToSpeech.QUEUE_ADD, "pause_$idx")
                            }
                            activeEngine.speak(text, mode, null, "dhikr_utt_$idx")
                        }
                    } catch (_: Exception) {
                        stopAndFinish()
                    }
                }, delayStartMs)
            }
        }
    }

    private fun acquireWakeLock() {
        try {
            val pm = getSystemService(Context.POWER_SERVICE) as PowerManager
            wakeLock = pm.newWakeLock(
                PowerManager.PARTIAL_WAKE_LOCK,
                "IslamicApp:DhikrVoiceWakeLock"
            ).apply {
                acquire(65_000L)
            }
        } catch (_: Exception) {
        }
    }

    private fun releaseTts() {
        try {
            tts?.stop()
        } catch (_: Exception) {
        }
        try {
            tts?.shutdown()
        } catch (_: Exception) {
        }
        tts = null
    }

    private fun stopAndFinish() {
        autoStopRunnable?.let { mainHandler.removeCallbacks(it) }
        releaseTts()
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
        releaseTts()
        try {
            if (wakeLock?.isHeld == true) {
                wakeLock?.release()
            }
        } catch (_: Exception) {
        }
        super.onDestroy()
    }
}
