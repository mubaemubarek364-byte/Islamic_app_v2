package com.example.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.content.ContextCompat

class DhikrAlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val serviceIntent = Intent(context, DhikrVoiceService::class.java).apply {
            action = DhikrVoiceService.ACTION_SPEAK_NEXT
        }
        try {
            ContextCompat.startForegroundService(context, serviceIntent)
        } catch (e: Exception) {
            e.printStackTrace()
        }

        // Schedule the next periodic Voice Dhikr reminder
        DhikrReminderScheduler.scheduleNext(context)
    }
}
