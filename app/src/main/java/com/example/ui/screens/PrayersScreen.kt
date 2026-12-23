package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CheckCircleOutline
import androidx.compose.material.icons.filled.QueryBuilder
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.IslamicViewModel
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

    val pTimes = prayerTimes ?: com.example.data.PrayerTimesCalculator.PrayerTimes(
        fajr = "04:56",
        sunrise = "06:12",
        dhuhr = "12:30",
        asr = "15:55",
        maghrib = "18:48",
        isha = "20:00"
    )

    // Standard prayers list
    val prayersList = remember {
        listOf("Fajr", "Dhuhr", "Asr", "Maghrib", "Isha")
    }

    val displayNames = remember(appLang) {
        mapOf(
            "Fajr" to IslamicTranslations.get("fajr", appLang),
            "Dhuhr" to IslamicTranslations.get("dhuhr", appLang),
            "Asr" to IslamicTranslations.get("asr", appLang),
            "Maghrib" to IslamicTranslations.get("maghrib", appLang),
            "Isha" to IslamicTranslations.get("isha", appLang)
        )
    }

    val timesMap = remember(pTimes) {
        mapOf(
            "Fajr" to pTimes.fajr,
            "Dhuhr" to pTimes.dhuhr,
            "Asr" to pTimes.asr,
            "Maghrib" to pTimes.maghrib,
            "Isha" to pTimes.isha
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(IslamicTranslations.get("prayer_tracker", appLang)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0F5A44),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFFFAF6EE))
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = IslamicTranslations.get("today_prayers", appLang),
                style = MaterialTheme.typography.titleMedium,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = dateStr,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray,
                modifier = Modifier.padding(bottom = 20.dp)
            )

            // Progress Indicators
            val completedCount = prayersList.count { p ->
                todayLogs.any { it.prayerName.equals(p, ignoreCase = true) && it.isCompleted }
            }
            val progressPercent = completedCount.toFloat() / prayersList.size.toFloat()

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (appLang == "am") "የእለቱ የሶላት አፈጻጸም" else "Daily Completion",
                            fontWeight = FontWeight.Bold,
                            color = Color.Black,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "$completedCount / ${prayersList.size}",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0F5A44),
                            fontSize = 14.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = progressPercent,
                        color = Color(0xFF22C55E),
                        trackColor = Color(0xFFE2E8F0),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp))
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Prayers checklist list
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                prayersList.forEach { pName ->
                    val isChecked = todayLogs.any {
                        it.prayerName.equals(pName, ignoreCase = true) && it.isCompleted
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (isChecked) Color(0xFFDCFCE7) else Color.White
                        ),
                        border = BorderStroke(
                            1.dp,
                            if (isChecked) Color(0xFF86EFAC) else Color.LightGray.copy(alpha = 0.5f)
                        )
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.QueryBuilder,
                                    contentDescription = null,
                                    tint = if (isChecked) Color(0xFF15803D) else Color.Gray,
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(modifier = Modifier.width(16.dp))
                                Column {
                                    Text(
                                        text = displayNames[pName] ?: pName,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp,
                                        color = if (isChecked) Color(0xFF15803D) else Color.Black
                                    )
                                    Text(
                                        text = timesMap[pName] ?: "--:--",
                                        fontSize = 13.sp,
                                        color = Color.Gray
                                    )
                                }
                            }

                            // Interactive Check off action
                            IconButton(
                                onClick = {
                                    viewModel.togglePrayerLog(pName, dateStr, isChecked)
                                }
                            ) {
                                Icon(
                                    imageVector = if (isChecked) Icons.Default.CheckCircle else Icons.Default.CheckCircleOutline,
                                    contentDescription = "Toggle Complete",
                                    tint = if (isChecked) Color(0xFF22C55E) else Color.Gray,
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
