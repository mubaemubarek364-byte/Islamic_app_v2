package com.example.alarm

import android.app.AlarmManager
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.PowerManager
import com.example.MainActivity
import com.example.data.PrayerTimesCalculator
import com.example.data.WorldLocations
import com.example.worker.AdhanNotificationWorker
import java.util.Calendar
import java.util.SimpleTimeZone
import kotlin.math.roundToInt

object AdhanAlarmScheduler {

    val prayerNames = listOf("Fajr", "Dhuhr", "Asr", "Maghrib", "Isha", "Jumuah")
    val dailyPrayerNames = listOf("Fajr", "Dhuhr", "Asr", "Maghrib", "Isha")

    const val EXTRA_PRAYER_NAME = "extra_prayer_name"
    const val EXTRA_IS_IQAMAH = "extra_is_iqamah"
    const val EXTRA_IS_TEST = "extra_is_test"
    const val EXTRA_TRIGGER_TIME_MS = "extra_trigger_time_ms"

    /**
     * Keep a rolling 7-day full-week buffer (today + next 6 days, auto-advancing forever
     * with each calendar date of the year) so Adhan & Iqamah never stop after turning them on once.
     */
    const val SCHEDULE_DAYS = 7
    private const val MIN_FUTURE_LEAD_MS = 5_000L

    data class ScheduledStatus(
        val autoAdhanEnabled: Boolean,
        val enabledDailyCount: Int,
        val jumuahEnabled: Boolean,
        val armedAdhanCount: Int,
        val armedIqamahCount: Int,
        val nextAlarmTimeMs: Long?,
        val nextAlarmPrayer: String?,
        val nextAlarmIsIqamah: Boolean,
        val exactAlarmGranted: Boolean,
        val batteryUnrestricted: Boolean,
        val fullScreenIntentAllowed: Boolean
    )

    fun scheduleAll(context: Context) {
        try {
            val appContext = context.applicationContext
            val prefs = appContext.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
            val autoAdhanEnabled = prefs.getBoolean("auto_adhan_enabled", true)

            cancelAll(appContext)
            if (!autoAdhanEnabled) {
                AdhanNotificationWorker.cancelWatchdog(appContext)
                prefs.edit()
                    .putInt("armed_adhan_count", 0)
                    .putInt("armed_iqamah_count", 0)
                    .putLong("next_alarm_time_ms", 0L)
                    .putString("next_alarm_prayer", "")
                    .putBoolean("next_alarm_is_iqamah", false)
                    .putLong("last_scheduled_at", System.currentTimeMillis())
                    .apply()
                return
            }

            val lat = prefs.getFloat("latitude", 9.0192f).toDouble()
            val lng = prefs.getFloat("longitude", 38.7468f).toDouble()
            val tz = prefs.getFloat("timezone_offset", 3.0f).toDouble()
            val methodName = prefs.getString("calc_method", "MWL") ?: "MWL"
            val method = try {
                PrayerTimesCalculator.CalculationMethod.valueOf(methodName)
            } catch (_: Exception) {
                PrayerTimesCalculator.CalculationMethod.MWL
            }

            val selectedTz = SimpleTimeZone(
                (tz * 3_600_000.0).roundToInt(),
                WorldLocations.formatUtcOffset(tz)
            )
            val clockOffsetMinutes = prefs.getInt("clock_offset_minutes", 0)
            val jumuahEnabled = prefs.getBoolean("adhan_enabled_Jumuah", true)
            val nowMs = System.currentTimeMillis()
            val alarmManager = appContext.getSystemService(Context.ALARM_SERVICE) as AlarmManager

            var armedAdhanCount = 0
            var armedIqamahCount = 0
            var earliestTimeMs: Long? = null
            var earliestPrayer: String? = null
            var earliestIsIqamah = false

            data class DayPrayerEntry(
                val index: Int,
                val name: String,
                val timeStr: String,
                val waitMinutes: Int,
                val isJumuahOnlyFriday: Boolean = false
            )

            for (dayOffset in 0 until SCHEDULE_DAYS) {
                // Compute accurate astronomical prayer times for THIS specific day
                val dayCal = Calendar.getInstance(selectedTz).apply {
                    timeInMillis = nowMs
                    if (clockOffsetMinutes != 0) {
                        add(Calendar.MINUTE, clockOffsetMinutes)
                    }
                    add(Calendar.DAY_OF_YEAR, dayOffset)
                }
                val isFriday = dayCal.get(Calendar.DAY_OF_WEEK) == Calendar.FRIDAY

                val rawTimes = PrayerTimesCalculator.calculateTimes(
                    latitude = lat,
                    longitude = lng,
                    timezoneOffset = tz,
                    calendar = dayCal,
                    method = method
                )

                val entries = listOf(
                    DayPrayerEntry(
                        index = 0,
                        name = "Fajr",
                        timeStr = prefs.getString("custom_time_Fajr", "")?.takeIf { it.isNotBlank() }
                            ?: applyOffset(rawTimes.fajr, prefs.getInt("offset_Fajr", 0)),
                        waitMinutes = prefs.getInt("eqama_wait_Fajr", 24)
                    ),
                    DayPrayerEntry(
                        index = 1,
                        name = "Dhuhr",
                        timeStr = prefs.getString("custom_time_Dhuhr", "")?.takeIf { it.isNotBlank() }
                            ?: applyOffset(rawTimes.dhuhr, prefs.getInt("offset_Dhuhr", 0)),
                        waitMinutes = prefs.getInt("eqama_wait_Dhuhr", 15)
                    ),
                    DayPrayerEntry(
                        index = 2,
                        name = "Asr",
                        timeStr = prefs.getString("custom_time_Asr", "")?.takeIf { it.isNotBlank() }
                            ?: applyOffset(rawTimes.asr, prefs.getInt("offset_Asr", 0)),
                        waitMinutes = prefs.getInt("eqama_wait_Asr", 15)
                    ),
                    DayPrayerEntry(
                        index = 3,
                        name = "Maghrib",
                        timeStr = prefs.getString("custom_time_Maghrib", "")?.takeIf { it.isNotBlank() }
                            ?: applyOffset(rawTimes.maghrib, prefs.getInt("offset_Maghrib", 0)),
                        waitMinutes = prefs.getInt("eqama_wait_Maghrib", 12)
                    ),
                    DayPrayerEntry(
                        index = 4,
                        name = "Isha",
                        timeStr = prefs.getString("custom_time_Isha", "")?.takeIf { it.isNotBlank() }
                            ?: applyOffset(rawTimes.isha, prefs.getInt("offset_Isha", 0)),
                        waitMinutes = prefs.getInt("eqama_wait_Isha", 20)
                    ),
                    DayPrayerEntry(
                        index = 5,
                        name = "Jumuah",
                        timeStr = prefs.getString("custom_time_Jumuah", "")?.takeIf { it.isNotBlank() }
                            ?: applyOffset(rawTimes.dhuhr, prefs.getInt("offset_Jumuah", 0)),
                        waitMinutes = prefs.getInt("eqama_wait_Jumuah", 25),
                        isJumuahOnlyFriday = true
                    )
                )

                for (entry in entries) {
                    // Respect individual prayer ON/OFF toggle
                    if (!prefs.getBoolean("adhan_enabled_${entry.name}", true)) continue

                    // On Fridays, Jumu'ah replaces Dhuhr when enabled; Jumu'ah never fires on other days
                    if (entry.isJumuahOnlyFriday && !isFriday) continue
                    if (entry.name == "Dhuhr" && isFriday && jumuahEnabled) continue

                    val parts = entry.timeStr.split(":")
                    if (parts.size != 2) continue
                    val hour = parts[0].toIntOrNull() ?: continue
                    val minute = parts[1].toIntOrNull() ?: continue

                    val adhanCal = (dayCal.clone() as Calendar).apply {
                        set(Calendar.HOUR_OF_DAY, hour)
                        set(Calendar.MINUTE, minute)
                        set(Calendar.SECOND, 0)
                        set(Calendar.MILLISECOND, 0)
                        if (clockOffsetMinutes != 0) {
                            add(Calendar.MINUTE, -clockOffsetMinutes)
                        }
                    }
                    val adhanTriggerMs = adhanCal.timeInMillis

                    // Schedule Adhan alarm if it is strictly in the future
                    if (adhanTriggerMs > nowMs + MIN_FUTURE_LEAD_MS) {
                        val reqCode = adhanRequestCode(dayOffset, entry.index)
                        val scheduled = scheduleSingleAlarm(
                            context = appContext,
                            alarmManager = alarmManager,
                            requestCode = reqCode,
                            dayOffset = dayOffset,
                            triggerAtMillis = adhanTriggerMs,
                            prayerName = entry.name,
                            isIqamah = false
                        )
                        if (scheduled) {
                            armedAdhanCount++
                            if (earliestTimeMs == null || adhanTriggerMs < earliestTimeMs) {
                                earliestTimeMs = adhanTriggerMs
                                earliestPrayer = entry.name
                                earliestIsIqamah = false
                            }
                        }
                    }

                    // Schedule Iqamah alarm INDEPENDENTLY so when Adhan fires and triggers scheduleAll(),
                    // today's upcoming Iqamah is PRESERVED instead of cancelled & pushed to tomorrow!
                    if (entry.waitMinutes > 0) {
                        val iqamahTriggerMs = adhanTriggerMs + (entry.waitMinutes * 60_000L)
                        if (iqamahTriggerMs > nowMs + MIN_FUTURE_LEAD_MS) {
                            val reqCode = iqamahRequestCode(dayOffset, entry.index)
                            val scheduled = scheduleSingleAlarm(
                                context = appContext,
                                alarmManager = alarmManager,
                                requestCode = reqCode,
                                dayOffset = dayOffset,
                                triggerAtMillis = iqamahTriggerMs,
                                prayerName = entry.name,
                                isIqamah = true
                            )
                            if (scheduled) {
                                armedIqamahCount++
                                if (earliestTimeMs == null || iqamahTriggerMs < earliestTimeMs) {
                                    earliestTimeMs = iqamahTriggerMs
                                    earliestPrayer = entry.name
                                    earliestIsIqamah = true
                                }
                            }
                        }
                    }
                }
            }

            prefs.edit()
                .putInt("armed_adhan_count", armedAdhanCount)
                .putInt("armed_iqamah_count", armedIqamahCount)
                .putLong("next_alarm_time_ms", earliestTimeMs ?: 0L)
                .putString("next_alarm_prayer", earliestPrayer.orEmpty())
                .putBoolean("next_alarm_is_iqamah", earliestIsIqamah)
                .putLong("last_scheduled_at", nowMs)
                .apply()

            // Keep a periodic 6-hour watchdog running so alarms stay armed day after day
            AdhanNotificationWorker.ensureWatchdog(appContext)
        } catch (t: Throwable) {
            t.printStackTrace()
        }
    }

    /**
     * Lightweight re-sync hook for Activity.onResume() (e.g., after returning from system settings).
     */
    fun ensureScheduled(context: Context) {
        val prefs = context.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        if (!prefs.getBoolean("auto_adhan_enabled", true)) return
        scheduleAll(context)
    }

    fun getScheduledStatus(context: Context): ScheduledStatus {
        val prefs = context.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        val autoAdhanEnabled = prefs.getBoolean("auto_adhan_enabled", true)
        val enabledDailyCount = dailyPrayerNames.count { prefs.getBoolean("adhan_enabled_$it", true) }
        val jumuahEnabled = prefs.getBoolean("adhan_enabled_Jumuah", true)
        val armedAdhanCount = prefs.getInt("armed_adhan_count", 0)
        val armedIqamahCount = prefs.getInt("armed_iqamah_count", 0)
        val nextMs = prefs.getLong("next_alarm_time_ms", 0L).takeIf { it > System.currentTimeMillis() }
        val nextPrayer = prefs.getString("next_alarm_prayer", "")?.takeIf { it.isNotBlank() }
        val nextIsIqamah = prefs.getBoolean("next_alarm_is_iqamah", false)

        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
        val exactGranted = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            alarmManager.canScheduleExactAlarms()
        } else {
            true
        }

        val pm = context.getSystemService(Context.POWER_SERVICE) as PowerManager
        val batteryUnrestricted = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            pm.isIgnoringBatteryOptimizations(context.packageName)
        } else {
            true
        }

        val nm = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val fullScreenAllowed = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            nm.canUseFullScreenIntent()
        } else {
            true
        }

        return ScheduledStatus(
            autoAdhanEnabled = autoAdhanEnabled,
            enabledDailyCount = enabledDailyCount,
            jumuahEnabled = jumuahEnabled,
            armedAdhanCount = armedAdhanCount,
            armedIqamahCount = armedIqamahCount,
            nextAlarmTimeMs = nextMs,
            nextAlarmPrayer = nextPrayer,
            nextAlarmIsIqamah = nextIsIqamah,
            exactAlarmGranted = exactGranted,
            batteryUnrestricted = batteryUnrestricted,
            fullScreenIntentAllowed = fullScreenAllowed
        )
    }

    private fun adhanRequestCode(dayOffset: Int, index: Int): Int = 1000 + dayOffset * 10 + index
    private fun iqamahRequestCode(dayOffset: Int, index: Int): Int = 2000 + dayOffset * 10 + index

    private fun buildAction(prayerName: String, isIqamah: Boolean, dayOffset: Int): String =
        if (isIqamah) {
            "com.example.ACTION_IQAMAH_ALARM_${prayerName}_D$dayOffset"
        } else {
            "com.example.ACTION_ADHAN_ALARM_${prayerName}_D$dayOffset"
        }

    private fun scheduleSingleAlarm(
        context: Context,
        alarmManager: AlarmManager,
        requestCode: Int,
        dayOffset: Int,
        triggerAtMillis: Long,
        prayerName: String,
        isIqamah: Boolean
    ): Boolean {
        val intent = Intent(context, AdhanAlarmReceiver::class.java).apply {
            action = buildAction(prayerName, isIqamah, dayOffset)
            putExtra(EXTRA_PRAYER_NAME, prayerName)
            putExtra(EXTRA_IS_IQAMAH, isIqamah)
            putExtra(EXTRA_TRIGGER_TIME_MS, triggerAtMillis)
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        return try {
            val canScheduleExact = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                alarmManager.canScheduleExactAlarms()
            } else {
                true
            }

            if (canScheduleExact) {
                // setAlarmClock is the highest-priority wake API on Android:
                // it wakes the device on the exact second even through Doze & OEM battery savers.
                val showIntent = PendingIntent.getActivity(
                    context,
                    requestCode + 5000,
                    Intent(context, MainActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                    },
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                val info = AlarmManager.AlarmClockInfo(triggerAtMillis, showIntent)
                alarmManager.setAlarmClock(info, pendingIntent)
            } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                alarmManager.setAndAllowWhileIdle(
                    AlarmManager.RTC_WAKEUP,
                    triggerAtMillis,
                    pendingIntent
                )
            } else {
                alarmManager.set(
                    AlarmManager.RTC_WAKEUP,
                    triggerAtMillis,
                    pendingIntent
                )
            }
            true
        } catch (_: SecurityException) {
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    alarmManager.setAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        triggerAtMillis,
                        pendingIntent
                    )
                } else {
                    alarmManager.set(
                        AlarmManager.RTC_WAKEUP,
                        triggerAtMillis,
                        pendingIntent
                    )
                }
                true
            } catch (_: Exception) {
                false
            }
        } catch (_: Exception) {
            false
        }
    }

    fun cancelAll(context: Context) {
        try {
            val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

            // Cancel all multi-day alarms
            for (dayOffset in 0 until SCHEDULE_DAYS) {
                prayerNames.forEachIndexed { index, name ->
                    for (isIqamah in listOf(false, true)) {
                        val reqCode = if (isIqamah) iqamahRequestCode(dayOffset, index) else adhanRequestCode(dayOffset, index)
                        val intent = Intent(context, AdhanAlarmReceiver::class.java).apply {
                            action = buildAction(name, isIqamah, dayOffset)
                        }
                        val pi = PendingIntent.getBroadcast(
                            context,
                            reqCode,
                            intent,
                            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
                        )
                        if (pi != null) {
                            alarmManager.cancel(pi)
                            pi.cancel()
                        }
                    }
                }
            }

            // Also cancel any legacy single-day alarms created by older versions
            prayerNames.forEachIndexed { index, name ->
                for (isIqamah in listOf(false, true)) {
                    val reqCode = if (isIqamah) 2000 + index else 1000 + index
                    val intent = Intent(context, AdhanAlarmReceiver::class.java).apply {
                        action = if (isIqamah) {
                            "com.example.ACTION_IQAMAH_ALARM_$name"
                        } else {
                            "com.example.ACTION_ADHAN_ALARM_$name"
                        }
                    }
                    val pi = PendingIntent.getBroadcast(
                        context,
                        reqCode,
                        intent,
                        PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
                    )
                    if (pi != null) {
                        alarmManager.cancel(pi)
                        pi.cancel()
                    }
                }
            }
        } catch (t: Throwable) {
            t.printStackTrace()
        }
    }

    private fun applyOffset(timeStr: String, offsetMinutes: Int): String {
        if (offsetMinutes == 0) return timeStr
        return try {
            val parts = timeStr.split(":")
            if (parts.size != 2) return timeStr
            val h = parts[0].toInt()
            val m = parts[1].toInt()
            val totalMinutes = ((h * 60 + m + offsetMinutes) % 1440 + 1440) % 1440
            String.format(java.util.Locale.US, "%02d:%02d", totalMinutes / 60, totalMinutes % 60)
        } catch (_: Exception) {
            timeStr
        }
    }
}
