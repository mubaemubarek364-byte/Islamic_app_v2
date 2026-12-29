package com.example.alarm

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import com.example.data.DhikrItem
import com.example.data.DhikrLibrary
import com.example.data.WorldLocations
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Calendar
import java.util.SimpleTimeZone
import java.util.TimeZone
import kotlin.math.roundToInt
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
    const val KEY_NEXT_TRIGGER_MS = "dhikr_next_trigger_ms"

    val presetIntervals = listOf(10, 15, 20, 30, 45, 60, 90, 120)

    private val _nextTriggerMs = MutableStateFlow(0L)
    val nextTriggerMs: StateFlow<Long> = _nextTriggerMs.asStateFlow()

    fun getSelectedTimeZone(context: Context): TimeZone {
        val prefs = context.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        val tz = prefs.getFloat("timezone_offset", 3.0f).toDouble()
        return SimpleTimeZone(
            (tz * 3_600_000.0).roundToInt(),
            WorldLocations.formatUtcOffset(tz)
        )
    }

    fun getSelectedPool(context: Context): List<DhikrItem> {
        val prefs = context.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        val raw = prefs.getStringSet(KEY_SELECTED_IDS, emptySet()).orEmpty()
        if (raw.isEmpty()) return DhikrLibrary.allDhikr
        val ids = raw.mapNotNull { it.toIntOrNull() }.toSet()
        val filtered = DhikrLibrary.allDhikr.filter { ids.contains(it.id) }
        return filtered.ifEmpty { DhikrLibrary.allDhikr }
    }

    /**
     * Returns the upcoming Dhikr item without advancing KEY_LAST_INDEX (for UI schedule preview).
     */
    fun peekNextDhikr(context: Context): DhikrItem {
        val prefs = context.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        val pool = getSelectedPool(context)
        if (pool.size == 1) return pool.first()
        val lastIdx = prefs.getInt(KEY_LAST_INDEX, -1)
        val nextIdx = (lastIdx + 1).coerceAtLeast(0) % pool.size
        return pool[nextIdx]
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

    fun getSavedNextTriggerMs(context: Context): Long {
        val prefs = context.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        val saved = prefs.getLong(KEY_NEXT_TRIGGER_MS, 0L)
        if (saved > _nextTriggerMs.value) {
            _nextTriggerMs.value = saved
        }
        return saved
    }

    fun isInQuietHoursNow(context: Context): Boolean {
        val prefs = context.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        if (!prefs.getBoolean(KEY_ACTIVE_HOURS_ONLY, true)) return false
        val clockOffsetMinutes = prefs.getInt("clock_offset_minutes", 0)
        val cal = Calendar.getInstance(getSelectedTimeZone(context)).apply {
            if (clockOffsetMinutes != 0) add(Calendar.MINUTE, clockOffsetMinutes)
        }
        val hour = cal.get(Calendar.HOUR_OF_DAY)
        return hour >= 22 || hour < 6
    }

    fun scheduleNext(context: Context) {
        try {
            val appContext = context.applicationContext
            val prefs = appContext.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
            val enabled = prefs.getBoolean(KEY_ENABLED, false)
            cancel(appContext)
            if (!enabled) return

            val intervalMinutes = prefs.getInt(KEY_INTERVAL_MIN, 30).coerceIn(5, 240)
            val activeHoursOnly = prefs.getBoolean(KEY_ACTIVE_HOURS_ONLY, true)
            val selectedTz = getSelectedTimeZone(appContext)
            val clockOffsetMinutes = prefs.getInt("clock_offset_minutes", 0)

            val nowMs = System.currentTimeMillis()
            val triggerCal = Calendar.getInstance(selectedTz).apply {
                timeInMillis = nowMs
                if (clockOffsetMinutes != 0) {
                    add(Calendar.MINUTE, clockOffsetMinutes)
                }
                // Keep exact seconds offset so a 5-min interval actually waits a full 5 minutes
                add(Calendar.MINUTE, intervalMinutes)
            }

            // Respect quiet night hours (22:00 – 05:59 in the user's selected city timezone)
            if (activeHoursOnly) {
                val hour = triggerCal.get(Calendar.HOUR_OF_DAY)
                if (hour >= 22) {
                    triggerCal.add(Calendar.DAY_OF_YEAR, 1)
                    triggerCal.set(Calendar.HOUR_OF_DAY, 6)
                    triggerCal.set(Calendar.MINUTE, 0)
                    triggerCal.set(Calendar.SECOND, 0)
                    triggerCal.set(Calendar.MILLISECOND, 0)
                } else if (hour < 6) {
                    triggerCal.set(Calendar.HOUR_OF_DAY, 6)
                    triggerCal.set(Calendar.MINUTE, 0)
                    triggerCal.set(Calendar.SECOND, 0)
                    triggerCal.set(Calendar.MILLISECOND, 0)
                }
            }

            if (clockOffsetMinutes != 0) {
                triggerCal.add(Calendar.MINUTE, -clockOffsetMinutes)
            }

            val triggerAtMs = triggerCal.timeInMillis.coerceAtLeast(nowMs + 30_000L)

            val alarmManager = appContext.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            val intent = Intent(appContext, DhikrAlarmReceiver::class.java).apply {
                action = ACTION_DHIKR_ALARM
            }
            val pi = PendingIntent.getBroadcast(
                appContext,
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
                        triggerAtMs,
                        pi
                    )
                } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    alarmManager.setAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        triggerAtMs,
                        pi
                    )
                } else {
                    alarmManager.set(
                        AlarmManager.RTC_WAKEUP,
                        triggerAtMs,
                        pi
                    )
                }
            } catch (_: SecurityException) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    alarmManager.setAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        triggerAtMs,
                        pi
                    )
                }
            }

            prefs.edit().putLong(KEY_NEXT_TRIGGER_MS, triggerAtMs).apply()
            _nextTriggerMs.value = triggerAtMs
        } catch (t: Throwable) {
            t.printStackTrace()
        }
    }

    /**
     * Re-arms the next Dhikr reminder if enabled and the previously saved trigger time is missing or stale.
     */
    fun ensureScheduled(context: Context) {
        val prefs = context.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        if (!prefs.getBoolean(KEY_ENABLED, false)) {
            _nextTriggerMs.value = 0L
            return
        }
        val saved = prefs.getLong(KEY_NEXT_TRIGGER_MS, 0L)
        val now = System.currentTimeMillis()
        if (saved <= now + 5_000L) {
            scheduleNext(context)
        } else {
            _nextTriggerMs.value = saved
        }
    }

    fun cancel(context: Context) {
        try {
            val appContext = context.applicationContext
            val alarmManager = appContext.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            val intent = Intent(appContext, DhikrAlarmReceiver::class.java).apply {
                action = ACTION_DHIKR_ALARM
            }
            val pi = PendingIntent.getBroadcast(
                appContext,
                REQUEST_CODE,
                intent,
                PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
            )
            if (pi != null) {
                alarmManager.cancel(pi)
                pi.cancel()
            }
            appContext.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
                .edit()
                .putLong(KEY_NEXT_TRIGGER_MS, 0L)
                .apply()
            _nextTriggerMs.value = 0L
        } catch (t: Throwable) {
            t.printStackTrace()
        }
    }

    fun formatCategoryLabel(category: String, appLang: String): String {
        if (appLang == "ar") {
            return when (category) {
                "All" -> "الكل"
                "Tasbih" -> "تسبيح"
                "Istighfar" -> "استغفار"
                "Salawat" -> "صلوات"
                "After Prayer" -> "بعد الصلاة"
                "Morning/Evening" -> "الصباح والمساء"
                "Protection" -> "تحصين"
                "Distress" -> "الكرب"
                "Daily" -> "يومية"
                "Quranic" -> "قرآنية"
                else -> category
            }
        }
        // Always include clear Amharic labels when Amharic is selected; concise English/Amharic otherwise
        return when (category) {
            "All" -> if (appLang == "am") "ሁሉም" else "All"
            "Tasbih" -> if (appLang == "am") "ተስቢህ" else "Tasbih"
            "Istighfar" -> if (appLang == "am") "ኢስቲግፋር" else "Istighfar"
            "Salawat" -> if (appLang == "am") "ሰላዋት" else "Salawat"
            "After Prayer" -> if (appLang == "am") "ከሶላት በኋላ" else "After Prayer"
            "Morning/Evening" -> if (appLang == "am") "ጠዋት/ማታ" else "Morning/Eve"
            "Protection" -> if (appLang == "am") "ጥበቃ" else "Protection"
            "Distress" -> if (appLang == "am") "ጭንቀት" else "Distress"
            "Daily" -> if (appLang == "am") "የዕለት" else "Daily"
            "Quranic" -> if (appLang == "am") "ቁርኣናዊ" else "Quranic"
            else -> category
        }
    }

    fun formatIntervalLabel(minutes: Int, appLang: String): String {
        return when {
            minutes % 60 == 0 -> {
                val h = minutes / 60
                when (appLang) {
                    "am" -> "$h ሰዓት"
                    "ar" -> "$h س"
                    else -> "${h}h"
                }
            }
            minutes == 90 -> when (appLang) {
                "am" -> "1:30 ሰ"
                "ar" -> "1.5 س"
                else -> "1.5h"
            }
            else -> when (appLang) {
                "am" -> "$minutes ደ"
                "ar" -> "$minutes د"
                else -> "${minutes}m"
            }
        }
    }
}
