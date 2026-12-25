package com.example.alarm

import android.app.KeyguardManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.ui.theme.MyApplicationTheme
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AdhanAlarmActivity : ComponentActivity() {

    private val stoppedReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context?, intent: Intent?) {
            finish()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableWakeLockScreen()
        enableEdgeToEdge()

        val filter = IntentFilter(AdhanPlaybackService.ACTION_ADHAN_STOPPED)
        ContextCompat.registerReceiver(
            this,
            stoppedReceiver,
            filter,
            ContextCompat.RECEIVER_NOT_EXPORTED
        )

        val prayerName = intent.getStringExtra(AdhanAlarmScheduler.EXTRA_PRAYER_NAME) ?: "Fajr"
        val isIqamah = intent.getBooleanExtra(AdhanAlarmScheduler.EXTRA_IS_IQAMAH, false)
        val prefs = getSharedPreferences("islamic_settings", Context.MODE_PRIVATE)
        val appLang = prefs.getString("language", "en") ?: "en"

        setContent {
            MyApplicationTheme {
                BackHandler {
                    stopAdhanAndClose()
                }
                AdhanAlarmScreen(
                    prayerName = prayerName,
                    isIqamah = isIqamah,
                    appLang = appLang,
                    onStop = { stopAdhanAndClose() },
                    onOpenApp = {
                        AdhanPlaybackService.stop(this)
                        startActivity(
                            Intent(this, MainActivity::class.java).apply {
                                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                            }
                        )
                        finish()
                    }
                )
            }
        }
    }

    private fun enableWakeLockScreen() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
            setShowWhenLocked(true)
            setTurnScreenOn(true)
            val km = getSystemService(Context.KEYGUARD_SERVICE) as KeyguardManager
            km.requestDismissKeyguard(this, null)
        } else {
            @Suppress("DEPRECATION")
            window.addFlags(
                WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
                        WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON or
                        WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON or
                        WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD
            )
        }
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
    }

    private fun stopAdhanAndClose() {
        AdhanPlaybackService.stop(this)
        finish()
    }

    override fun onDestroy() {
        try {
            unregisterReceiver(stoppedReceiver)
        } catch (_: Exception) {
        }
        super.onDestroy()
    }
}

@Composable
private fun AdhanAlarmScreen(
    prayerName: String,
    isIqamah: Boolean,
    appLang: String,
    onStop: () -> Unit,
    onOpenApp: () -> Unit
) {
    var nowText by remember { mutableStateOf(SimpleDateFormat("hh:mm a", Locale.US).format(Date())) }
    LaunchedEffect(Unit) {
        while (true) {
            nowText = SimpleDateFormat("hh:mm a", Locale.US).format(Date())
            delay(1000)
        }
    }

    val pulseTransition = rememberInfiniteTransition(label = "adhan_pulse")
    val pulseScale by pulseTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.14f,
        animationSpec = infiniteRepeatable(
            animation = tween(900),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse_scale"
    )

    val arabicName = when (prayerName.lowercase(Locale.US)) {
        "fajr" -> "الفجر"
        "dhuhr", "zuhr" -> "الظهر"
        "jumuah", "juma" -> "الجمعة"
        "asr" -> "العصر"
        "maghrib", "magrib" -> "المغرب"
        "isha" -> "العشاء"
        else -> prayerName
    }

    val amharicName = when (prayerName.lowercase(Locale.US)) {
        "fajr" -> "ፈጅር (ሱብህ)"
        "dhuhr", "zuhr" -> "ዙህር"
        "jumuah", "juma" -> "ጁምዓ"
        "asr" -> "ዐስር"
        "maghrib", "magrib" -> "መግሪብ"
        "isha" -> "ዒሻእ"
        else -> prayerName
    }

    val headingText = when {
        isIqamah && appLang == "am" -> "የኢቃማህ ጥሪ"
        isIqamah && appLang == "ar" -> "إقامة الصلاة"
        isIqamah -> "IQAMAH TIME"
        appLang == "am" -> "የአዛን ጥሪ"
        appLang == "ar" -> "حان وقت الأذان"
        else -> "ADHAN TIME"
    }

    val subtitleText = when {
        isIqamah && appLang == "am" -> "ሶላት ሊጀመር ነው፤ እባክዎ ተሰለፉ!"
        isIqamah && appLang == "ar" -> "أقيموا الصلاة يرحمكم الله"
        isIqamah -> "Iqamah has started. Please line up for prayer."
        prayerName.lowercase(Locale.US) == "fajr" -> "الصلاة خير من النوم\n" +
            if (appLang == "am") "ሶላት ከእንቅልፍ ይበልጣል" else "Prayer is better than sleep"
        appLang == "am" -> "حي على الصلاة • የሶላት ሰዓት ደርሷል"
        appLang == "ar" -> "حي على الصلاة • حي على الفلاح"
        else -> "حي على الصلاة • Come to Prayer"
    }

    val stopText = when (appLang) {
        "am" -> "አዛን አቁም"
        "ar" -> "إيقاف الأذان"
        else -> "Stop Adhan"
    }

    val openAppText = when (appLang) {
        "am" -> "አፑን ክፈት"
        "ar" -> "فتح التطبيق"
        else -> "Open App"
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF06291F),
                        Color(0xFF0B4F3A),
                        Color(0xFF073124)
                    )
                )
            )
            .safeDrawingPadding()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top badge
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Spacer(modifier = Modifier.height(16.dp))
                Surface(
                    shape = RoundedCornerShape(24.dp),
                    color = Color(0xFFFFCC00).copy(alpha = 0.16f),
                    border = BorderStroke(1.5.dp, Color(0xFFFFCC00))
                ) {
                    Text(
                        text = headingText,
                        color = Color(0xFFFFCC00),
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 15.sp,
                        letterSpacing = 1.5.sp,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                    )
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = nowText,
                    color = Color.White,
                    fontSize = 44.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace
                )
            }

            // Center pulsing alarm medallion & prayer info
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(136.dp)
                        .scale(pulseScale)
                        .background(Color(0xFFD4AF37).copy(alpha = 0.18f), CircleShape)
                        .border(2.5.dp, Color(0xFFD4AF37), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(96.dp)
                            .background(Color(0xFFD4AF37), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.NotificationsActive,
                            contentDescription = headingText,
                            tint = Color(0xFF06291F),
                            modifier = Modifier.size(50.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(28.dp))

                Text(
                    text = arabicName,
                    color = Color(0xFFF6E6B4),
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (appLang == "am") amharicName else prayerName,
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = subtitleText,
                    color = Color(0xFFDCEEE6),
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center,
                    lineHeight = 24.sp
                )
            }

            // Bottom action buttons
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Button(
                    onClick = onStop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp)
                        .testTag("stop_adhan_alarm_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))
                ) {
                    Icon(
                        imageVector = Icons.Default.Stop,
                        contentDescription = stopText,
                        tint = Color.White,
                        modifier = Modifier.size(26.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = stopText,
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                OutlinedButton(
                    onClick = onOpenApp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("open_app_from_adhan_button"),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.5.dp, Color(0xFFFFCC00))
                ) {
                    Text(
                        text = openAppText,
                        color = Color(0xFFFFCC00),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}
