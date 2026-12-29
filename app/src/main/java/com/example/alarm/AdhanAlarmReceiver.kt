package com.example.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.PowerManager
import androidx.core.content.ContextCompat

class AdhanAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val appContext = context.applicationContext
        val prayerName = intent.getStringExtra(AdhanAlarmScheduler.EXTRA_PRAYER_NAME) ?: "Fajr"
        val isIqamah = intent.getBooleanExtra(AdhanAlarmScheduler.EXTRA_IS_IQAMAH, false)
        val isTest = intent.getBooleanExtra(AdhanAlarmScheduler.EXTRA_IS_TEST, false)

        val prefs = appContext.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        if (!isTest) {
            val autoEnabled = prefs.getBoolean("auto_adhan_enabled", true)
            val prayerEnabled = prefs.getBoolean("adhan_enabled_$prayerName", true)
            if (!autoEnabled || !prayerEnabled) {
                AdhanAlarmScheduler.scheduleAll(appContext)
                return
            }

            // Guard against accidental double-ringing due to clock jitter or duplicate broadcasts
            val dedupKey = "last_fired_${prayerName}_${if (isIqamah) "iqamah" else "adhan"}"
            val nowMs = System.currentTimeMillis()
            val lastFiredMs = prefs.getLong(dedupKey, 0L)
            if (nowMs - lastFiredMs in 0L..90_000L) {
                return
            }
            prefs.edit().putLong(dedupKey, nowMs).apply()
        }

        // Acquire a brief WakeLock so the CPU cannot sleep before playback & re-scheduling finish
        val pm = appContext.getSystemService(Context.POWER_SERVICE) as PowerManager
        val wakeLock = try {
            pm.newWakeLock(
                PowerManager.PARTIAL_WAKE_LOCK,
                "IslamicApp:AdhanReceiverWakeLock"
            ).apply {
                acquire(30_000L)
            }
        } catch (_: Exception) {
            null
        }

        val pendingResult = goAsync()
        Thread {
            try {
                // Start foreground Adhan / Iqamah playback + full-screen notification
                val serviceIntent = Intent(appContext, AdhanPlaybackService::class.java).apply {
                    action = AdhanPlaybackService.ACTION_START_ADHAN
                    putExtra(AdhanAlarmScheduler.EXTRA_PRAYER_NAME, prayerName)
                    putExtra(AdhanAlarmScheduler.EXTRA_IS_IQAMAH, isIqamah)
                }
                try {
                    ContextCompat.startForegroundService(appContext, serviceIntent)
                } catch (e: Exception) {
                    e.printStackTrace()
                }

                // Also attempt launching the full-screen alarm UI directly
                try {
                    val activityIntent = Intent(appContext, AdhanAlarmActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                            Intent.FLAG_ACTIVITY_CLEAR_TOP or
                            Intent.FLAG_ACTIVITY_SINGLE_TOP
                        putExtra(AdhanAlarmScheduler.EXTRA_PRAYER_NAME, prayerName)
                        putExtra(AdhanAlarmScheduler.EXTRA_IS_IQAMAH, isIqamah)
                    }
                    appContext.startActivity(activityIntent)
                } catch (_: Exception) {
                    // Background activity launch restrictions handled by fullScreenIntent in service notification
                }

                // Keep the rolling 4-day window armed for tomorrow & future days.
                // Today's upcoming Iqamah stays preserved because Adhan & Iqamah are evaluated independently!
                if (!isTest) {
                    AdhanAlarmScheduler.scheduleAll(appContext)
                }
            } finally {
                try {
                    if (wakeLock?.isHeld == true) {
                        wakeLock.release()
                    }
                } catch (_: Exception) {
                }
                pendingResult.finish()
            }
        }.start()
    }
}
