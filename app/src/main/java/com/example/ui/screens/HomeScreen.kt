package com.example.ui.screens

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.PrayerTimesCalculator
import com.example.ui.IslamicViewModel
import com.example.ui.components.SevenSegmentDisplay
import com.example.ui.theme.AppSansFontFamily
import com.example.ui.theme.ClockMonoFontFamily
import com.example.ui.theme.QuranArabicFontFamily
import java.time.chrono.HijrahDate
import java.time.temporal.ChronoField
import java.util.*

// Traditional Mosque LED Wall Clock Palette (matching user's reference photo)
private object MosqueClockColors {
    val CreamPanel = Color(0xFFF3E7C9)
    val MahoganyDark = Color(0xFF3E1C0C)
    val MahoganyMid = Color(0xFF6B3418)
    val MahoganyTrim = Color(0xFF8C4924)
    val GoldTrim = Color(0xFFD5A94E)
    val TanPillar = Color(0xFFC68A47)
    val TanPillarBorder = Color(0xFF9E682B)
    val LedBlack = Color(0xFF060606)
    val LedBorder = Color(0xFF2B2219)
    val RedOn = Color(0xFFFF1B1B)
    val RedOff = Color(0xFF260505)
    val GreenOn = Color(0xFF00E65A)
    val GreenOff = Color(0xFF042611)
    val YellowOn = Color(0xFFFFD426)
    val YellowOff = Color(0xFF292205)
    val InkBlack = Color(0xFF14100C)
}

@Composable
fun HomeScreen(
    viewModel: IslamicViewModel,
    onMenuClick: () -> Unit,
    onAzkarClick: () -> Unit = {},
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
    val timezoneOffset by viewModel.timezoneOffset.collectAsState()

    val fajrEqamaWait by viewModel.fajrEqamaWait.collectAsState()
    val dhuhrEqamaWait by viewModel.dhuhrEqamaWait.collectAsState()
    val jumuahEqamaWait by viewModel.jumuahEqamaWait.collectAsState()
    val asrEqamaWait by viewModel.asrEqamaWait.collectAsState()
    val maghribEqamaWait by viewModel.maghribEqamaWait.collectAsState()
    val ishaEqamaWait by viewModel.ishaEqamaWait.collectAsState()

    val fajrOffset by viewModel.fajrOffset.collectAsState()
    val dhuhrOffset by viewModel.dhuhrOffset.collectAsState()
    val jumuahOffset by viewModel.jumuahOffset.collectAsState()
    val asrOffset by viewModel.asrOffset.collectAsState()
    val maghribOffset by viewModel.maghribOffset.collectAsState()
    val ishaOffset by viewModel.ishaOffset.collectAsState()
    val clockOffsetMinutes by viewModel.clockOffsetMinutes.collectAsState()

    val jumuahTime by viewModel.jumuahTime.collectAsState()
    val adhanEnabledMap by viewModel.adhanEnabledMap.collectAsState()
    val customPrayerTimes by viewModel.customPrayerTimes.collectAsState()
    val autoAdhanEnabled by viewModel.autoAdhanEnabled.collectAsState()
    val dhikrReminderEnabled by viewModel.dhikrReminderEnabled.collectAsState()
    val context = LocalContext.current

    var selectedPrayerToAdjust by remember { mutableStateOf<String?>(null) }
    var showClockAdjustmentDialog by remember { mutableStateOf(false) }

    // Time fields
    val hour24 = currentDateTime.get(Calendar.HOUR_OF_DAY)
    val isPm = hour24 >= 12
    val hour12 = currentDateTime.get(Calendar.HOUR)
    val displayHour = if (hour12 == 0) 12 else hour12
    val minute = currentDateTime.get(Calendar.MINUTE)
    val second = currentDateTime.get(Calendar.SECOND)
    val timeString = String.format(Locale.US, "%02d:%02d", displayHour, minute)
    val secString = String.format(Locale.US, "%02d", second)

    // Dates in numeric LED format matching reference clock: "DD  MM  YYYY"
    val gregDay = currentDateTime.get(Calendar.DAY_OF_MONTH)
    val gregMonth = currentDateTime.get(Calendar.MONTH) + 1
    val gregYear = currentDateTime.get(Calendar.YEAR)
    val gregLedDate = String.format(Locale.US, "%02d %02d %04d", gregDay, gregMonth, gregYear)

    val hijriLedDate = remember(gregDay, gregMonth, gregYear) {
        try {
            val h = HijrahDate.now()
            String.format(
                Locale.US,
                "%02d %02d %04d",
                h.get(ChronoField.DAY_OF_MONTH),
                h.get(ChronoField.MONTH_OF_YEAR),
                h.get(ChronoField.YEAR)
            )
        } catch (_: Throwable) {
            "29 01 1448"
        }
    }

    var showHijriDate by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        while (true) {
            kotlinx.coroutines.delay(4500)
            showHijriDate = !showHijriDate
        }
    }

    val dayOfWeek = currentDateTime.get(Calendar.DAY_OF_WEEK) // SUN=1..SAT=7
    val days = listOf("SUN", "MON", "TUES", "WED", "THURS", "FRI", "SAT")

    val times = prayerTimes ?: PrayerTimesCalculator.PrayerTimes(
        fajr = "05:21",
        sunrise = "06:36",
        dhuhr = "12:24",
        asr = "15:43",
        maghrib = "18:12",
        isha = "19:23"
    )

    fun formatTo12Hour(time24: String): String {
        if (time24 == "--:--") return "--:--"
        return try {
            val parts = time24.split(":")
            val h = parts[0].toInt()
            val m = parts[1].toInt()
            val h12 = if (h % 12 == 0) 12 else h % 12
            String.format(Locale.US, "%02d:%02d", h12, m)
        } catch (_: Exception) {
            time24
        }
    }

    val fajrEqama = addMinutes(times.fajr, fajrEqamaWait)
    val zuhrEqama = addMinutes(times.dhuhr, dhuhrEqamaWait)
    val jumuahEqama = addMinutes(jumuahTime, jumuahEqamaWait)
    val asrEqama = addMinutes(times.asr, asrEqamaWait)
    val maghribEqama = addMinutes(times.maghrib, maghribEqamaWait)
    val ishaEqama = addMinutes(times.isha, ishaEqamaWait)
    val isFriday = dayOfWeek == Calendar.FRIDAY

    val countdownShort = if (nextPrayerCountdown.length >= 5) nextPrayerCountdown.take(5) else "00:00"
    val nextLabel = when (nextPrayerName.lowercase(Locale.US)) {
        "fajr" -> "AL FAJR"
        "dhuhr", "zuhr" -> "AL ZUHR"
        "jumuah", "juma" -> "JUMU'AH"
        "asr" -> "AL ASR"
        "maghrib", "magrib" -> "MAGRIB"
        "isha" -> "AL ISHA"
        else -> "AL ${nextPrayerName.uppercase(Locale.US)}"
    }

    val prayerRows = listOf(
        LedPrayerRow("Fajr", "الفجر", "AL FAJR", times.fajr, fajrEqama, false),
        LedPrayerRow(null, "الشروق / الضحى", "AL DHUHA/SHURQ", times.sunrise, "--:--", true),
        LedPrayerRow("Dhuhr", "الظهر", "AL ZUHR", times.dhuhr, zuhrEqama, false),
        LedPrayerRow("Jumuah", "الجمعة", if (isFriday) "JUMU'AH • TODAY" else "JUMU'AH • FRI", jumuahTime, jumuahEqama, false, isJumuah = true),
        LedPrayerRow("Asr", "العصر", "AL ASR", times.asr, asrEqama, false),
        LedPrayerRow("Maghrib", "المغرب", "MAGRIB", times.maghrib, maghribEqama, false),
        LedPrayerRow("Isha", "العشاء", "AL ISHA", times.isha, ishaEqama, false)
    )

    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_mosque_arch_frame_1798100913972)
    } else null

    // Outer Carved Wooden Mosque Wall Clock Frame
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MosqueClockColors.MahoganyDark,
                        MosqueClockColors.MahoganyMid,
                        MosqueClockColors.MahoganyDark
                    )
                )
            )
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 8.dp, vertical = 6.dp)
    ) {
        // Ornate carved frame border with inner cream arch canvas
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(16.dp))
                .border(3.dp, MosqueClockColors.GoldTrim, RoundedCornerShape(16.dp))
                .background(MosqueClockColors.CreamPanel)
        ) {
            val availH = maxHeight
            val isCompact = availH < 730.dp
            val isVeryCompact = availH < 640.dp

            val archHeight = when {
                isVeryCompact -> 96.dp
                isCompact -> 118.dp
                else -> 136.dp
            }
            val interiorTopPad = when {
                isVeryCompact -> 38.dp
                isCompact -> 52.dp
                else -> 64.dp
            }
            val mainClockDigitH = when {
                isVeryCompact -> 34.dp
                isCompact -> 40.dp
                else -> 46.dp
            }
            val secDigitH = when {
                isVeryCompact -> 15.dp
                isCompact -> 17.dp
                else -> 20.dp
            }
            val countdownDigitH = when {
                isVeryCompact -> 21.dp
                isCompact -> 24.dp
                else -> 27.dp
            }
            val dateDigitH = when {
                isVeryCompact -> 19.dp
                isCompact -> 21.dp
                else -> 24.dp
            }
            val rowDigitH = when {
                isVeryCompact -> 17.dp
                isCompact -> 19.dp
                else -> 22.dp
            }
            val rowSpacing = when {
                isVeryCompact -> 3.dp
                isCompact -> 4.dp
                else -> 6.dp
            }
            val rowVerticalPad = when {
                isVeryCompact -> 3.dp
                isCompact -> 4.dp
                else -> 6.dp
            }
            val rowMinH = when {
                isVeryCompact -> 34.dp
                isCompact -> 38.dp
                else -> 44.dp
            }
            val sectionGap = when {
                isVeryCompact -> 5.dp
                isCompact -> 8.dp
                else -> 12.dp
            }

            // Top carved mahogany & golden floral arabesque arch crown artwork
            AsyncImage(
                model = R.drawable.img_mosque_arch_frame_1798100913972,
                contentDescription = null,
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.FillWidth,
                alignment = Alignment.TopCenter,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(archHeight)
                    .align(Alignment.TopCenter)
            )

            // Side carved wooden fluted rails (slim so LED boxes stay wide and bold!)
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(8.dp)
                    .align(Alignment.CenterStart)
                    .background(
                        Brush.horizontalGradient(
                            listOf(MosqueClockColors.MahoganyDark, MosqueClockColors.MahoganyTrim, MosqueClockColors.MahoganyDark)
                        )
                    )
                    .drawBehind {
                        drawLine(
                            MosqueClockColors.GoldTrim,
                            Offset(size.width, 0f),
                            Offset(size.width, size.height),
                            strokeWidth = 2.dp.toPx()
                        )
                    }
            )
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(8.dp)
                    .align(Alignment.CenterEnd)
                    .background(
                        Brush.horizontalGradient(
                            listOf(MosqueClockColors.MahoganyDark, MosqueClockColors.MahoganyTrim, MosqueClockColors.MahoganyDark)
                        )
                    )
                    .drawBehind {
                        drawLine(
                            MosqueClockColors.GoldTrim,
                            Offset(0f, 0f),
                            Offset(0f, size.height),
                            strokeWidth = 2.dp.toPx()
                        )
                    }
            )

            // Bottom mahogany sill
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .align(Alignment.BottomCenter)
                    .background(MosqueClockColors.MahoganyDark)
                    .drawBehind {
                        drawLine(
                            MosqueClockColors.GoldTrim,
                            Offset(0f, 0f),
                            Offset(size.width, 0f),
                            strokeWidth = 2.dp.toPx()
                        )
                    }
            )

            // MAIN INTERIOR CLOCK CONTENT: scrollable upper body + ALWAYS-PINNED bottom bar
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 16.dp, end = 16.dp, top = interiorTopPad, bottom = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState()),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(sectionGap)
                ) {
                // 1. AM/PM Dots + MAIN RED 7-SEGMENT LED CLOCK
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // High-contrast AM / PM LED Badge (always readable over carved arch wood)
                        Column(
                            horizontalAlignment = Alignment.End,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier
                                .padding(end = 8.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(MosqueClockColors.LedBlack.copy(alpha = 0.88f))
                                .border(1.dp, MosqueClockColors.GoldTrim.copy(alpha = 0.7f), RoundedCornerShape(8.dp))
                                .padding(horizontal = 7.dp, vertical = 6.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "AM",
                                    fontFamily = AppSansFontFamily,
                                    color = if (!isPm) MosqueClockColors.RedOn else Color(0xFF7A7267),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    maxLines = 1
                                )
                                Spacer(modifier = Modifier.width(5.dp))
                                Box(
                                    modifier = Modifier
                                        .size(9.dp)
                                        .clip(CircleShape)
                                        .background(if (!isPm) MosqueClockColors.RedOn else Color(0xFF332D26))
                                )
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "PM",
                                    fontFamily = AppSansFontFamily,
                                    color = if (isPm) MosqueClockColors.RedOn else Color(0xFF7A7267),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    maxLines = 1
                                )
                                Spacer(modifier = Modifier.width(5.dp))
                                Box(
                                    modifier = Modifier
                                        .size(9.dp)
                                        .clip(CircleShape)
                                        .background(if (isPm) MosqueClockColors.RedOn else Color(0xFF332D26))
                                )
                            }
                        }

                        // Pure Black 7-Segment LED Clock Box (tappable to calibrate)
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(MosqueClockColors.LedBlack)
                                .border(2.dp, MosqueClockColors.LedBorder, RoundedCornerShape(8.dp))
                                .clickable { showClockAdjustmentDialog = true }
                                .padding(horizontal = 10.dp, vertical = if (isCompact) 7.dp else 10.dp)
                                .testTag("led_current_time")
                        ) {
                            Row(verticalAlignment = Alignment.Bottom) {
                                SevenSegmentDisplay(
                                    text = timeString,
                                    activeColor = MosqueClockColors.RedOn,
                                    dimColor = MosqueClockColors.RedOff,
                                    digitHeight = mainClockDigitH,
                                    digitSpacing = 3.dp
                                )
                                Spacer(modifier = Modifier.width(5.dp))
                                SevenSegmentDisplay(
                                    text = secString,
                                    activeColor = MosqueClockColors.RedOn,
                                    dimColor = MosqueClockColors.RedOff,
                                    digitHeight = secDigitH,
                                    digitSpacing = 2.dp,
                                    modifier = Modifier.padding(bottom = 2.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(if (isCompact) 6.dp else 10.dp))

                    // 2. TIME TO [PRAYER] + RED 7-SEGMENT COUNTDOWN
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable { onNavigateToSettings() }
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(end = 12.dp)
                        ) {
                            Text(
                                text = "TIME TO",
                                fontFamily = AppSansFontFamily,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = MosqueClockColors.InkBlack
                            )
                            Text(
                                text = nextLabel,
                                fontFamily = AppSansFontFamily,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = MosqueClockColors.InkBlack
                            )
                        }
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(MosqueClockColors.LedBlack)
                                .border(1.5.dp, MosqueClockColors.LedBorder, RoundedCornerShape(6.dp))
                                .padding(horizontal = 12.dp, vertical = 7.dp)
                                .testTag("led_countdown")
                        ) {
                            SevenSegmentDisplay(
                                text = countdownShort,
                                activeColor = MosqueClockColors.RedOn,
                                dimColor = MosqueClockColors.RedOff,
                                digitHeight = countdownDigitH,
                                digitSpacing = 3.dp
                            )
                        }
                    }
                }

                // 3. WEEKDAY INDICATORS (dot above day; today highlighted in bright RED)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    days.forEachIndexed { index, day ->
                        val isToday = dayOfWeek == index + 1
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Box(
                                modifier = Modifier
                                    .size(7.dp)
                                    .clip(CircleShape)
                                    .background(if (isToday) MosqueClockColors.RedOn else MosqueClockColors.InkBlack)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = day,
                                fontFamily = AppSansFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = if (isCompact) 10.5.sp else 12.sp,
                                maxLines = 1,
                                color = if (isToday) MosqueClockColors.RedOn else MosqueClockColors.InkBlack
                            )
                        }
                    }
                }

                // 4. DATE LED BOX: [ميلادي / GREG •] [ 24 12 2026 ] [• هجري / HIJRI]
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "ميلادي",
                            fontFamily = QuranArabicFontFamily,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (!showHijriDate) MosqueClockColors.RedOn else MosqueClockColors.InkBlack
                        )
                        Text(
                            text = "GREG",
                            fontFamily = AppSansFontFamily,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (!showHijriDate) MosqueClockColors.RedOn else MosqueClockColors.InkBlack
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .clip(CircleShape)
                            .background(if (!showHijriDate) MosqueClockColors.RedOn else MosqueClockColors.InkBlack)
                    )
                    Spacer(modifier = Modifier.width(6.dp))

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(6.dp))
                            .background(MosqueClockColors.LedBlack)
                            .border(1.5.dp, MosqueClockColors.LedBorder, RoundedCornerShape(6.dp))
                            .padding(horizontal = 8.dp, vertical = 9.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Crossfade(targetState = showHijriDate, label = "led_date_fade") { isHijri ->
                            SevenSegmentDisplay(
                                text = if (isHijri) hijriLedDate else gregLedDate,
                                activeColor = MosqueClockColors.RedOn,
                                dimColor = MosqueClockColors.RedOff,
                                digitHeight = dateDigitH,
                                digitSpacing = 3.dp
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(6.dp))
                    Box(
                        modifier = Modifier
                            .size(7.dp)
                            .clip(CircleShape)
                            .background(if (showHijriDate) MosqueClockColors.RedOn else MosqueClockColors.InkBlack)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "هجري",
                            fontFamily = QuranArabicFontFamily,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (showHijriDate) MosqueClockColors.RedOn else MosqueClockColors.InkBlack
                        )
                        Text(
                            text = "HIJRI",
                            fontFamily = AppSansFontFamily,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (showHijriDate) MosqueClockColors.RedOn else MosqueClockColors.InkBlack
                        )
                    }
                }

                // 5. EQAMA (LEFT - GREEN) | TAN PRAYER NAMES PILLAR | AZAN (RIGHT - RED)
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "EQAMA الإقامة",
                            fontFamily = AppSansFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = MosqueClockColors.InkBlack,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.weight(1f)
                        )
                        Spacer(modifier = Modifier.width(114.dp))
                        Text(
                            text = "AZAN الأذان",
                            fontFamily = AppSansFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = MosqueClockColors.InkBlack,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Box(modifier = Modifier.fillMaxWidth()) {
                        // Caramel-tan center column behind prayer names
                        Box(
                            modifier = Modifier
                                .matchParentSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .width(116.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(MosqueClockColors.TanPillar)
                                    .border(1.dp, MosqueClockColors.TanPillarBorder, RoundedCornerShape(8.dp))
                            )
                        }

                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(rowSpacing)
                        ) {
                            prayerRows.forEach { row ->
                                val isPrayerAdhanOn = row.key == null || (autoAdhanEnabled && adhanEnabledMap[row.key] != false)
                                val isCustomTime = row.key != null && !customPrayerTimes[row.key].isNullOrBlank()
                                val azanLedColor = when {
                                    row.isSunrise -> MosqueClockColors.RedOn
                                    !isPrayerAdhanOn -> MosqueClockColors.RedOn.copy(alpha = 0.35f)
                                    else -> MosqueClockColors.RedOn
                                }
                                val isHighlightedJumuah = row.isJumuah && isFriday
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .heightIn(min = rowMinH)
                                        .clickable(enabled = row.key != null) {
                                            if (row.key != null) selectedPrayerToAdjust = row.key
                                        },
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    // LEFT: EQAMA (GREEN 7-SEGMENT LED)
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(MosqueClockColors.LedBlack)
                                            .border(
                                                if (isHighlightedJumuah) 1.5.dp else 1.2.dp,
                                                if (isHighlightedJumuah) MosqueClockColors.GoldTrim else MosqueClockColors.LedBorder,
                                                RoundedCornerShape(6.dp)
                                            )
                                            .padding(vertical = rowVerticalPad, horizontal = 4.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        SevenSegmentDisplay(
                                            text = formatTo12Hour(row.eqama),
                                            activeColor = if (isPrayerAdhanOn || row.isSunrise) MosqueClockColors.GreenOn else MosqueClockColors.GreenOn.copy(alpha = 0.45f),
                                            dimColor = MosqueClockColors.GreenOff,
                                            digitHeight = rowDigitH,
                                            digitSpacing = 2.dp
                                        )
                                    }

                                    // CENTER: Caramel-Tan Arabic & English Prayer Name
                                    Column(
                                        modifier = Modifier
                                            .width(116.dp)
                                            .padding(horizontal = 4.dp, vertical = 1.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                            Text(
                                                text = row.arabicName,
                                                fontFamily = QuranArabicFontFamily,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = if (row.isSunrise) 12.5.sp else if (isCompact) 15.sp else 17.sp,
                                                color = if (isHighlightedJumuah) MosqueClockColors.MahoganyDark else MosqueClockColors.InkBlack,
                                                maxLines = 1,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.Center
                                        ) {
                                            if (row.key != null && !isPrayerAdhanOn) {
                                                Icon(
                                                    imageVector = Icons.Default.NotificationsOff,
                                                    contentDescription = "Adhan muted",
                                                    tint = MosqueClockColors.MahoganyMid.copy(alpha = 0.7f),
                                                    modifier = Modifier
                                                        .size(10.dp)
                                                        .padding(end = 2.dp)
                                                )
                                            }
                                            Text(
                                                text = if (isCustomTime) "${row.englishName} *" else row.englishName,
                                                fontFamily = AppSansFontFamily,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = if (row.isSunrise) 8.sp else if (row.isJumuah) 8.5.sp else 9.5.sp,
                                                color = if (isHighlightedJumuah) MosqueClockColors.RedOn else MosqueClockColors.InkBlack,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    }

                                    // RIGHT: AZAN (RED 7-SEGMENT LED)
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(MosqueClockColors.LedBlack)
                                            .border(
                                                if (isHighlightedJumuah) 1.5.dp else 1.2.dp,
                                                if (isHighlightedJumuah) MosqueClockColors.GoldTrim else MosqueClockColors.LedBorder,
                                                RoundedCornerShape(6.dp)
                                            )
                                            .padding(vertical = rowVerticalPad, horizontal = 4.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        SevenSegmentDisplay(
                                            text = formatTo12Hour(row.azan),
                                            activeColor = azanLedColor,
                                            dimColor = MosqueClockColors.RedOff,
                                            digitHeight = rowDigitH,
                                            digitSpacing = 2.dp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                }

                // 6. PINNED BOTTOM AREA: City/UTC label + Bottom Bar [Menu] [Azkar] ... [TEMP]
                // Always stays visible even on shorter phones or large display/font scales!
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    val tzText = com.example.data.WorldLocations.formatUtcOffset(timezoneOffset)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .clickable { onNavigateToSettings() }
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "${locationName.substringBefore(",").trim()}  •  $tzText",
                            fontFamily = ClockMonoFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.5.sp,
                            color = MosqueClockColors.MahoganyMid,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Spacer(modifier = Modifier.height(3.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Menu Button
                        Box(
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(MosqueClockColors.LedBlack)
                                .border(1.5.dp, MosqueClockColors.GoldTrim, RoundedCornerShape(8.dp))
                                .clickable { onMenuClick() }
                                .padding(horizontal = 13.dp, vertical = 10.dp)
                                .testTag("home_menu_button"),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = when (appLang) {
                                    "am" -> "ምናሌ"
                                    "ar" -> "القائمة"
                                    else -> "Menu"
                                },
                                fontFamily = AppSansFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = MosqueClockColors.YellowOn,
                                maxLines = 1
                            )
                        }

                        // Standalone Azkar Reminder Button (outside Menu/Tasbih!)
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(MosqueClockColors.LedBlack)
                                .border(
                                    1.5.dp,
                                    if (dhikrReminderEnabled) MosqueClockColors.GreenOn else MosqueClockColors.GoldTrim,
                                    RoundedCornerShape(8.dp)
                                )
                                .clickable { onAzkarClick() }
                                .padding(horizontal = 11.dp, vertical = 10.dp)
                                .testTag("home_azkar_button")
                        ) {
                            Icon(
                                imageVector = if (dhikrReminderEnabled) {
                                    Icons.Default.NotificationsActive
                                } else {
                                    Icons.Default.NotificationsOff
                                },
                                contentDescription = "Azkar Reminders",
                                tint = if (dhikrReminderEnabled) MosqueClockColors.GreenOn else MosqueClockColors.YellowOn,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = when (appLang) {
                                    "am" -> "አስታዋሽ"
                                    "ar" -> "الأذكار"
                                    else -> "Azkar"
                                },
                                fontFamily = AppSansFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = if (dhikrReminderEnabled) MosqueClockColors.GreenOn else MosqueClockColors.YellowOn,
                                maxLines = 1
                            )
                            if (dhikrReminderEnabled) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(MosqueClockColors.GreenOn)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.weight(1f))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(MosqueClockColors.LedBlack)
                                .border(1.2.dp, MosqueClockColors.LedBorder, RoundedCornerShape(8.dp))
                                .padding(horizontal = 8.dp, vertical = 6.dp)
                        ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.padding(end = 5.dp)
                        ) {
                            Text(
                                text = "الحرارة",
                                fontFamily = QuranArabicFontFamily,
                                fontSize = 8.sp,
                                color = Color.White
                            )
                            Text(
                                text = "TEMP",
                                fontFamily = AppSansFontFamily,
                                fontSize = 8.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                        SevenSegmentDisplay(
                            text = tempVal.toString().padStart(2, '0'),
                            activeColor = MosqueClockColors.YellowOn,
                            dimColor = MosqueClockColors.YellowOff,
                            digitHeight = 20.dp,
                            digitSpacing = 2.dp
                        )
                        Text(
                            text = "°C",
                            fontFamily = AppSansFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = MosqueClockColors.YellowOn,
                            modifier = Modifier.padding(start = 2.dp)
                        )
                    }
                    }
                }
            }
        }
    }

    // DIALOG: Adjust Prayer Adhan ON/OFF, Custom Exact Time, Offset & Iqamah Wait
    if (selectedPrayerToAdjust != null) {
        val prayerKey = selectedPrayerToAdjust!!
        val (pNameAm, pNameEn) = when (prayerKey) {
            "Fajr" -> "ፈጅር" to "Fajr"
            "Dhuhr" -> "ዙህር" to "Dhuhr"
            "Jumuah" -> "ጁምዓ (ዓርብ)" to "Jumu'ah (Friday)"
            "Asr" -> "ዐስር" to "Asr"
            "Maghrib" -> "መግሪብ" to "Maghrib"
            "Isha" -> "ዒሻእ" to "Isha"
            else -> "" to ""
        }
        val currentOffset = when (prayerKey) {
            "Fajr" -> fajrOffset
            "Dhuhr" -> dhuhrOffset
            "Jumuah" -> jumuahOffset
            "Asr" -> asrOffset
            "Maghrib" -> maghribOffset
            "Isha" -> ishaOffset
            else -> 0
        }
        val currentEqamaWait = when (prayerKey) {
            "Fajr" -> fajrEqamaWait
            "Dhuhr" -> dhuhrEqamaWait
            "Jumuah" -> jumuahEqamaWait
            "Asr" -> asrEqamaWait
            "Maghrib" -> maghribEqamaWait
            "Isha" -> ishaEqamaWait
            else -> 0
        }
        val currentAdhanTime = when (prayerKey) {
            "Fajr" -> times.fajr
            "Dhuhr" -> times.dhuhr
            "Jumuah" -> jumuahTime
            "Asr" -> times.asr
            "Maghrib" -> times.maghrib
            "Isha" -> times.isha
            else -> "12:00"
        }
        val isAdhanOn = adhanEnabledMap[prayerKey] != false
        val customTimeVal = customPrayerTimes[prayerKey].orEmpty()
        val hasCustomTime = customTimeVal.isNotBlank()

        AlertDialog(
            onDismissRequest = { selectedPrayerToAdjust = null },
            containerColor = MosqueClockColors.CreamPanel,
            title = {
                Text(
                    text = if (appLang == "am") "$pNameAm ማስተካከያ" else "$pNameEn Settings",
                    fontFamily = AppSansFontFamily,
                    fontWeight = FontWeight.Bold,
                    color = MosqueClockColors.MahoganyDark,
                    fontSize = 18.sp
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    // Per-prayer Adhan ON/OFF toggle + "Only this prayer" shortcut
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color.White.copy(alpha = 0.72f))
                            .border(1.dp, MosqueClockColors.TanPillarBorder.copy(alpha = 0.5f), RoundedCornerShape(10.dp))
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = if (isAdhanOn) Icons.Default.NotificationsActive else Icons.Default.NotificationsOff,
                                    contentDescription = null,
                                    tint = if (isAdhanOn) MosqueClockColors.MahoganyMid else Color.Gray,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (appLang == "am") "የዚህ ሰላት አዛን" else "Adhan Alert",
                                    fontFamily = AppSansFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = MosqueClockColors.MahoganyDark
                                )
                            }
                            Switch(
                                checked = isAdhanOn,
                                onCheckedChange = { viewModel.setPrayerAdhanEnabled(prayerKey, it) },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = MosqueClockColors.YellowOn,
                                    checkedTrackColor = MosqueClockColors.MahoganyMid
                                )
                            )
                        }
                        OutlinedButton(
                            onClick = { viewModel.setOnlyPrayerAdhanEnabled(prayerKey) },
                            border = BorderStroke(1.dp, MosqueClockColors.MahoganyMid),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = MosqueClockColors.MahoganyDark),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("home_only_this_adhan_button")
                        ) {
                            Text(
                                text = if (appLang == "am") "$pNameAm ብቻ አዛን እንዲል አድርግ" else "Adhan for $pNameEn Only",
                                fontFamily = AppSansFontFamily,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 12.sp
                            )
                        }
                    }

                    // Custom Exact Adhan Time Picker
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color.White.copy(alpha = 0.72f))
                            .border(1.dp, MosqueClockColors.TanPillarBorder.copy(alpha = 0.5f), RoundedCornerShape(10.dp))
                            .padding(10.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (appLang == "am") {
                                    if (hasCustomTime) "የተመረጠ ሰዓት" else "አዛን ሰዓት (አውቶ)"
                                } else {
                                    if (hasCustomTime) "Custom Adhan Time" else "Adhan Time (Auto)"
                                },
                                fontFamily = AppSansFontFamily,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MosqueClockColors.MahoganyDark
                            )
                            Text(
                                text = currentAdhanTime,
                                fontFamily = ClockMonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = if (hasCustomTime) MosqueClockColors.RedOn else MosqueClockColors.InkBlack
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = {
                                    val parts = currentAdhanTime.split(":")
                                    val initH = parts.getOrNull(0)?.toIntOrNull() ?: 12
                                    val initM = parts.getOrNull(1)?.toIntOrNull() ?: 0
                                    android.app.TimePickerDialog(
                                        context,
                                        { _, h, m ->
                                            val formatted = String.format(Locale.US, "%02d:%02d", h, m)
                                            viewModel.setCustomPrayerTime(prayerKey, formatted)
                                        },
                                        initH,
                                        initM,
                                        false
                                    ).show()
                                },
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = MosqueClockColors.MahoganyMid,
                                    contentColor = MosqueClockColors.YellowOn
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("home_pick_custom_time_button")
                            ) {
                                Icon(Icons.Default.Schedule, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (appLang == "am") "ሰዓት ምረጥ" else "Pick Time",
                                    fontFamily = AppSansFontFamily,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            if (hasCustomTime) {
                                OutlinedButton(
                                    onClick = { viewModel.setCustomPrayerTime(prayerKey, "") },
                                    border = BorderStroke(1.dp, MosqueClockColors.MahoganyMid),
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = MosqueClockColors.MahoganyDark),
                                    modifier = Modifier.heightIn(min = 48.dp)
                                ) {
                                    Text(
                                        text = if (appLang == "am") "አውቶ" else "Auto",
                                        fontFamily = AppSansFontFamily,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }
                    }

                    if (!hasCustomTime) {
                        ClockAdjustRow(
                            label = if (appLang == "am") "የአዛን ሰዓት ማስተካከያ (ደቂቃ)" else "Adhan Offset (minutes)",
                            valueText = if (currentOffset >= 0) "+$currentOffset min" else "$currentOffset min",
                            onMinus = { viewModel.setPrayerOffset(prayerKey, currentOffset - 1) },
                            onPlus = { viewModel.setPrayerOffset(prayerKey, currentOffset + 1) }
                        )
                    }
                    ClockAdjustRow(
                        label = if (appLang == "am") "የኢቃማ መጠባበቂያ (ደቂቃ)" else "Iqamah Wait (minutes)",
                        valueText = "$currentEqamaWait min",
                        onMinus = { viewModel.setEqamaWait(prayerKey, (currentEqamaWait - 1).coerceAtLeast(0)) },
                        onPlus = { viewModel.setEqamaWait(prayerKey, (currentEqamaWait + 1).coerceAtMost(60)) }
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = { selectedPrayerToAdjust = null },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MosqueClockColors.MahoganyMid,
                        contentColor = MosqueClockColors.YellowOn
                    ),
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text(if (appLang == "am") "ዝጋ" else "Done", fontFamily = AppSansFontFamily, fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    // DIALOG: Main Clock Calibration
    if (showClockAdjustmentDialog) {
        AlertDialog(
            onDismissRequest = { showClockAdjustmentDialog = false },
            containerColor = MosqueClockColors.CreamPanel,
            title = {
                Text(
                    text = if (appLang == "am") "የሰዓት ማስተካከያ" else "Clock Calibration",
                    fontFamily = AppSansFontFamily,
                    fontWeight = FontWeight.Bold,
                    color = MosqueClockColors.MahoganyDark,
                    fontSize = 18.sp
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = if (appLang == "am") "በስልኩ ሰዓት እና በቦርዱ ሰዓት መካከል ልዩነት ካለ እዚህ ያስተካክሉ።" else "Adjust if the clock differs from your phone time.",
                        fontFamily = AppSansFontFamily,
                        fontSize = 13.sp,
                        color = MosqueClockColors.InkBlack,
                        textAlign = TextAlign.Center
                    )
                    ClockAdjustRow(
                        label = if (clockOffsetMinutes == 0) {
                            if (appLang == "am") "ከስልኩ ጋር ተመሳስሏል" else "Synced with phone"
                        } else {
                            if (appLang == "am") "የተስተካከለ ልዩነት" else "Manual offset"
                        },
                        valueText = if (clockOffsetMinutes >= 0) "+$clockOffsetMinutes min" else "$clockOffsetMinutes min",
                        onMinus = { viewModel.setClockOffsetMinutes(clockOffsetMinutes - 1) },
                        onPlus = { viewModel.setClockOffsetMinutes(clockOffsetMinutes + 1) }
                    )
                    if (clockOffsetMinutes != 0) {
                        OutlinedButton(
                            onClick = { viewModel.setClockOffsetMinutes(0) },
                            border = BorderStroke(1.dp, MosqueClockColors.MahoganyMid),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = MosqueClockColors.MahoganyDark),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                        ) {
                            Text(if (appLang == "am") "ወደ ስልኩ ሰዓት መልስ" else "Sync with Phone", fontFamily = AppSansFontFamily)
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { showClockAdjustmentDialog = false },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MosqueClockColors.MahoganyMid,
                        contentColor = MosqueClockColors.YellowOn
                    ),
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text(if (appLang == "am") "ዝጋ" else "Close", fontFamily = AppSansFontFamily, fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}

@Composable
private fun ClockAdjustRow(
    label: String,
    valueText: String,
    onMinus: () -> Unit,
    onPlus: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(Color.White.copy(alpha = 0.65f))
            .border(1.dp, MosqueClockColors.TanPillarBorder.copy(alpha = 0.5f), RoundedCornerShape(10.dp))
            .padding(10.dp)
    ) {
        Text(
            text = label,
            fontFamily = AppSansFontFamily,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = MosqueClockColors.MahoganyDark
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                onClick = onMinus,
                shape = CircleShape,
                color = MosqueClockColors.MahoganyMid,
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("−", fontSize = 22.sp, color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
            Text(
                text = valueText,
                fontFamily = ClockMonoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = MosqueClockColors.InkBlack
            )
            Surface(
                onClick = onPlus,
                shape = CircleShape,
                color = MosqueClockColors.MahoganyMid,
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("+", fontSize = 22.sp, color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

private data class LedPrayerRow(
    val key: String?,
    val arabicName: String,
    val englishName: String,
    val azan: String,
    val eqama: String,
    val isSunrise: Boolean,
    val isJumuah: Boolean = false
)

fun addMinutes(timeStr: String, minutesToAdd: Int): String {
    return try {
        val parts = timeStr.split(":")
        val h = parts[0].toInt()
        val m = parts[1].toInt()
        val totalMin = (h * 60 + m + minutesToAdd) % 1440
        val finalH = totalMin / 60
        val finalM = totalMin % 60
        String.format(Locale.US, "%02d:%02d", finalH, finalM)
    } catch (_: Exception) {
        timeStr
    }
}
