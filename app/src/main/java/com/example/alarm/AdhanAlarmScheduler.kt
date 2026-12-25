package com.example.alarm

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import com.example.MainActivity
import com.example.data.PrayerTimesCalculator
import java.util.Calendar

object AdhanAlarmScheduler {

    val prayerNames = listOf("Fajr", "Dhuhr", "Asr", "Maghrib", "Isha", "Jumuah")

    const val EXTRA_PRAYER_NAME = "extra_prayer_name"
    const val EXTRA_IS_IQAMAH = "extra_is_iqamah"
    const val EXTRA_IS_TEST = "extra_is_test"

    fun scheduleAll(context: Context) {
        try {
            val prefs = context.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
            val autoAdhanEnabled = prefs.getBoolean("auto_adhan_enabled", true)

            cancelAll(context)
            if (!autoAdhanEnabled) return

            val lat = prefs.getFloat("latitude", 9.0192f).toDouble()
            val lng = prefs.getFloat("longitude", 38.7468f).toDouble()
            val tz = prefs.getFloat("timezone_offset", 3.0f).toDouble()
            val methodName = prefs.getString("calc_method", "MWL") ?: "MWL"
            val method = try {
                PrayerTimesCalculator.CalculationMethod.valueOf(methodName)
            } catch (_: Exception) {
                PrayerTimesCalculator.CalculationMethod.MWL
            }

            val selectedTz = java.util.SimpleTimeZone(
                Math.round(tz * 3600000.0).toInt(),
                com.example.data.WorldLocations.formatUtcOffset(tz)
            )
            val calendar = Calendar.getInstance(selectedTz)
            val clockOffsetMinutes = prefs.getInt("clock_offset_minutes", 0)
            if (clockOffsetMinutes != 0) {
                calendar.add(Calendar.MINUTE, clockOffsetMinutes)
            }

            val rawTimes = PrayerTimesCalculator.calculateTimes(
                latitude = lat,
                longitude = lng,
                timezoneOffset = tz,
                calendar = calendar,
                method = method
            )

            val jumuahEnabled = prefs.getBoolean("adhan_enabled_Jumuah", true)

            data class ScheduleEntry(
                val name: String,
                val timeStr: String,
                val waitMinutes: Int,
                val isJumuahOnlyFriday: Boolean = false
            )

            val entries = listOf(
                ScheduleEntry(
                    name = "Fajr",
                    timeStr = prefs.getString("custom_time_Fajr", "")?.takeIf { it.isNotBlank() }
                        ?: applyOffset(rawTimes.fajr, prefs.getInt("offset_Fajr", 0)),
                    waitMinutes = prefs.getInt("eqama_wait_Fajr", 24)
                ),
                ScheduleEntry(
                    name = "Dhuhr",
                    timeStr = prefs.getString("custom_time_Dhuhr", "")?.takeIf { it.isNotBlank() }
                        ?: applyOffset(rawTimes.dhuhr, prefs.getInt("offset_Dhuhr", 0)),
                    waitMinutes = prefs.getInt("eqama_wait_Dhuhr", 15)
                ),
                ScheduleEntry(
                    name = "Asr",
                    timeStr = prefs.getString("custom_time_Asr", "")?.takeIf { it.isNotBlank() }
                        ?: applyOffset(rawTimes.asr, prefs.getInt("offset_Asr", 0)),
                    waitMinutes = prefs.getInt("eqama_wait_Asr", 15)
                ),
                ScheduleEntry(
                    name = "Maghrib",
                    timeStr = prefs.getString("custom_time_Maghrib", "")?.takeIf { it.isNotBlank() }
                        ?: applyOffset(rawTimes.maghrib, prefs.getInt("offset_Maghrib", 0)),
                    waitMinutes = prefs.getInt("eqama_wait_Maghrib", 12)
                ),
                ScheduleEntry(
                    name = "Isha",
                    timeStr = prefs.getString("custom_time_Isha", "")?.takeIf { it.isNotBlank() }
                        ?: applyOffset(rawTimes.isha, prefs.getInt("offset_Isha", 0)),
                    waitMinutes = prefs.getInt("eqama_wait_Isha", 20)
                ),
                ScheduleEntry(
                    name = "Jumuah",
                    timeStr = prefs.getString("custom_time_Jumuah", "")?.takeIf { it.isNotBlank() }
                        ?: applyOffset(rawTimes.dhuhr, prefs.getInt("offset_Jumuah", 0)),
                    waitMinutes = prefs.getInt("eqama_wait_Jumuah", 25),
                    isJumuahOnlyFriday = true
                )
            )

            val nowMs = System.currentTimeMillis()
            val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager

            entries.forEachIndexed { index, entry ->
                // Respect individual prayer Adhan ON/OFF toggle
                val isPrayerEnabled = prefs.getBoolean("adhan_enabled_${entry.name}", true)
                if (!isPrayerEnabled) return@forEachIndexed

                val parts = entry.timeStr.split(":")
                if (parts.size != 2) return@forEachIndexed
                val hour = parts[0].toIntOrNull() ?: return@forEachIndexed
                val minute = parts[1].toIntOrNull() ?: return@forEachIndexed

                // Compute next Adhan trigger time in selected city's timezone
                val adhanCal = Calendar.getInstance(selectedTz).apply {
                    timeInMillis = nowMs
                    if (clockOffsetMinutes != 0) {
                        add(Calendar.MINUTE, clockOffsetMinutes)
                    }
                    set(Calendar.HOUR_OF_DAY, hour)
                    set(Calendar.MINUTE, minute)
                    set(Calendar.SECOND, 0)
                    set(Calendar.MILLISECOND, 0)
                    if (clockOffsetMinutes != 0) {
                        add(Calendar.MINUTE, -clockOffsetMinutes)
                    }
                }
                if (adhanCal.timeInMillis <= nowMs + 1000L) {
                    adhanCal.add(Calendar.DAY_OF_YEAR, 1)
                }

                // Jumu'ah rings strictly on Fridays
                if (entry.isJumuahOnlyFriday) {
                    var safety = 0
                    while (adhanCal.get(Calendar.DAY_OF_WEEK) != Calendar.FRIDAY && safety < 8) {
                        adhanCal.add(Calendar.DAY_OF_YEAR, 1)
                        safety++
                    }
                } else if (entry.name == "Dhuhr" && jumuahEnabled) {
                    // On Friday, Jumu'ah replaces Dhuhr when Jumu'ah tracking is enabled
                    var safety = 0
                    while (adhanCal.get(Calendar.DAY_OF_WEEK) == Calendar.FRIDAY && safety < 3) {
                        adhanCal.add(Calendar.DAY_OF_YEAR, 1)
                        safety++
                    }
                }

                scheduleSingleAlarm(
                    context = context,
                    alarmManager = alarmManager,
                    requestCode = 1000 + index,
                    triggerAtMillis = adhanCal.timeInMillis,
                    prayerName = entry.name,
                    isIqamah = false,
                    useAlarmClock = true
                )

                // Schedule exact Iqamah alarm tied to this prayer's Adhan time
                if (entry.waitMinutes >= 0) {
                    val iqamahCal = Calendar.getInstance().apply {
                        timeInMillis = adhanCal.timeInMillis
                        add(Calendar.MINUTE, entry.waitMinutes)
                    }
                    if (iqamahCal.timeInMillis > nowMs + 1000L) {
                        scheduleSingleAlarm(
                            context = context,
                            alarmManager = alarmManager,
                            requestCode = 2000 + index,
                            triggerAtMillis = iqamahCal.timeInMillis,
                            prayerName = entry.name,
                            isIqamah = true,
                            useAlarmClock = false
                        )
                    }
                }
            }
        } catch (t: Throwable) {
            t.printStackTrace()
        }
    }

    private fun scheduleSingleAlarm(
        context: Context,
        alarmManager: AlarmManager,
        requestCode: Int,
        triggerAtMillis: Long,
        prayerName: String,
        isIqamah: Boolean,
        useAlarmClock: Boolean
    ) {
        val intent = Intent(context, AdhanAlarmReceiver::class.java).apply {
            action = if (isIqamah) {
                "com.example.ACTION_IQAMAH_ALARM_$prayerName"
            } else {
                "com.example.ACTION_ADHAN_ALARM_$prayerName"
            }
            putExtra(EXTRA_PRAYER_NAME, prayerName)
            putExtra(EXTRA_IS_IQAMAH, isIqamah)
        }
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        try {
            val canScheduleExact = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                alarmManager.canScheduleExactAlarms()
            } else {
                true
            }

            if (useAlarmClock && canScheduleExact) {
                val showIntent = PendingIntent.getActivity(
                    context,
                    requestCode + 500,
                    Intent(context, MainActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                    },
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                val info = AlarmManager.AlarmClockInfo(triggerAtMillis, showIntent)
                alarmManager.setAlarmClock(info, pendingIntent)
            } else if (canScheduleExact) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    alarmManager.setExactAndAllowWhileIdle(
                        AlarmManager.RTC_WAKEUP,
                        triggerAtMillis,
                        pendingIntent
                    )
                } else {
                    alarmManager.setExact(
                        AlarmManager.RTC_WAKEUP,
                        triggerAtMillis,
                        pendingIntent
                    )
                }
            } else {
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
            }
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
            } catch (_: Exception) {
                // Ignore
            }
        }
    }

    fun cancelAll(context: Context) {
        try {
            val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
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
            String.format("%02d:%02d", totalMinutes / 60, totalMinutes % 60)
        } catch (_: Exception) {
            timeStr
        }
    }
}
