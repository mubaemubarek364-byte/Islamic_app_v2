package com.example.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.core.content.FileProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream

object AppSharer {

    /**
     * Copies the installed APK into cacheDir/shared_apk and launches the Android share chooser
     * so users can send the real installable APK via Telegram, WhatsApp, Bluetooth, Quick Share, etc.
     */
    suspend fun shareAppApk(context: Context, appLang: String) {
        val shareTitle = when (appLang) {
            "am" -> "አፑን አጋራ (Islamic App)"
            "ar" -> "مشاركة التطبيق"
            else -> "Share Islamic App"
        }

        val apkUri = withContext(Dispatchers.IO) {
            try {
                val sourceApk = File(context.applicationInfo.sourceDir)
                if (!sourceApk.exists()) return@withContext null

                val sharedDir = File(context.cacheDir, "shared_apk")
                if (!sharedDir.exists()) {
                    sharedDir.mkdirs()
                }
                val destApk = File(sharedDir, "Islamic_App.apk")
                FileInputStream(sourceApk).use { input ->
                    FileOutputStream(destApk).use { output ->
                        input.copyTo(output)
                    }
                }
                FileProvider.getUriForFile(
                    context,
                    "${context.packageName}.fileprovider",
                    destApk
                )
            } catch (_: Exception) {
                null
            }
        }

        val shareMessage = when (appLang) {
            "am" -> "Islamic App — የሶላት ሰዓት፣ ቁርኣን፣ ቂብላ፣ ዱዓ እና ተስቢህ በአንድ ላይ!"
            "ar" -> "Islamic App — أوقات الصلاة، القرآن، القبلة، الأدعية والتسبيح في تطبيق واحد!"
            else -> "Islamic App — Prayer Times, Quran, Qibla, Duas & Tasbih all in one!"
        }

        withContext(Dispatchers.Main) {
            if (apkUri != null) {
                val intent = Intent(Intent.ACTION_SEND).apply {
                    type = "application/vnd.android.package-archive"
                    putExtra(Intent.EXTRA_STREAM, apkUri)
                    putExtra(Intent.EXTRA_SUBJECT, "Islamic App")
                    putExtra(Intent.EXTRA_TEXT, shareMessage)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                val chooser = Intent.createChooser(intent, shareTitle).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                try {
                    context.startActivity(chooser)
                    return@withContext
                } catch (_: ActivityNotFoundException) {
                    // Fall through to generic octet-stream APK share below
                } catch (_: Exception) {
                    // Fall through to generic fallback below
                }

                // Fallback MIME type for devices/apps that filter out package-archive
                val genericIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "*/*"
                    putExtra(Intent.EXTRA_STREAM, apkUri)
                    putExtra(Intent.EXTRA_SUBJECT, "Islamic App.apk")
                    putExtra(Intent.EXTRA_TEXT, shareMessage)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                try {
                    context.startActivity(
                        Intent.createChooser(genericIntent, shareTitle).apply {
                            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        }
                    )
                    return@withContext
                } catch (_: Exception) {
                    // Fall through to text share error toast
                }
            }

            Toast.makeText(
                context,
                when (appLang) {
                    "am" -> "አፑን ለማጋራት አልተቻለም። እባክዎ እንደገና ይሞክሩ።"
                    "ar" -> "تعذرت مشاركة التطبيق. يرجى المحاولة مرة أخرى."
                    else -> "Could not share APK. Please try again."
                },
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
