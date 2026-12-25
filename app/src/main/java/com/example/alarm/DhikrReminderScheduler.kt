package com.example.alarm

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import com.example.data.DhikrItem
import com.example.data.DhikrLibrary
import java.util.Calendar
import kotlin.random.Random

object DhikrReminderScheduler {

    const val ACTION_DHIKR_ALARM = "com.example.ACTION_DHIKR_REMINDER_ALARM"
    private const val REQUEST_CODE = 3101

    const val KEY_ENABLED = "dhikr_reminder_enabled"
    const val KEY_INTERVAL_MIN = "dhikr_interval_minutes"
    const val KEY_VOICE_LANG = "dhikr_voice_lang" // "ar", "en", "both"
    const val KEY_REPEAT_COUNT = "dhikr_repeat_count" // 1, 2, 3
    const val KEY_ACTIVE_HOURS_ONLY = "dhikr_active_hours_only" // true = 06:00..22:00
    const val KEY_RANDOM_ORDER = "dhikr_random_order"
    const val KEY_SELECTED_IDS = "dhikr_selected_ids" // empty = all 40 enabled
    const val KEY_LAST_INDEX = "dhikr_last_index"

    val presetIntervals = listOf(10, 15, 20, 30, 45, 60, 90, 120)

    fun getSelectedPool(context: Context): List<DhikrItem> {
        val prefs = context.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        val raw = prefs.getStringSet(KEY_SELECTED_IDS, emptySet()).orEmpty()
        if (raw.isEmpty()) return DhikrLibrary.allDhikr
        val ids = raw.mapNotNull { it.toIntOrNull() }.toSet()
        val filtered = DhikrLibrary.allDhikr.filter { ids.contains(it.id) }
        return filtered.ifEmpty { DhikrLibrary.allDhikr }
    }

    fun nextDhikrToPlay(context: Context): DhikrItem {
        val prefs = context.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        val pool = getSelectedPool(context)
        if (pool.size == 1) return pool.first()

        val randomOrder = prefs.getBoolean(KEY_RANDOM_ORDER, false)
        val lastIdx = prefs.getInt(KEY_LAST_INDEX, -1)

        val nextIdx = if (randomOrder) {
            var candidate = Random.nextInt(pool.size)
            if (candidate == lastIdx) candidate = (candidate + 1) % pool.size
            candidate
        } else {
            (lastIdx + 1) % pool.size
        }

        prefs.edit().putInt(KEY_LAST_INDEX, nextIdx).apply()
        return pool[nextIdx]
    }

    fun scheduleNext(context: Context) {
        try {
            val prefs = context.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
            val enabled = prefs.getBoolean(KEY_ENABLED, false)
            cancel(context)
            if (!enabled) return

            val intervalMinutes = prefs.getInt(KEY_INTERVAL_MIN, 30).coerceIn(5, 240)
            val activeHoursOnly = prefs.getBoolean(KEY_ACTIVE_HOURS_ONLY, true)

            val triggerCal = Calendar.getInstance().apply {
                add(Calendar.MINUTE, intervalMinutes)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }

            // Respect quiet night hours (22:00 – 05:59) unless user enabled 24h reminders
            if (activeHoursOnly) {
                val hour = triggerCal.get(Calendar.HOUR_OF_DAY)
                if (hour >= 22) {
                    triggerCal.add(Calendar.DAY_OF_YEAR, 1)
                    triggerCal.set(Calendar.HOUR_OF_DAY, 6)
                    triggerCal.set(Calendar.MINUTE, 0)
                } else if (hour < 6) {
                    triggerCal.set(Calendar.HOUR_OF_DAY, 6)
                    triggerCal.set(Calendar.MINUTE, 0)
                }
            }

            val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            val intent = Intent(context, DhikrAlarmReceiver::class.java).apply {
                action = ACTION_DHIKR_ALARM
            }
            val pi = PendingIntent.getBroadcast(
                context,
                REQUEST_CODE,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )

            val canScheduleExact = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                alarmManager.canScheduleExactAlarms()
            } else {
                true
            }

            try {
                if (canScheduleExact && Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    alarmManager.setExactAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        triggerCal.timeInMillis,
                        pi
                    )
                } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    alarmManager.setAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        triggerCal.timeInMillis,
                        pi
                    )
                } else {
                    alarmManager.set(
                        AlarmManager.RTC_WAKEUP,
                        triggerCal.timeInMillis,
                        pi
                    )
                }
            } catch (_: SecurityException) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    alarmManager.setAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        triggerCal.timeInMillis,
                        pi
                    )
                }
            }
        } catch (t: Throwable) {
            t.printStackTrace()
        }
    }

    fun cancel(context: Context) {
        try {
            val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            val intent = Intent(context, DhikrAlarmReceiver::class.java).apply {
                action = ACTION_DHIKR_ALARM
            }
            val pi = PendingIntent.getBroadcast(
                context,
                REQUEST_CODE,
                intent,
                PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
            )
            if (pi != null) {
                alarmManager.cancel(pi)
                pi.cancel()
            }
        } catch (t: Throwable) {
            t.printStackTrace()
        }
    }
}
