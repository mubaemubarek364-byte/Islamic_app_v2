package com.example.ui.screens

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Stop
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.IslamicViewModel
import com.example.ui.translation.IslamicTranslations
import java.text.SimpleDateFormat
import java.time.chrono.HijrahDate
import java.time.format.DateTimeFormatter
import java.util.*

@Composable
fun HomeScreen(
    viewModel: IslamicViewModel,
    onMenuClick: () -> Unit,
    onNavigateToSettings: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val currentDateTime by viewModel.currentDateTime.collectAsState()
    val prayerTimes by viewModel.prayerTimes.collectAsState()
    val nextPrayerName by viewModel.nextPrayerName.collectAsState()
    val nextPrayerCountdown by viewModel.nextPrayerCountdown.collectAsState()
    val locationName by viewModel.locationName.collectAsState()
    val tempVal by viewModel.temperature.collectAsState()
    val appLang by viewModel.appLanguage.collectAsState()

    val nextIqamahName by viewModel.nextIqamahName.collectAsState()
    val nextIqamahCountdown by viewModel.nextIqamahCountdown.collectAsState()
    val selectedMuazzinIndex by viewModel.selectedMuazzinIndex.collectAsState()
    val selectedIqamahSoundIndex by viewModel.selectedIqamahSoundIndex.collectAsState()
    val autoAdhanEnabled by viewModel.autoAdhanEnabled.collectAsState()
    val isAdhanPlaying by viewModel.isAdhanPlaying.collectAsState()
    val isIqamahPlaying by viewModel.isIqamahPlaying.collectAsState()

    // Determine AM/PM
    val hour24 = currentDateTime.get(Calendar.HOUR_OF_DAY)
    val isPm = hour24 >= 12
    val hour12 = currentDateTime.get(Calendar.HOUR)
    val displayHour = if (hour12 == 0) 12 else hour12
    val minute = currentDateTime.get(Calendar.MINUTE)
    val second = currentDateTime.get(Calendar.SECOND)

    val timeString = String.format("%02d:%02d", displayHour, minute)
    val secString = String.format("%02d", second)

    // Current date calculations with elegant month names so they look completely distinct
    val sdfDate = SimpleDateFormat("dd MMM yyyy", Locale.US)
    val gregDateString = sdfDate.format(currentDateTime.time).uppercase()

    // Hijri date calculation with month names
    val hijriDateString = remember(currentDateTime) {
        try {
            val date = HijrahDate.now()
            val formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.US)
            date.format(formatter).uppercase()
        } catch (e: Throwable) {
            "29 MUHARRAM 1448"
        }
    }

    // Auto-cycle state between Gregorian and Hijri every 4 seconds, making it narrower/compact (tebeb)
    var showHijri by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        while (true) {
            kotlinx.coroutines.delay(4000)
            showHijri = !showHijri
        }
    }

    // Days of the week highlight helper
    val dayOfWeek = currentDateTime.get(Calendar.DAY_OF_WEEK) // SUN=1, MON=2, ... SAT=7
    val days = listOf("SUN", "MON", "TUES", "WED", "THURS", "FRI", "SAT")

    // Dynamic Calculated prayer times
    val times = prayerTimes ?: com.example.data.PrayerTimesCalculator.PrayerTimes(
        fajr = "04:56",
        sunrise = "06:12",
        dhuhr = "12:30",
        asr = "15:55", // 03:55 PM
        maghrib = "18:48", // 06:48 PM
        isha = "20:00" // 08:00 PM
    )

    // Convert 24h string to 12h display
    fun formatTo12Hour(time24: String): String {
        return try {
            val parts = time24.split(":")
            val h = parts[0].toInt()
            val m = parts[1].toInt()
            val h12 = if (h % 12 == 0) 12 else h % 12
            String.format("%02d:%02d", h12, m)
        } catch (e: Exception) {
            time24
        }
    }

    // Collect dynamic Iqamah waiting times from ViewModel
    val fajrEqamaWait by viewModel.fajrEqamaWait.collectAsState()
    val dhuhrEqamaWait by viewModel.dhuhrEqamaWait.collectAsState()
    val asrEqamaWait by viewModel.asrEqamaWait.collectAsState()
    val maghribEqamaWait by viewModel.maghribEqamaWait.collectAsState()
    val ishaEqamaWait by viewModel.ishaEqamaWait.collectAsState()

    // Collect dynamic prayer offsets from ViewModel
    val fajrOffset by viewModel.fajrOffset.collectAsState()
    val dhuhrOffset by viewModel.dhuhrOffset.collectAsState()
    val asrOffset by viewModel.asrOffset.collectAsState()
    val maghribOffset by viewModel.maghribOffset.collectAsState()
    val ishaOffset by viewModel.ishaOffset.collectAsState()
    val clockOffsetMinutes by viewModel.clockOffsetMinutes.collectAsState()

    var selectedPrayerToAdjust by remember { mutableStateOf<String?>(null) }
    var showClockAdjustmentDialog by remember { mutableStateOf(false) }

    // Calculating Eqama times (based on photo or preset math)
    val fajrEqama = addMinutes(times.fajr, fajrEqamaWait)
    val shuruqEqama = "09:20"
    val zuhrEqama = addMinutes(times.dhuhr, dhuhrEqamaWait)
    val asrEqama = addMinutes(times.asr, asrEqamaWait)
    val maghribEqama = addMinutes(times.maghrib, maghribEqamaWait)
    val ishaEqama = addMinutes(times.isha, ishaEqamaWait)

    // Outer wood and gold arched background resembling mosque clock frame
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF8B4513)) // Wood background base
            .drawBehind {
                // Drawing Islamic dome lines / outer ornamental frame on the canvas
                val w = size.width
                val h = size.height

                // Dome curve drawing
                val archPath = androidx.compose.ui.graphics.Path().apply {
                    moveTo(0f, h)
                    lineTo(0f, h * 0.15f)
                    cubicTo(w * 0.2f, h * 0.05f, w * 0.8f, h * 0.05f, w, h * 0.15f)
                    lineTo(w, h)
                    close()
                }

                // Draw arch inner backdrop
                drawPath(
                    path = archPath,
                    color = Color(0xFFFAF6EE) // Elegant cream background inside arch
                )

                // Gold ornate double border along the arch path
                drawPath(
                    path = archPath,
                    color = Color(0xFFFFCC00), // Gold metallic accent
                    style = Stroke(width = 10f)
                )

                drawPath(
                    path = archPath,
                    color = Color(0xFF4E270C), // Dark wood accent shadow
                    style = Stroke(width = 4f)
                )
            }
            .padding(top = 40.dp, start = 16.dp, end = 16.dp, bottom = 16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            // Upper Decorative Arch Accent Header
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.85f)
                    .height(48.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color(0xFF0F5A44))
                    .border(2.dp, Color(0xFFFFCC00), RoundedCornerShape(24.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                    color = Color(0xFFFFCC00),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Serif
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // MAIN TIME ROW (AM/PM Dots + Large Red LED Clock Display)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                // AM/PM indicators column
                Column(
                    horizontalAlignment = Alignment.End,
                    modifier = Modifier.padding(end = 12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "AM",
                            color = Color.Black,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .size(14.dp)
                                .clip(CircleShape)
                                .background(if (!isPm) Color.Red else Color(0xFF400000))
                                .border(1.dp, Color.Black, CircleShape)
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "PM",
                            color = Color.Black,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Box(
                            modifier = Modifier
                                .size(14.dp)
                                .clip(CircleShape)
                                .background(if (isPm) Color.Red else Color(0xFF400000))
                                .border(1.dp, Color.Black, CircleShape)
                        )
                    }
                }

                // LED Time display block (Black box with Red Monospace numbers)
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .background(Color.Black, RoundedCornerShape(8.dp))
                            .border(3.dp, Color(0xFF7F5F3F), RoundedCornerShape(8.dp))
                            .clickable { showClockAdjustmentDialog = true }
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                text = timeString,
                                color = Color.Red,
                                fontSize = 48.sp,
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 2.sp,
                                modifier = Modifier.testTag("led_current_time")
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = secString,
                                color = Color.Red,
                                fontSize = 24.sp,
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(bottom = 6.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = if (appLang == "am") "ሰዓቱን ለማስተካከል ይንኩ" else "Tap time to calibrate",
                        fontSize = 10.sp,
                        color = Color.Black.copy(alpha = 0.7f),
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onNavigateToSettings() }
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    horizontalAlignment = Alignment.End,
                    modifier = Modifier.padding(end = 12.dp)
                ) {
                    Text(
                        text = if (appLang == "am") "እስከ አዛን" else "TIME TO",
                        color = Color.Black,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "AL ${nextPrayerName.uppercase()}",
                        color = Color(0xFF0F5A44),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Digital Countdown LED Box
                Box(
                    modifier = Modifier
                        .background(Color.Black, RoundedCornerShape(6.dp))
                        .border(2.dp, Color(0xFF7F5F3F), RoundedCornerShape(6.dp))
                        .padding(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = nextPrayerCountdown.substring(0, 5), // Show HH:MM matching screen
                        color = Color.Red,
                        fontSize = 28.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp,
                        modifier = Modifier.testTag("led_countdown")
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // WEEKDAY INDICATORS PANEL
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                days.forEachIndexed { index, day ->
                    val isCurrentDay = (dayOfWeek == Calendar.SUNDAY && index == 0) ||
                            (dayOfWeek == Calendar.MONDAY && index == 1) ||
                            (dayOfWeek == Calendar.TUESDAY && index == 2) ||
                            (dayOfWeek == Calendar.WEDNESDAY && index == 3) ||
                            (dayOfWeek == Calendar.THURSDAY && index == 4) ||
                            (dayOfWeek == Calendar.FRIDAY && index == 5) ||
                            (dayOfWeek == Calendar.SATURDAY && index == 6)

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(if (isCurrentDay) Color.Red else Color.Black)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = day,
                            color = if (isCurrentDay) Color.Red else Color.Black,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // DATES BAR (GREGORIAN <-> HIJRI AUTO-CYCLING COMPACT RED DIGITAL BOX)
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.58f) // Narrower and smaller to save space (botawn tebeb adregew)
                    .background(Color.Black, RoundedCornerShape(8.dp))
                    .border(2.dp, Color(0xFF7F5F3F), RoundedCornerShape(8.dp))
                    .padding(vertical = 4.dp, horizontal = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Crossfade(
                    targetState = showHijri,
                    label = "date_switcher"
                ) { isHijri ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        if (!isHijri) {
                            // Gregorian date style
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(text = "ميلادي", color = Color.Red, fontSize = 8.sp)
                                Text(text = "GREG", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .size(4.dp)
                                    .clip(CircleShape)
                                    .background(Color.Red)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = gregDateString,
                                color = Color.Red,
                                fontSize = 12.sp,
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.5.sp
                            )
                        } else {
                            // Hijri date style
                            Text(
                                text = hijriDateString,
                                color = Color.Red,
                                fontSize = 12.sp,
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 0.5.sp
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .size(4.dp)
                                    .clip(CircleShape)
                                    .background(Color.Red)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(text = "هجري", color = Color.Red, fontSize = 8.sp)
                                Text(text = "HIJRI", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // AZAN & EQAMA LABELS HEADER (Aligned properly with Left = AZAN and Right = EQAMA)
            Row(
                modifier = Modifier.fillMaxWidth(0.95f),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "AZAN الأذان",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.width(100.dp)) // space for middle name column
                Text(
                    text = "EQAMA الإقامة",
                    color = Color.Black,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = if (appLang == "am") "ለመቀየር ረድፉን ይንኩ / Tap row to adjust" else "Tap row to adjust",
                color = Color.Black.copy(alpha = 0.7f),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            // PRAYERS TABLE SECTION
            val prayerRows = listOf(
                PrayerRowData("الفجر", "AL FAJR", times.fajr, fajrEqama, Color.Red, Color(0xFF00FF00), "Fajr"),
                PrayerRowData("الشروቅ", "SHURUQ", times.sunrise, shuruqEqama, Color.Red, Color(0xFF00FF00), null),
                PrayerRowData("الظهر", "AL ZUHR", times.dhuhr, zuhrEqama, Color.Red, Color(0xFF00FF00), "Dhuhr"),
                PrayerRowData("العصر", "AL ASR", times.asr, asrEqama, Color.Red, Color(0xFF00FF00), "Asr"),
                PrayerRowData("المغرب", "MAGRIB", times.maghrib, maghribEqama, Color.Red, Color(0xFF00FF00), "Maghrib"),
                PrayerRowData("العشاء", "AL ISHA", times.isha, ishaEqama, Color.Red, Color(0xFF00FF00), "Isha")
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                // Background Center Pillar for Arabic and phonetic labels
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .width(130.dp)
                            .background(Color(0xFFCD853F), RoundedCornerShape(4.dp)) // Bronze/Brown pillar
                            .border(1.dp, Color(0xFF8B4513), RoundedCornerShape(4.dp))
                    )
                }

                // Foreground prayer time rows
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceEvenly
                ) {
                    prayerRows.forEach { r ->
                        val clickableModifier = if (r.key != null) {
                            Modifier.clickable {
                                selectedPrayerToAdjust = r.key
                            }
                        } else {
                            Modifier
                        }
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .then(clickableModifier)
                                .padding(horizontal = 4.dp, vertical = 2.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            // Left Side (AZAN) -> Red LED Box
                            Box(
                                modifier = Modifier
                                    .width(100.dp)
                                    .background(Color.Black, RoundedCornerShape(4.dp))
                                    .border(1.5.dp, Color(0xFF5F5F5F), RoundedCornerShape(4.dp))
                                    .padding(vertical = 6.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = formatTo12Hour(r.azan),
                                    color = Color.Red, // Vibrant Red LED
                                    fontSize = 20.sp,
                                    fontFamily = FontFamily.Monospace,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            // Middle Column (Prayer label with Arabic & English phonetic transcription)
                            Column(
                                modifier = Modifier.width(120.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = r.arabicName,
                                    color = Color.Black,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    fontFamily = FontFamily.Serif
                                )
                                Text(
                                    text = r.englishName,
                                    color = Color.Black,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 11.sp
                                )
                            }

                            // Right Side (EQAMA) -> Green LED Box
                            Box(
                                modifier = Modifier
                                    .width(100.dp)
                                    .background(Color.Black, RoundedCornerShape(4.dp))
                                    .border(1.5.dp, Color(0xFF5F5F5F), RoundedCornerShape(4.dp))
                                    .padding(vertical = 6.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = formatTo12Hour(r.eqama),
                                    color = Color(0xFF00FF00), // Vibrant Green LED
                                    fontSize = 20.sp,
                                    fontFamily = FontFamily.Monospace,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // BOTTOM BAR: [Menu Button] [Current Location Text] [Temperature Display Box]
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp, start = 8.dp, end = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Menu Button (Styled exactly like the physical digital button in image)
                Box(
                    modifier = Modifier
                        .background(Color.Black, RoundedCornerShape(4.dp))
                        .border(2.dp, Color(0xFFFFCC00), RoundedCornerShape(4.dp))
                        .clickable { onMenuClick() }
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Menu",
                        color = Color(0xFFFFCC00),
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        fontFamily = FontFamily.Monospace
                    )
                }

                // Dynamic Location Name Label
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(
                        text = locationName,
                        color = Color.Black,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = if (appLang == "am") "ኢትዮጵያ" else "Ethiopia",
                        color = Color(0xFF0F5A44),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 11.sp
                    )
                }

                // Temp display box matching the image "الحرارة TEMP"
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .background(Color.Black, RoundedCornerShape(4.dp))
                        .border(1.5.dp, Color(0xFF5F5F5F), RoundedCornerShape(4.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Column(
                        horizontalAlignment = Alignment.End,
                        modifier = Modifier.padding(end = 6.dp)
                    ) {
                        Text(text = "الحرارة", color = Color(0xFFFFCC00), fontSize = 8.sp)
                        Text(text = "TEMP", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
                    }
                    Text(
                        text = "${tempVal}°C",
                        color = Color(0xFFFFCC00), // Yellow/Orange LED temperature display
                        fontSize = 20.sp,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }

    // Dialog for manual clock adjustment/calibration
    if (selectedPrayerToAdjust != null) {
        val prayerKey = selectedPrayerToAdjust!!
        val (pNameAm, pNameEn) = when (prayerKey) {
            "Fajr" -> "ሱብሂ (ፈጅር)" to "Fajr"
            "Dhuhr" -> "ዙህር" to "Dhuhr"
            "Asr" -> "ዐስር" to "Asr"
            "Maghrib" -> "መግሪብ" to "Maghrib"
            "Isha" -> "ዒሻእ" to "Isha"
            else -> "" to ""
        }

        val currentOffset = when (prayerKey) {
            "Fajr" -> fajrOffset
            "Dhuhr" -> dhuhrOffset
            "Asr" -> asrOffset
            "Maghrib" -> maghribOffset
            "Isha" -> ishaOffset
            else -> 0
        }

        val currentEqamaWait = when (prayerKey) {
            "Fajr" -> fajrEqamaWait
            "Dhuhr" -> dhuhrEqamaWait
            "Asr" -> asrEqamaWait
            "Maghrib" -> maghribEqamaWait
            "Isha" -> ishaEqamaWait
            else -> 0
        }

        AlertDialog(
            onDismissRequest = { selectedPrayerToAdjust = null },
            title = {
                Text(
                    text = "$pNameAm / $pNameEn " + (if (appLang == "am") "የሰዓት ማስተካከያ" else "Time Settings"),
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F5A44),
                    fontSize = 18.sp
                )
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // 1. Azan Offset Adjustment
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.LightGray.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                            .padding(12.dp)
                    ) {
                        Text(
                            text = if (appLang == "am") "የአዛን ሰዓት ማስተካከያ (ደቂቃ)" else "Adjust Adhan Time (Minutes)",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = Color(0xFF0F5A44)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Button(
                                onClick = { viewModel.setPrayerOffset(prayerKey, currentOffset - 1) },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F5A44)),
                                modifier = Modifier.size(44.dp),
                                contentPadding = PaddingValues(0.dp)
                            ) {
                                Text("-", fontSize = 22.sp, color = Color.White, fontWeight = FontWeight.Bold)
                            }
                            
                            Text(
                                text = if (currentOffset >= 0) "+$currentOffset min" else "$currentOffset min",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = Color.Black
                            )
                            
                            Button(
                                onClick = { viewModel.setPrayerOffset(prayerKey, currentOffset + 1) },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F5A44)),
                                modifier = Modifier.size(44.dp),
                                contentPadding = PaddingValues(0.dp)
                            ) {
                                Text("+", fontSize = 22.sp, color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }

                    // 2. Eqama Waiting Time Adjustment
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color.LightGray.copy(alpha = 0.2f), RoundedCornerShape(8.dp))
                            .padding(12.dp)
                    ) {
                        Text(
                            text = if (appLang == "am") "የኢቃማህ መጠባበቂያ ጊዜ (ደቂቃ)" else "Adjust Iqamah Wait (Minutes)",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = Color(0xFF0F5A44)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Button(
                                onClick = { viewModel.setEqamaWait(prayerKey, (currentEqamaWait - 1).coerceAtLeast(0)) },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F5A44)),
                                modifier = Modifier.size(44.dp),
                                contentPadding = PaddingValues(0.dp)
                            ) {
                                Text("-", fontSize = 22.sp, color = Color.White, fontWeight = FontWeight.Bold)
                            }
                            
                            Text(
                                text = "$currentEqamaWait min",
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp,
                                color = Color.Black
                            )
                            
                            Button(
                                onClick = { viewModel.setEqamaWait(prayerKey, (currentEqamaWait + 1).coerceAtMost(60)) },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F5A44)),
                                modifier = Modifier.size(44.dp),
                                contentPadding = PaddingValues(0.dp)
                            ) {
                                Text("+", fontSize = 22.sp, color = Color.White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { selectedPrayerToAdjust = null },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F5A44))
                ) {
                    Text(if (appLang == "am") "ዝጋ" else "Close", color = Color.White)
                }
            }
        )
    }

    if (showClockAdjustmentDialog) {
        AlertDialog(
            onDismissRequest = { showClockAdjustmentDialog = false },
            title = {
                Text(
                    text = if (appLang == "am") "የዋናው ሰዓት ማስተካከያ / Clock Adjustment" else "Clock Calibration",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F5A44),
                    fontSize = 18.sp
                )
            },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (appLang == "am") "በስልኩ ትክክለኛ ሰዓት እና በቦርዱ ሰዓት መካከል ልዩነት ካለ እዚህ ያስተካክሉ።" else "If there is a difference between the system time and the board clock, adjust it here.",
                        fontSize = 13.sp,
                        color = Color.DarkGray,
                        textAlign = TextAlign.Center
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Button(
                            onClick = { viewModel.setClockOffsetMinutes(clockOffsetMinutes - 1) },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F5A44)),
                            modifier = Modifier.size(44.dp),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text("-", fontSize = 22.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = if (clockOffsetMinutes >= 0) "+$clockOffsetMinutes min" else "$clockOffsetMinutes min",
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                color = Color.Black
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = if (clockOffsetMinutes == 0) (if (appLang == "am") "ከስልኩ ጋር አንድ አይነት ነው" else "Synced with Phone") else (if (appLang == "am") "የተስተካከለ ሰዓት" else "Calibrated Offset"),
                                fontSize = 11.sp,
                                color = if (clockOffsetMinutes == 0) Color(0xFF0F5A44) else Color.Red,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        Button(
                            onClick = { viewModel.setClockOffsetMinutes(clockOffsetMinutes + 1) },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F5A44)),
                            modifier = Modifier.size(44.dp),
                            contentPadding = PaddingValues(0.dp)
                        ) {
                            Text("+", fontSize = 22.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }

                    if (clockOffsetMinutes != 0) {
                        Button(
                            onClick = { viewModel.setClockOffsetMinutes(0) },
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Gray),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(if (appLang == "am") "ከስልኩ ጋር በራስ-ሰር አገናኝ" else "Sync with Phone Automatically", color = Color.White)
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { showClockAdjustmentDialog = false },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F5A44))
                ) {
                    Text(if (appLang == "am") "ዝጋ" else "Close", color = Color.White)
                }
            }
        )
    }


}

// Helper structure for rendering the rows
data class PrayerRowData(
    val arabicName: String,
    val englishName: String,
    val azan: String,
    val eqama: String,
    val azanColor: Color,
    val eqamaColor: Color,
    val key: String? = null
)

// Helper function to add minutes to HH:mm string
fun addMinutes(timeStr: String, minutesToAdd: Int): String {
    return try {
        val parts = timeStr.split(":")
        val h = parts[0].toInt()
        val m = parts[1].toInt()
        val totalMin = (h * 60 + m + minutesToAdd) % 1440
        val finalH = totalMin / 60
        val finalM = totalMin % 60
        String.format("%02d:%02d", finalH, finalM)
    } catch (e: Exception) {
        timeStr
    }
}
