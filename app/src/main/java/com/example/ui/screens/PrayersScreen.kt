package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PrayerTimesCalculator
import com.example.ui.IslamicViewModel
import com.example.ui.theme.ClockMonoFontFamily
import com.example.ui.theme.QuranArabicFontFamily
import com.example.ui.theme.SanctuaryBackdrop
import com.example.ui.theme.SanctuaryPalette
import com.example.ui.translation.IslamicTranslations

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrayersScreen(
    viewModel: IslamicViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val appLang by viewModel.appLanguage.collectAsState()
    val dateStr by viewModel.currentDateString.collectAsState()
    val todayLogs by viewModel.todayPrayerLogs.collectAsState()
    val prayerTimes by viewModel.prayerTimes.collectAsState()
    val jumuahTime by viewModel.jumuahTime.collectAsState()
    val adhanEnabledMap by viewModel.adhanEnabledMap.collectAsState()

    val pTimes = prayerTimes ?: PrayerTimesCalculator.PrayerTimes(
        fajr = "05:21",
        sunrise = "06:36",
        dhuhr = "12:24",
        asr = "15:43",
        maghrib = "18:12",
        isha = "19:23"
    )

    val prayersList = remember { listOf("Fajr", "Dhuhr", "Jumuah", "Asr", "Maghrib", "Isha") }
    val displayNames = remember(appLang) {
        mapOf(
            "Fajr" to IslamicTranslations.get("fajr", appLang),
            "Dhuhr" to IslamicTranslations.get("dhuhr", appLang),
            "Jumuah" to when (appLang) {
                "am" -> "ጁምዓ (ዓርብ)"
                "ar" -> "الجمعة"
                else -> "Jumu'ah (Friday)"
            },
            "Asr" to IslamicTranslations.get("asr", appLang),
            "Maghrib" to IslamicTranslations.get("maghrib", appLang),
            "Isha" to IslamicTranslations.get("isha", appLang)
        )
    }
    val arabicNames = remember {
        mapOf(
            "Fajr" to "الفجر",
            "Dhuhr" to "الظهر",
            "Jumuah" to "الجمعة",
            "Asr" to "العصر",
            "Maghrib" to "المغرب",
            "Isha" to "العشاء"
        )
    }
    val timesMap = remember(pTimes, jumuahTime) {
        mapOf(
            "Fajr" to pTimes.fajr,
            "Dhuhr" to pTimes.dhuhr,
            "Jumuah" to jumuahTime,
            "Asr" to pTimes.asr,
            "Maghrib" to pTimes.maghrib,
            "Isha" to pTimes.isha
        )
    }

    val completedCount = prayersList.count { p ->
        todayLogs.any { it.prayerName.equals(p, ignoreCase = true) && it.isCompleted }
    }
    val progressPercent = completedCount.toFloat() / prayersList.size.toFloat()

    Scaffold(
        containerColor = SanctuaryPalette.DeepNight,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = IslamicTranslations.get("prayer_tracker", appLang),
                        fontWeight = FontWeight.Bold,
                        fontSize = 19.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SanctuaryPalette.DeepNight,
                    titleContentColor = SanctuaryPalette.GoldBright,
                    navigationIconContentColor = SanctuaryPalette.GoldBright
                )
            )
        }
    ) { padding ->
        SanctuaryBackdrop(modifier = modifier.padding(padding)) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Royal Emerald & Gold Daily Progress Hero Card
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        color = Color.Transparent,
                        border = BorderStroke(1.2.dp, SanctuaryPalette.GoldBorderStrong)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(SanctuaryPalette.SurfaceActive, SanctuaryPalette.Surface)
                                    )
                                )
                                .padding(20.dp)
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            text = IslamicTranslations.get("today_prayers", appLang),
                                            color = SanctuaryPalette.TextPrimary,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 18.sp
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = dateStr,
                                            color = SanctuaryPalette.TextSecondary,
                                            fontSize = 12.sp
                                        )
                                    }
                                    Text(
                                        text = "$completedCount / ${prayersList.size}",
                                        color = SanctuaryPalette.GoldBright,
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 24.sp,
                                        fontFamily = FontFamily.Monospace
                                    )
                                }

                                LinearProgressIndicator(
                                    progress = { progressPercent },
                                    color = SanctuaryPalette.Gold,
                                    trackColor = SanctuaryPalette.DeepNight.copy(alpha = 0.6f),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(9.dp)
                                        .clip(RoundedCornerShape(5.dp))
                                )
                            }
                        }
                    }
                }

                // Prayer Checklist Cards
                items(prayersList) { pName ->
                    val isChecked = todayLogs.any {
                        it.prayerName.equals(pName, ignoreCase = true) && it.isCompleted
                    }

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { viewModel.togglePrayerLog(pName, dateStr, !isChecked) },
                        shape = RoundedCornerShape(18.dp),
                        color = if (isChecked) SanctuaryPalette.SurfaceActive else SanctuaryPalette.Surface,
                        border = BorderStroke(
                            width = if (isChecked) 1.4.dp else 1.dp,
                            color = if (isChecked) SanctuaryPalette.Gold else SanctuaryPalette.GoldBorder
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(42.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (isChecked) SanctuaryPalette.Gold else SanctuaryPalette.GoldSubtleBg
                                    )
                                    .border(
                                        1.dp,
                                        SanctuaryPalette.Gold.copy(alpha = 0.4f),
                                        CircleShape
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Schedule,
                                    contentDescription = null,
                                    tint = if (isChecked) SanctuaryPalette.TextOnGold else SanctuaryPalette.GoldBright,
                                    modifier = Modifier.size(20.dp)
                                )
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = displayNames[pName] ?: pName,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 16.sp,
                                        color = if (isChecked) SanctuaryPalette.GoldBright else SanctuaryPalette.TextPrimary
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = arabicNames[pName] ?: "",
                                        fontSize = 16.sp,
                                        color = SanctuaryPalette.GoldSoft.copy(alpha = 0.85f),
                                        fontFamily = QuranArabicFontFamily
                                    )
                                }
                                val isAdhanOn = adhanEnabledMap[pName] != false
                                Text(
                                    text = "${timesMap[pName] ?: "--:--"}  •  " + when {
                                        isAdhanOn && appLang == "am" -> "አዛን በርቷል"
                                        isAdhanOn && appLang == "ar" -> "الأذان مفعل"
                                        isAdhanOn -> "Adhan On"
                                        appLang == "am" -> "ዝም"
                                        appLang == "ar" -> "صامت"
                                        else -> "Muted"
                                    },
                                    fontSize = 12.sp,
                                    fontFamily = ClockMonoFontFamily,
                                    color = if (isAdhanOn) SanctuaryPalette.GoldSoft else SanctuaryPalette.TextSecondary
                                )
                            }

                            IconButton(
                                onClick = { viewModel.togglePrayerLog(pName, dateStr, !isChecked) }
                            ) {
                                Icon(
                                    imageVector = if (isChecked) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                                    contentDescription = if (isChecked) "Completed" else "Mark completed",
                                    tint = if (isChecked) SanctuaryPalette.Success else SanctuaryPalette.Gold.copy(alpha = 0.65f),
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
