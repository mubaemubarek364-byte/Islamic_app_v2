package com.example.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.media.RingtoneManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.Worker
import androidx.work.WorkerParameters
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.ExistingWorkPolicy
import androidx.work.workDataOf
import com.example.data.PrayerTimesCalculator
import java.util.Calendar
import java.util.concurrent.TimeUnit
import java.util.Locale

class AdhanNotificationWorker(
    context: Context,
    workerParams: WorkerParameters
) : Worker(context, workerParams) {

    override fun doWork(): Result {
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

        // Get localized prayer names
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
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm) // System standard alarm icon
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
            // Schedule exact full-screen AlarmManager alarms with real Adhan audio
            com.example.alarm.AdhanAlarmScheduler.scheduleAll(context)
        }
    }
}
