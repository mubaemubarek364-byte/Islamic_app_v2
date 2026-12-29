package com.example.alarm

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.RingtoneManager
import android.os.Build
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.PowerManager
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.core.app.NotificationCompat
import java.util.Locale

class AdhanPlaybackService : Service() {

    companion object {
        const val ACTION_START_ADHAN = "com.example.ACTION_START_ADHAN_SERVICE"
        const val ACTION_STOP_ADHAN = "com.example.ACTION_STOP_ADHAN_SERVICE"
        const val ACTION_ADHAN_STOPPED = "com.example.ACTION_ADHAN_STOPPED"

        private const val CHANNEL_ID = "adhan_fullscreen_alarm_v2"
        private const val NOTIFICATION_ID = 7701

        val muazzinAssets = listOf(
            "adhan/adhan_makkah.mp3",
            "adhan/adhan_madinah.mp3",
            "adhan/adhan_aqsa.mp3",
            "adhan/adhan_alafasy.mp3",
            "adhan/adhan_qatami.mp3"
        )
        const val IQAMAH_ASSET = "adhan/iqamah.mp3"

        fun stop(context: Context) {
            try {
                context.stopService(Intent(context, AdhanPlaybackService::class.java))
            } catch (_: Exception) {
            }
        }
    }

    private var mediaPlayer: MediaPlayer? = null
    private var activeAssetFd: android.content.res.AssetFileDescriptor? = null
    private var wakeLock: PowerManager.WakeLock? = null
    private var vibrator: Vibrator? = null
    private val mainHandler = Handler(Looper.getMainLooper())
    private var autoStopRunnable: Runnable? = null
    private var isPlayingFallback = false
    private var iqamahToneJob: Thread? = null

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == ACTION_STOP_ADHAN) {
            stopAndFinish()
            return START_NOT_STICKY
        }

        val prayerName = intent?.getStringExtra(AdhanAlarmScheduler.EXTRA_PRAYER_NAME) ?: "Fajr"
        val isIqamah = intent?.getBooleanExtra(AdhanAlarmScheduler.EXTRA_IS_IQAMAH, false) ?: false

        createNotificationChannel()
        val notification = buildAlarmNotification(prayerName, isIqamah)
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                startForeground(
                    NOTIFICATION_ID,
                    notification,
                    android.content.pm.ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK
                )
            } else {
                startForeground(NOTIFICATION_ID, notification)
            }
        } catch (_: Exception) {
            try {
                val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                manager.notify(NOTIFICATION_ID, notification)
            } catch (_: Exception) {
            }
        }

        acquireWakeLock()
        startVibration()
        playAdhanOrFallback(isIqamah)

        // Safety auto-stop after 5 minutes (covers full 3m22s Makkah Adhan cleanly)
        autoStopRunnable?.let { mainHandler.removeCallbacks(it) }
        autoStopRunnable = Runnable { stopAndFinish() }.also {
            mainHandler.postDelayed(it, 5 * 60 * 1000L)
        }

        return START_NOT_STICKY
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            val channel = NotificationChannel(
                CHANNEL_ID,
                "Adhan Alarm",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Full-screen Adhan & Iqamah prayer alarm"
                setSound(null, null) // Audio is played by MediaPlayer in this service
                enableVibration(true)
                lockscreenVisibility = Notification.VISIBILITY_PUBLIC
                setBypassDnd(true)
            }
            manager.createNotificationChannel(channel)
        }
    }

    private fun buildAlarmNotification(prayerName: String, isIqamah: Boolean): Notification {
        val prefs = getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        val appLang = prefs.getString("language", "en") ?: "en"

        val title = when {
            isIqamah && appLang == "am" -> "የኢቃማህ ጥሪ • ${localizedPrayerAm(prayerName)}"
            isIqamah && appLang == "ar" -> "إقامة الصلاة • ${localizedPrayerAr(prayerName)}"
            isIqamah -> "Iqamah Time • $prayerName"
            appLang == "am" -> "የአዛን ጥሪ • ${localizedPrayerAm(prayerName)}"
            appLang == "ar" -> "حان وقت الأذان • ${localizedPrayerAr(prayerName)}"
            else -> "Adhan Time • $prayerName"
        }

        val body = when {
            isIqamah && appLang == "am" -> "ሶላት ሊጀመር ነው፤ ተሰለፉ!"
            isIqamah && appLang == "ar" -> "أقيموا الصلاة"
            isIqamah -> "Iqamah has started. Please line up for prayer."
            prayerName.lowercase(Locale.US) == "fajr" && appLang == "am" -> "አሶላቱ ኸይሩን ሚነ ነውም"
            prayerName.lowercase(Locale.US) == "fajr" -> "As-salatu khayrun minan nawm"
            appLang == "am" -> "የሶላት ሰዓት ደርሷል፤ አዛን እየተሰማ ነው"
            appLang == "ar" -> "حي على الصلاة • حي على الفلاح"
            else -> "It is time to pray $prayerName"
        }

        val fullScreenIntent = Intent(this, AdhanAlarmActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TOP or
                    Intent.FLAG_ACTIVITY_SINGLE_TOP
            putExtra(AdhanAlarmScheduler.EXTRA_PRAYER_NAME, prayerName)
            putExtra(AdhanAlarmScheduler.EXTRA_IS_IQAMAH, isIqamah)
        }
        val fullScreenPi = PendingIntent.getActivity(
            this,
            9001,
            fullScreenIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val stopIntent = Intent(this, AdhanPlaybackService::class.java).apply {
            action = ACTION_STOP_ADHAN
        }
        val stopPi = PendingIntent.getService(
            this,
            9002,
            stopIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val stopLabel = when (appLang) {
            "am" -> "አዛን አቁም"
            "ar" -> "إيقاف"
            else -> "Stop"
        }

        return NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle(title)
            .setContentText(body)
            .setPriority(NotificationCompat.PRIORITY_MAX)
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
            .setOngoing(true)
            .setAutoCancel(false)
            .setContentIntent(fullScreenPi)
            .setFullScreenIntent(fullScreenPi, true)
            .addAction(android.R.drawable.ic_menu_close_clear_cancel, stopLabel, stopPi)
            .build()
    }

    private fun playAdhanOrFallback(isIqamah: Boolean) {
        releasePlayer()
        isPlayingFallback = false

        val prefs = getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        val muazzinIdx = prefs.getInt("selected_muazzin_index", 0)
        val iqamahIdx = prefs.getInt("selected_iqamah_sound_index", 0)

        // Handle synthesized tone options for Iqamah if user explicitly chose Beep or Chime
        if (isIqamah && iqamahIdx != 0) {
            playIqamahToneAlert(isBeep = iqamahIdx == 1)
            return
        }

        // Play authentic bundled MP3 straight from APK assets — 100% OFFLINE, zero delay!
        val assetPath = if (isIqamah) {
            IQAMAH_ASSET
        } else {
            muazzinAssets.getOrElse(muazzinIdx) { muazzinAssets.first() }
        }

        try {
            val attrs = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ALARM)
                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                .build()

            val afd = assets.openFd(assetPath)
            activeAssetFd = afd
            mediaPlayer = MediaPlayer().apply {
                setAudioAttributes(attrs)
                setVolume(1.0f, 1.0f)
                setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                setOnPreparedListener { mp ->
                    try {
                        mp.start()
                    } catch (_: Exception) {
                        playLocalAlarmFallback(isIqamah)
                    }
                }
                setOnCompletionListener {
                    stopAndFinish()
                }
                setOnErrorListener { _, _, _ ->
                    if (!isPlayingFallback) {
                        playLocalAlarmFallback(isIqamah)
                    }
                    true
                }
                prepareAsync()
            }
        } catch (_: Exception) {
            playLocalAlarmFallback(isIqamah)
        }
    }

    private fun playIqamahToneAlert(isBeep: Boolean) {
        val thread = Thread {
            try {
                val toneGen = android.media.ToneGenerator(android.media.AudioManager.STREAM_ALARM, 100)
                if (isBeep) {
                    for (i in 1..6) {
                        if (Thread.currentThread().isInterrupted) break
                        toneGen.startTone(android.media.ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD, 250)
                        Thread.sleep(450)
                    }
                } else {
                    for (i in 1..4) {
                        if (Thread.currentThread().isInterrupted) break
                        toneGen.startTone(android.media.ToneGenerator.TONE_DTMF_D, 180)
                        Thread.sleep(280)
                        toneGen.startTone(android.media.ToneGenerator.TONE_DTMF_S, 180)
                        Thread.sleep(500)
                    }
                }
                toneGen.release()
            } catch (_: InterruptedException) {
            } catch (_: Exception) {
            } finally {
                mainHandler.post { stopAndFinish() }
            }
        }
        iqamahToneJob = thread
        thread.start()
    }

    private fun playLocalAlarmFallback(isIqamah: Boolean) {
        if (isPlayingFallback) return
        isPlayingFallback = true
        releasePlayer()

        try {
            val alarmUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)
                ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_RINGTONE)
                ?: RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)

            val attrs = AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_ALARM)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()

            mediaPlayer = MediaPlayer().apply {
                setAudioAttributes(attrs)
                setDataSource(this@AdhanPlaybackService, alarmUri)
                isLooping = !isIqamah
                setOnPreparedListener { it.start() }
                setOnCompletionListener {
                    if (isIqamah) stopAndFinish()
                }
                setOnErrorListener { _, _, _ ->
                    true
                }
                prepareAsync()
            }
        } catch (_: Exception) {
            // Keep screen & vibration active even if audio fails
        }
    }

    private fun startVibration() {
        try {
            vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vm = getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
                vm.defaultVibrator
            } else {
                @Suppress("DEPRECATION")
                getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
            }
            val pattern = longArrayOf(0, 700, 500, 700, 1200)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                vibrator?.vibrate(VibrationEffect.createWaveform(pattern, 0))
            } else {
                @Suppress("DEPRECATION")
                vibrator?.vibrate(pattern, 0)
            }
        } catch (_: Exception) {
        }
    }

    private fun acquireWakeLock() {
        try {
            if (wakeLock?.isHeld == true) return
            val pm = getSystemService(Context.POWER_SERVICE) as PowerManager
            wakeLock = pm.newWakeLock(
                PowerManager.PARTIAL_WAKE_LOCK,
                "IslamicApp:AdhanWakeLock"
            ).apply {
                acquire(5 * 60 * 1000L + 30_000L)
            }
        } catch (_: Exception) {
        }
    }

    private fun releasePlayer() {
        iqamahToneJob?.interrupt()
        iqamahToneJob = null
        try {
            mediaPlayer?.stop()
        } catch (_: Exception) {
        }
        try {
            mediaPlayer?.release()
        } catch (_: Exception) {
        }
        mediaPlayer = null
        try {
            activeAssetFd?.close()
        } catch (_: Exception) {
        }
        activeAssetFd = null
    }

    private fun stopAndFinish() {
        autoStopRunnable?.let { mainHandler.removeCallbacks(it) }
        releasePlayer()
        try {
            vibrator?.cancel()
        } catch (_: Exception) {
        }
        try {
            if (wakeLock?.isHeld == true) {
                wakeLock?.release()
            }
        } catch (_: Exception) {
        }
        sendBroadcast(Intent(ACTION_ADHAN_STOPPED).setPackage(packageName))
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
        releasePlayer()
        try {
            vibrator?.cancel()
        } catch (_: Exception) {
        }
        try {
            if (wakeLock?.isHeld == true) {
                wakeLock?.release()
            }
        } catch (_: Exception) {
        }
        super.onDestroy()
    }

    private fun localizedPrayerAm(name: String): String = when (name.lowercase(Locale.US)) {
        "fajr" -> "ፈጅር (ሱብህ)"
        "dhuhr", "zuhr" -> "ዙህር"
        "jumuah", "juma" -> "ጁምዓ"
        "asr" -> "ዐስር"
        "maghrib", "magrib" -> "መግሪብ"
        "isha" -> "ዒሻእ"
        else -> name
    }

    private fun localizedPrayerAr(name: String): String = when (name.lowercase(Locale.US)) {
        "fajr" -> "الفجر"
        "dhuhr", "zuhr" -> "الظهر"
        "jumuah", "juma" -> "الجمعة"
        "asr" -> "العصر"
        "maghrib", "magrib" -> "المغرب"
        "isha" -> "العشاء"
        else -> name
    }
}
