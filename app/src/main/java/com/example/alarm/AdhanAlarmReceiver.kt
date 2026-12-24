package com.example.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat

class AdhanAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val prayerName = intent.getStringExtra(AdhanAlarmScheduler.EXTRA_PRAYER_NAME) ?: "Fajr"
        val isIqamah = intent.getBooleanExtra(AdhanAlarmScheduler.EXTRA_IS_IQAMAH, false)
        val isTest = intent.getBooleanExtra(AdhanAlarmScheduler.EXTRA_IS_TEST, false)

        // Start foreground Adhan playback + full-screen notification
        val serviceIntent = Intent(context, AdhanPlaybackService::class.java).apply {
            action = AdhanPlaybackService.ACTION_START_ADHAN
            putExtra(AdhanAlarmScheduler.EXTRA_PRAYER_NAME, prayerName)
            putExtra(AdhanAlarmScheduler.EXTRA_IS_IQAMAH, isIqamah)
        }
        try {
            ContextCompat.startForegroundService(context, serviceIntent)
        } catch (e: Exception) {
            e.printStackTrace()
        }

        // Also attempt launching the full-screen alarm UI directly
        try {
            val activityIntent = Intent(context, AdhanAlarmActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                        Intent.FLAG_ACTIVITY_CLEAR_TOP or
                        Intent.FLAG_ACTIVITY_SINGLE_TOP
                putExtra(AdhanAlarmScheduler.EXTRA_PRAYER_NAME, prayerName)
                putExtra(AdhanAlarmScheduler.EXTRA_IS_IQAMAH, isIqamah)
            }
            context.startActivity(activityIntent)
        } catch (e: Exception) {
            e.printStackTrace()
        }

        // Re-schedule next day's alarms
        if (!isTest) {
            AdhanAlarmScheduler.scheduleAll(context)
        }
    }
}
