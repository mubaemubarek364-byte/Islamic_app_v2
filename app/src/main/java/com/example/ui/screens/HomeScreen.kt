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
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.NotificationsOff
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Thermostat
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PrayerTimesCalculator
import com.example.ui.IslamicViewModel
import com.example.ui.theme.AppSansFontFamily
import com.example.ui.theme.ClockMonoFontFamily
import com.example.ui.theme.QuranArabicFontFamily
import com.example.ui.theme.SanctuaryBackdrop
import com.example.ui.theme.SanctuaryPalette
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
    val timezoneOffset by viewModel.timezoneOffset.collectAsState()
    val autoAdhanEnabled by viewModel.autoAdhanEnabled.collectAsState()

    val fajrEqamaWait by viewModel.fajrEqamaWait.collectAsState()
    val dhuhrEqamaWait by viewModel.dhuhrEqamaWait.collectAsState()
    val asrEqamaWait by viewModel.asrEqamaWait.collectAsState()
    val maghribEqamaWait by viewModel.maghribEqamaWait.collectAsState()
    val ishaEqamaWait by viewModel.ishaEqamaWait.collectAsState()

    val fajrOffset by viewModel.fajrOffset.collectAsState()
    val dhuhrOffset by viewModel.dhuhrOffset.collectAsState()
    val asrOffset by viewModel.asrOffset.collectAsState()
    val maghribOffset by viewModel.maghribOffset.collectAsState()
    val ishaOffset by viewModel.ishaOffset.collectAsState()
    val clockOffsetMinutes by viewModel.clockOffsetMinutes.collectAsState()

    var selectedPrayerToAdjust by remember { mutableStateOf<String?>(null) }
    var showClockAdjustmentDialog by remember { mutableStateOf(false) }

    // Clock formatting
    val hour24 = currentDateTime.get(Calendar.HOUR_OF_DAY)
    val isPm = hour24 >= 12
    val hour12 = currentDateTime.get(Calendar.HOUR)
    val displayHour = if (hour12 == 0) 12 else hour12
    val minute = currentDateTime.get(Calendar.MINUTE)
    val second = currentDateTime.get(Calendar.SECOND)
    val timeString = String.format(Locale.US, "%02d:%02d", displayHour, minute)
    val secString = String.format(Locale.US, "%02d", second)
    val amPmLabel = if (isPm) "PM" else "AM"

    // Dates (Gregorian + Hijri)
    val gregDateString = remember(currentDateTime) {
        SimpleDateFormat("EEE, dd MMM yyyy", Locale.US).format(currentDateTime.time)
    }
    val hijriDateString = remember(currentDateTime.get(Calendar.DAY_OF_YEAR)) {
        try {
            val date = HijrahDate.now()
            DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale.US).format(date) + " AH"
        } catch (e: Throwable) {
            "29 Muharram 1448 AH"
        }
    }

    // Smooth toggle between Gregorian & Hijri in compact header chip OR display both nicely
    var showHijriFirst by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        while (true) {
            kotlinx.coroutines.delay(5000)
            showHijriFirst = !showHijriFirst
        }
    }

    val dayOfWeek = currentDateTime.get(Calendar.DAY_OF_WEEK) // SUN=1..SAT=7
    val shortDays = listOf("S", "M", "T", "W", "T", "F", "S")
    val dayNames = listOf("SUN", "MON", "TUE", "WED", "THU", "FRI", "SAT")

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
        } catch (e: Exception) {
            time24
        }
    }

    fun tzLabel(offset: Double): String {
        val h = offset.toInt()
        return if (offset >= 0) "UTC+$h" else "UTC$h"
    }

    val fajrEqama = addMinutes(times.fajr, fajrEqamaWait)
    val zuhrEqama = addMinutes(times.dhuhr, dhuhrEqamaWait)
    val asrEqama = addMinutes(times.asr, asrEqamaWait)
    val maghribEqama = addMinutes(times.maghrib, maghribEqamaWait)
    val ishaEqama = addMinutes(times.isha, ishaEqamaWait)

    val displayNextPrayer = when (appLang) {
        "am" -> when (nextPrayerName.lowercase(Locale.US)) {
            "fajr" -> "ፈጅር"
            "dhuhr", "zuhr" -> "ዙህር"
            "asr" -> "ዐስር"
            "maghrib", "magrib" -> "መግሪብ"
            "isha" -> "ዒሻእ"
            else -> nextPrayerName
        }
        "ar" -> when (nextPrayerName.lowercase(Locale.US)) {
            "fajr" -> "الفجر"
            "dhuhr", "zuhr" -> "الظهر"
            "asr" -> "العصر"
            "maghrib", "magrib" -> "المغرب"
            "isha" -> "العشاء"
            else -> nextPrayerName
        }
        else -> when (nextPrayerName.lowercase(Locale.US)) {
            "dhuhr", "zuhr" -> "Dhuhr"
            "maghrib", "magrib" -> "Maghrib"
            else -> nextPrayerName
        }
    }

    val prayerRows = listOf(
        HomePrayerRow("Fajr", "الفجر", if (appLang == "am") "ፈጅር" else "Fajr", times.fajr, fajrEqama, false),
        HomePrayerRow(null, "الشروق", if (appLang == "am") "ፀሐይ መውጫ" else "Shuruq", times.sunrise, "--:--", true),
        HomePrayerRow("Dhuhr", "الظهر", if (appLang == "am") "ዙህር" else "Dhuhr", times.dhuhr, zuhrEqama, false),
        HomePrayerRow("Asr", "العصر", if (appLang == "am") "ዐስር" else "Asr", times.asr, asrEqama, false),
        HomePrayerRow("Maghrib", "المغرب", if (appLang == "am") "መግሪብ" else "Maghrib", times.maghrib, maghribEqama, false),
        HomePrayerRow("Isha", "العشاء", if (appLang == "am") "ዒሻእ" else "Isha", times.isha, ishaEqama, false)
    )

    val normalizedNext = nextPrayerName.lowercase(Locale.US).let {
        when (it) {
            "zuhr" -> "dhuhr"
            "magrib" -> "maghrib"
            else -> it
        }
    }

    SanctuaryBackdrop(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 1. TOP BAR: Menu | Location Pill | Quick Settings
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    onClick = onMenuClick,
                    shape = RoundedCornerShape(14.dp),
                    color = SanctuaryPalette.Gold,
                    contentColor = SanctuaryPalette.TextOnGold,
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("home_menu_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Menu,
                            contentDescription = "Open Menu",
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (appLang == "am") "ሜኑ" else if (appLang == "ar") "القائمة" else "Menu",
                            fontFamily = AppSansFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp
                        )
                    }
                }

                // Location & Timezone Pill (tappable -> Settings)
                Surface(
                    onClick = onNavigateToSettings,
                    shape = RoundedCornerShape(14.dp),
                    color = SanctuaryPalette.Surface,
                    border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder),
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 8.dp)
                        .heightIn(min = 48.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LocationOn,
                            contentDescription = null,
                            tint = SanctuaryPalette.GoldBright,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = locationName.substringBefore(",").trim(),
                                fontFamily = AppSansFontFamily,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 13.sp,
                                color = SanctuaryPalette.TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${tzLabel(timezoneOffset)} • ${tempVal}°C",
                                fontFamily = AppSansFontFamily,
                                fontSize = 10.sp,
                                color = SanctuaryPalette.TextSecondary,
                                maxLines = 1
                            )
                        }
                    }
                }

                // Adhan / Settings quick action
                Surface(
                    onClick = onNavigateToSettings,
                    shape = RoundedCornerShape(14.dp),
                    color = SanctuaryPalette.Surface,
                    border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = if (autoAdhanEnabled) Icons.Rounded.NotificationsActive else Icons.Rounded.NotificationsOff,
                            contentDescription = "Settings",
                            tint = if (autoAdhanEnabled) SanctuaryPalette.GoldBright else SanctuaryPalette.TextSecondary,
                            modifier = Modifier.size(21.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 2. BISMILLAH CALLIGRAPHY HEADER
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                Text(
                    text = "بِسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ",
                    fontFamily = QuranArabicFontFamily,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Normal,
                    color = SanctuaryPalette.GoldSoft,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // 3. HERO SANCTUARY CLOCK & NEXT ADHAN COUNTDOWN CARD
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = Color.Transparent,
                border = BorderStroke(1.4.dp, SanctuaryPalette.GoldBorderStrong)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    SanctuaryPalette.SurfaceActive,
                                    SanctuaryPalette.Surface,
                                    SanctuaryPalette.DeepNight
                                )
                            )
                        )
                        .padding(horizontal = 18.dp, vertical = 18.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Tappable Clock Display
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { showClockAdjustmentDialog = true }
                                .padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = timeString,
                                fontFamily = ClockMonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 54.sp,
                                color = SanctuaryPalette.TextPrimary,
                                letterSpacing = 1.sp,
                                modifier = Modifier.testTag("led_current_time")
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Column(
                                modifier = Modifier.padding(bottom = 9.dp),
                                horizontalAlignment = Alignment.Start
                            ) {
                                Text(
                                    text = secString,
                                    fontFamily = ClockMonoFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = SanctuaryPalette.GoldBright
                                )
                                Text(
                                    text = amPmLabel,
                                    fontFamily = AppSansFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp,
                                    color = SanctuaryPalette.Gold
                                )
                            }
                        }

                        // Subtle calibration hint
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.clickable { showClockAdjustmentDialog = true }
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Tune,
                                contentDescription = null,
                                tint = SanctuaryPalette.TextSecondary.copy(alpha = 0.8f),
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (clockOffsetMinutes == 0) {
                                    if (appLang == "am") "ሰዓቱን ለማስተካከል ይንኩ" else "Tap time to calibrate"
                                } else {
                                    val sign = if (clockOffsetMinutes > 0) "+" else ""
                                    if (appLang == "am") "ማስተካከያ: $sign$clockOffsetMinutes ደቂቃ" else "Calibrated: $sign$clockOffsetMinutes min"
                                },
                                fontFamily = AppSansFontFamily,
                                fontSize = 11.sp,
                                color = SanctuaryPalette.TextSecondary
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Full-width Date Strip (both Gregorian & Hijri cleanly visible, zero clipping!)
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = SanctuaryPalette.DeepNight.copy(alpha = 0.65f),
                            border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Crossfade(
                                targetState = showHijriFirst,
                                label = "date_toggle"
                            ) { hijriFocus ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 12.dp, vertical = 9.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.CalendarMonth,
                                            contentDescription = null,
                                            tint = SanctuaryPalette.GoldBright,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Column {
                                            Text(
                                                text = if (hijriFocus) hijriDateString else gregDateString,
                                                fontFamily = AppSansFontFamily,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 13.sp,
                                                color = SanctuaryPalette.GoldSoft,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = if (hijriFocus) gregDateString else hijriDateString,
                                                fontFamily = AppSansFontFamily,
                                                fontSize = 11.sp,
                                                color = SanctuaryPalette.TextSecondary,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = SanctuaryPalette.GoldSubtleBg
                                    ) {
                                        Text(
                                            text = if (hijriFocus) "هجري" else "GREG",
                                            fontFamily = if (hijriFocus) QuranArabicFontFamily else AppSansFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 11.sp,
                                            color = SanctuaryPalette.GoldBright,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Next Adhan Countdown Banner
                        Surface(
                            onClick = onNavigateToSettings,
                            shape = RoundedCornerShape(16.dp),
                            color = SanctuaryPalette.GoldSubtleBg,
                            border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = when (appLang) {
                                            "am" -> "ቀጣዩ አዛን"
                                            "ar" -> "الأذان القادم"
                                            else -> "NEXT ADHAN"
                                        },
                                        fontFamily = AppSansFontFamily,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SanctuaryPalette.Gold,
                                        letterSpacing = 0.8.sp
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = displayNextPrayer,
                                        fontFamily = if (appLang == "ar") QuranArabicFontFamily else AppSansFontFamily,
                                        fontSize = 19.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SanctuaryPalette.TextPrimary
                                    )
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Rounded.Schedule,
                                        contentDescription = null,
                                        tint = SanctuaryPalette.GoldBright,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = nextPrayerCountdown,
                                        fontFamily = ClockMonoFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 20.sp,
                                        color = SanctuaryPalette.GoldBright,
                                        modifier = Modifier.testTag("led_countdown")
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Weekday Ribbon
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            dayNames.forEachIndexed { index, label ->
                                val isToday = dayOfWeek == index + 1
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (isToday) SanctuaryPalette.Gold else Color.Transparent)
                                        .padding(horizontal = 8.dp, vertical = 5.dp)
                                ) {
                                    Text(
                                        text = label,
                                        fontFamily = AppSansFontFamily,
                                        fontWeight = if (isToday) FontWeight.Bold else FontWeight.Medium,
                                        fontSize = 10.sp,
                                        color = if (isToday) SanctuaryPalette.TextOnGold else SanctuaryPalette.TextSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // 4. PRAYER SCHEDULE TABLE HEADER
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (appLang == "am") "ሰላት" else if (appLang == "ar") "الصلاة" else "PRAYER",
                    fontFamily = AppSansFontFamily,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = SanctuaryPalette.Gold,
                    letterSpacing = 0.8.sp,
                    modifier = Modifier.weight(1.4f)
                )
                Text(
                    text = if (appLang == "am") "አዛን" else if (appLang == "ar") "الأذان" else "ADHAN",
                    fontFamily = AppSansFontFamily,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = SanctuaryPalette.Gold,
                    letterSpacing = 0.8.sp,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.weight(0.95f)
                )
                Text(
                    text = if (appLang == "am") "ኢቃማ" else if (appLang == "ar") "الإقامة" else "IQAMAH",
                    fontFamily = AppSansFontFamily,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = SanctuaryPalette.Gold,
                    letterSpacing = 0.8.sp,
                    textAlign = TextAlign.End,
                    modifier = Modifier.weight(0.95f)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // 5. UNIFIED PRAYER TIMES ROWS (tap any prayer row to adjust offset & Iqamah!)
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                prayerRows.forEach { row ->
                    val isNext = row.key != null && row.key.lowercase(Locale.US) == normalizedNext
                    val bgColor = when {
                        isNext -> SanctuaryPalette.SurfaceActive
                        row.isSunrise -> SanctuaryPalette.DeepNight.copy(alpha = 0.55f)
                        else -> SanctuaryPalette.Surface
                    }
                    val borderColor = if (isNext) SanctuaryPalette.GoldBright else SanctuaryPalette.GoldBorder

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 58.dp),
                        shape = RoundedCornerShape(16.dp),
                        color = bgColor,
                        border = BorderStroke(if (isNext) 1.5.dp else 1.dp, borderColor),
                        onClick = {
                            if (row.key != null) selectedPrayerToAdjust = row.key
                        },
                        enabled = row.key != null
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Prayer Name (Arabic in Amiri + English/Amharic)
                            Row(
                                modifier = Modifier.weight(1.4f),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                if (row.isSunrise) {
                                    Box(
                                        modifier = Modifier
                                            .size(32.dp)
                                            .clip(CircleShape)
                                            .background(SanctuaryPalette.GoldSubtleBg),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.WbSunny,
                                            contentDescription = null,
                                            tint = SanctuaryPalette.GoldBright,
                                            modifier = Modifier.size(17.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(10.dp))
                                } else if (isNext) {
                                    Box(
                                        modifier = Modifier
                                            .width(4.dp)
                                            .height(30.dp)
                                            .clip(RoundedCornerShape(2.dp))
                                            .background(SanctuaryPalette.GoldBright)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                } else {
                                    Spacer(modifier = Modifier.width(14.dp))
                                }

                                Column {
                                    Text(
                                        text = row.displayName,
                                        fontFamily = AppSansFontFamily,
                                        fontWeight = if (isNext) FontWeight.Bold else FontWeight.SemiBold,
                                        fontSize = 15.sp,
                                        color = if (isNext) SanctuaryPalette.GoldSoft else SanctuaryPalette.TextPrimary,
                                        maxLines = 1
                                    )
                                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                        Text(
                                            text = row.arabicName,
                                            fontFamily = QuranArabicFontFamily,
                                            fontSize = 14.sp,
                                            color = if (isNext) SanctuaryPalette.GoldBright else SanctuaryPalette.TextSecondary,
                                            maxLines = 1
                                        )
                                    }
                                }
                            }

                            // Adhan Time
                            Text(
                                text = formatTo12Hour(row.azan),
                                fontFamily = ClockMonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = if (isNext) SanctuaryPalette.GoldBright else SanctuaryPalette.TextPrimary,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.weight(0.95f)
                            )

                            // Iqamah Time
                            Text(
                                text = formatTo12Hour(row.eqama),
                                fontFamily = ClockMonoFontFamily,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 15.sp,
                                color = when {
                                    row.isSunrise -> SanctuaryPalette.TextSecondary.copy(alpha = 0.6f)
                                    isNext -> SanctuaryPalette.Success
                                    else -> SanctuaryPalette.TextSecondary
                                },
                                textAlign = TextAlign.End,
                                modifier = Modifier.weight(0.95f)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = if (appLang == "am") "የአዛንና የኢቃማ ሰዓት ለማስተካከል የሰላቱን ረድፍ ይንኩ" else "Tap any prayer row to adjust Adhan or Iqamah",
                fontFamily = AppSansFontFamily,
                fontSize = 11.sp,
                color = SanctuaryPalette.TextSecondary.copy(alpha = 0.85f),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
        }
    }

    // DIALOG: Prayer Adhan Offset & Iqamah Wait Adjustment
    if (selectedPrayerToAdjust != null) {
        val prayerKey = selectedPrayerToAdjust!!
        val (pNameAm, pNameEn) = when (prayerKey) {
            "Fajr" -> "ፈጅር" to "Fajr"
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
            containerColor = SanctuaryPalette.Surface,
            titleContentColor = SanctuaryPalette.GoldBright,
            title = {
                Text(
                    text = if (appLang == "am") "$pNameAm ማስተካከያ" else "$pNameEn Adjustment",
                    fontFamily = AppSansFontFamily,
                    fontWeight = FontWeight.Bold,
                    color = SanctuaryPalette.GoldBright,
                    fontSize = 18.sp
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    SanctuaryAdjustControl(
                        label = if (appLang == "am") "የአዛን ሰዓት ማስተካከያ (ደቂቃ)" else "Adhan Offset (minutes)",
                        valueText = if (currentOffset >= 0) "+$currentOffset min" else "$currentOffset min",
                        onMinus = { viewModel.setPrayerOffset(prayerKey, currentOffset - 1) },
                        onPlus = { viewModel.setPrayerOffset(prayerKey, currentOffset + 1) }
                    )
                    SanctuaryAdjustControl(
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
                        containerColor = SanctuaryPalette.Gold,
                        contentColor = SanctuaryPalette.TextOnGold
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text(
                        text = if (appLang == "am") "ተከናውኗል" else "Done",
                        fontFamily = AppSansFontFamily,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        )
    }

    // DIALOG: Main Clock Calibration
    if (showClockAdjustmentDialog) {
        AlertDialog(
            onDismissRequest = { showClockAdjustmentDialog = false },
            containerColor = SanctuaryPalette.Surface,
            title = {
                Text(
                    text = if (appLang == "am") "የሰዓት ማስተካከያ" else "Clock Calibration",
                    fontFamily = AppSansFontFamily,
                    fontWeight = FontWeight.Bold,
                    color = SanctuaryPalette.GoldBright,
                    fontSize = 18.sp
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = if (appLang == "am") "በስልኩ ሰዓት እና በቦርዱ ሰዓት መካከል ልዩነት ካለ እዚህ ያስተካክሉ።" else "Adjust only if your local mosque clock differs from your phone time.",
                        fontFamily = AppSansFontFamily,
                        fontSize = 13.sp,
                        color = SanctuaryPalette.TextSecondary,
                        textAlign = TextAlign.Center
                    )
                    SanctuaryAdjustControl(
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
                            border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = SanctuaryPalette.GoldBright),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                        ) {
                            Text(
                                text = if (appLang == "am") "ወደ ስልኩ ሰዓት መልስ" else "Reset to Phone Time",
                                fontFamily = AppSansFontFamily,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { showClockAdjustmentDialog = false },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SanctuaryPalette.Gold,
                        contentColor = SanctuaryPalette.TextOnGold
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text(
                        text = if (appLang == "am") "ዝጋ" else "Close",
                        fontFamily = AppSansFontFamily,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        )
    }
}

@Composable
private fun SanctuaryAdjustControl(
    label: String,
    valueText: String,
    onMinus: () -> Unit,
    onPlus: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = SanctuaryPalette.DeepNight.copy(alpha = 0.65f),
        border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = label,
                fontFamily = AppSansFontFamily,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = SanctuaryPalette.GoldSoft
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    onClick = onMinus,
                    shape = CircleShape,
                    color = SanctuaryPalette.SurfaceElevated,
                    border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong),
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("−", fontSize = 22.sp, color = SanctuaryPalette.GoldBright, fontWeight = FontWeight.Bold)
                    }
                }
                Text(
                    text = valueText,
                    fontFamily = ClockMonoFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    color = SanctuaryPalette.TextPrimary
                )
                Surface(
                    onClick = onPlus,
                    shape = CircleShape,
                    color = SanctuaryPalette.Gold,
                    modifier = Modifier.size(48.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text("+", fontSize = 22.sp, color = SanctuaryPalette.TextOnGold, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

private data class HomePrayerRow(
    val key: String?,
    val arabicName: String,
    val displayName: String,
    val azan: String,
    val eqama: String,
    val isSunrise: Boolean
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
    } catch (e: Exception) {
        timeStr
    }
}
