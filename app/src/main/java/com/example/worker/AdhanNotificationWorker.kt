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
                val workManager = WorkManager.getInstance(context)
                val calendar = Calendar.getInstance()
            
            // Calculate today's prayer times (MWL, Standard Asr)
            val times = PrayerTimesCalculator.calculateTimes(
                latitude = lat,
                longitude = lng,
                calendar = calendar,
                method = PrayerTimesCalculator.CalculationMethod.MWL
            )

            val prefs = context.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
            val fajrWait = prefs.getInt("eqama_wait_Fajr", 24)
            val dhuhrWait = prefs.getInt("eqama_wait_Dhuhr", 15)
            val asrWait = prefs.getInt("eqama_wait_Asr", 15)
            val maghribWait = prefs.getInt("eqama_wait_Maghrib", 12)
            val ishaWait = prefs.getInt("eqama_wait_Isha", 20)

            val prayerList = listOf(
                Triple("Fajr", times.fajr, fajrWait),
                Triple("Dhuhr", times.dhuhr, dhuhrWait),
                Triple("Asr", times.asr, asrWait),
                Triple("Maghrib", times.maghrib, maghribWait),
                Triple("Isha", times.isha, ishaWait)
            )

            val nowTimeMs = System.currentTimeMillis()

            for ((prayerName, timeStr, waitMinutes) in prayerList) {
                try {
                    val parts = timeStr.split(":")
                    if (parts.size == 2) {
                        val hour = parts[0].toInt()
                        val minute = parts[1].toInt()
                        
                        // 1. Schedule Adhan (Azan)
                        val prayerCal = Calendar.getInstance().apply {
                            set(Calendar.HOUR_OF_DAY, hour)
                            set(Calendar.MINUTE, minute)
                            set(Calendar.SECOND, 0)
                            set(Calendar.MILLISECOND, 0)
                        }

                        if (prayerCal.timeInMillis <= nowTimeMs) {
                            prayerCal.add(Calendar.DAY_OF_YEAR, 1)
                        }

                        val delay = prayerCal.timeInMillis - nowTimeMs
                        if (delay > 0) {
                            val workRequest = OneTimeWorkRequestBuilder<AdhanNotificationWorker>()
                                .setInitialDelay(delay, TimeUnit.MILLISECONDS)
                                .addTag("PRAYER_NOTIFICATION_${prayerName}")
                                .setInputData(workDataOf(
                                    "PRAYER_NAME" to prayerName,
                                    "IS_IQAMAH" to false
                                ))
                                .build()

                            workManager.enqueueUniqueWork(
                                "PRAYER_WORK_${prayerName}",
                                ExistingWorkPolicy.REPLACE,
                                workRequest
                            )
                        }

                        // 2. Schedule Iqamah (Adhan + waitMinutes)
                        val iqamahCal = Calendar.getInstance().apply {
                            set(Calendar.HOUR_OF_DAY, hour)
                            set(Calendar.MINUTE, minute)
                            set(Calendar.SECOND, 0)
                            set(Calendar.MILLISECOND, 0)
                            add(Calendar.MINUTE, waitMinutes)
                        }

                        if (iqamahCal.timeInMillis <= nowTimeMs) {
                            iqamahCal.add(Calendar.DAY_OF_YEAR, 1)
                        }

                        val iqamahDelay = iqamahCal.timeInMillis - nowTimeMs
                        if (iqamahDelay > 0) {
                            val iqamahWorkRequest = OneTimeWorkRequestBuilder<AdhanNotificationWorker>()
                                .setInitialDelay(iqamahDelay, TimeUnit.MILLISECONDS)
                                .addTag("IQAMAH_NOTIFICATION_${prayerName}")
                                .setInputData(workDataOf(
                                    "PRAYER_NAME" to prayerName,
                                    "IS_IQAMAH" to true
                                ))
                                .build()

                            workManager.enqueueUniqueWork(
                                "IQAMAH_WORK_${prayerName}",
                                ExistingWorkPolicy.REPLACE,
                                iqamahWorkRequest
                            )
                        }
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        } catch (t: Throwable) {
            t.printStackTrace()
        }
    }
}
}
