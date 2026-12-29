package com.example.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.PowerManager
import androidx.core.content.ContextCompat

class DhikrAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val appContext = context.applicationContext
        val prefs = appContext.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        if (!prefs.getBoolean(DhikrReminderScheduler.KEY_ENABLED, false)) {
            DhikrReminderScheduler.cancel(appContext)
            return
        }

        val pm = appContext.getSystemService(Context.POWER_SERVICE) as PowerManager
        val wakeLock = try {
            pm.newWakeLock(
                PowerManager.PARTIAL_WAKE_LOCK,
                "IslamicApp:DhikrReceiverWakeLock"
            ).apply {
                acquire(20_000L)
            }
        } catch (_: Exception) {
            null
        }

        val pendingResult = goAsync()
        Thread {
            try {
                val serviceIntent = Intent(appContext, DhikrVoiceService::class.java).apply {
                    action = DhikrVoiceService.ACTION_SPEAK_NEXT
                }
                try {
                    ContextCompat.startForegroundService(appContext, serviceIntent)
                } catch (e: Exception) {
                    e.printStackTrace()
                }

                // Schedule the next periodic Voice Dhikr reminder
                DhikrReminderScheduler.scheduleNext(appContext)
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
