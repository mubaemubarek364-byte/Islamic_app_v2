package com.example.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.media.RingtoneManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.example.alarm.AdhanAlarmScheduler
import java.util.Locale
import java.util.concurrent.TimeUnit

class AdhanNotificationWorker(
    context: Context,
    workerParams: WorkerParameters
) : Worker(context, workerParams) {

    override fun doWork(): Result {
        val workType = inputData.getString("WORK_TYPE")
        if (workType == "WATCHDOG") {
            val prefs = applicationContext.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
            if (prefs.getBoolean("auto_adhan_enabled", true)) {
                AdhanAlarmScheduler.scheduleAll(applicationContext)
            }
            com.example.alarm.DhikrReminderScheduler.ensureScheduled(applicationContext)
            return Result.success()
        }

        val prayerName = inputData.getString("PRAYER_NAME") ?: "Prayer"
        val isIqamah = inputData.getBoolean("IS_IQAMAH", false)
        if (isIqamah) {
            showIqamahNotification(applicationContext, prayerName)
        } else {
            showNotification(applicationContext, prayerName)
        }
        return Result.success()
    }

    private fun showNotification(context: Context, prayerName: String) {
        val channelId = "adhan_notifications"
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Adhan Prayers"
            val descriptionText = "Notifications for daily prayers"
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(channelId, name, importance).apply {
                description = descriptionText
            }
            notificationManager.createNotificationChannel(channel)
        }

        val localizedName = when (prayerName.lowercase(Locale.US)) {
            "fajr" -> "Fajr / ፈጅር"
            "dhuhr" -> "Dhuhr / ዙህር"
            "asr" -> "Asr / አስር"
            "maghrib" -> "Maghrib / መግሪብ"
            "isha" -> "Isha / ኢሻ"
            else -> prayerName
        }

        val message = when (prayerName.lowercase(Locale.US)) {
            "fajr" -> "የፈጅር ሰላት ደርሷል፤ ተነሱ ስገዱ። (Assalatu khayrun minan nawm)"
            "dhuhr" -> "የዙህር ሰላት ሰዓት ደርሷል፤ ሰላታችሁን በሰዓቱ ስገዱ።"
            "asr" -> "የአስር ሰላት ሰዓት ደርሷል፤ ሰላታችሁን በሰዓቱ ስገዱ።"
            "maghrib" -> "የመግሪብ ሰላት ሰዓት ደርሷል፤ ሰላታችሁን በሰዓቱ ስገዱ።"
            "isha" -> "የኢሻ ሰላት ሰዓት ደርሷል፤ ሰላታችሁን በሰዓቱ ስገዱ።"
            else -> "የሰላት ሰዓት ደርሷል።"
        }

        val notificationSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)

        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle("የሶላት ጥሪ / Adhan Notification")
            .setContentText("$localizedName: $message")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setSound(notificationSoundUri)
            .setAutoCancel(true)

        notificationManager.notify(prayerName.hashCode(), builder.build())
    }

    private fun showIqamahNotification(context: Context, prayerName: String) {
        val channelId = "iqamah_notifications"
        val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Iqamah Prayers"
            val descriptionText = "Notifications for Iqamah times"
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(channelId, name, importance).apply {
                description = descriptionText
            }
            notificationManager.createNotificationChannel(channel)
        }

        val localizedName = when (prayerName.lowercase(Locale.US)) {
            "fajr" -> "Fajr / ፈጅር"
            "dhuhr" -> "Dhuhr / ዙህር"
            "asr" -> "Asr / አስር"
            "maghrib" -> "Maghrib / መግሪብ"
            "isha" -> "Isha / ኢሻ"
            else -> prayerName
        }

        val message = when (prayerName.lowercase(Locale.US)) {
            "fajr" -> "የሱብሂ (ፈጅር) ሶላት ኢቃማህ ደርሷል፤ ተሰለፉ።"
            "dhuhr" -> "የዙህር ሶላት ኢቃማህ ደርሷል፤ ተሰለፉ።"
            "asr" -> "የዐስር ሶላት ኢቃማህ ደርሷል፤ ተሰለፉ።"
            "maghrib" -> "የመግሪብ ሶላት ኢቃማህ ደርሷል፤ ተሰለፉ።"
            "isha" -> "የዒሻእ ሶላት ኢቃማህ ደርሷል፤ ተሰለፉ።"
            else -> "የሶላት ኢቃማህ ደርሷል።"
        }

        val notificationSoundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION)

        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle("የኢቃማህ ጥሪ / Iqamah Notification")
            .setContentText("$localizedName: $message")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setSound(notificationSoundUri)
            .setAutoCancel(true)

        notificationManager.notify((prayerName + "_iqamah").hashCode(), builder.build())
    }

    companion object {
        private const val WATCHDOG_WORK_NAME = "ADHAN_ALARM_WATCHDOG"

        fun ensureWatchdog(context: Context) {
            try {
                val request = PeriodicWorkRequestBuilder<AdhanNotificationWorker>(
                    6, TimeUnit.HOURS
                )
                    .setInputData(androidx.work.workDataOf("WORK_TYPE" to "WATCHDOG"))
                    .build()
                WorkManager.getInstance(context).enqueueUniquePeriodicWork(
                    WATCHDOG_WORK_NAME,
                    ExistingPeriodicWorkPolicy.KEEP,
                    request
                )
            } catch (t: Throwable) {
                t.printStackTrace()
            }
        }

        fun cancelWatchdog(context: Context) {
            try {
                WorkManager.getInstance(context).cancelUniqueWork(WATCHDOG_WORK_NAME)
            } catch (t: Throwable) {
                t.printStackTrace()
            }
        }

        fun schedulePrayerNotifications(context: Context, lat: Double, lng: Double) {
            try {
                // Cancel legacy delayed WorkManager jobs to prevent duplicate/silent notifications
                val workManager = WorkManager.getInstance(context)
                for (name in listOf("Fajr", "Dhuhr", "Asr", "Maghrib", "Isha")) {
                    workManager.cancelUniqueWork("PRAYER_WORK_$name")
                    workManager.cancelUniqueWork("IQAMAH_WORK_$name")
                }
            } catch (t: Throwable) {
                t.printStackTrace()
            }
            // Schedule rolling 4-day exact AlarmClock alarms + 6-hour watchdog
            AdhanAlarmScheduler.scheduleAll(context)
        }
    }
}
