package com.example.ui.screens

import android.app.AlarmManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.foundation.border
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import com.example.R
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.alarm.AdhanAlarmReceiver
import com.example.alarm.AdhanAlarmScheduler
import com.example.data.PrayerTimesCalculator
import com.example.data.WorldLanguages
import com.example.data.WorldLocations
import com.example.ui.IslamicViewModel
import com.example.ui.theme.SanctuaryBackdrop
import com.example.ui.theme.SanctuaryPalette
import com.example.ui.translation.IslamicTranslations
import com.example.util.AppSharer
import kotlinx.coroutines.launch

// Alias to shared Royal Emerald & Burnished Gold palette
private val SettingsPalette = SanctuaryPalette

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: IslamicViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val appLang by viewModel.appLanguage.collectAsState()
    val currentMethod by viewModel.calcMethod.collectAsState()
    val lat by viewModel.latitude.collectAsState()
    val lng by viewModel.longitude.collectAsState()
    val locationName by viewModel.locationName.collectAsState()
    val isAdhanPlaying by viewModel.isAdhanPlaying.collectAsState()

    val timezoneOffset by viewModel.timezoneOffset.collectAsState()
    val autoAdhanEnabled by viewModel.autoAdhanEnabled.collectAsState()
    val fajrOffset by viewModel.fajrOffset.collectAsState()
    val dhuhrOffset by viewModel.dhuhrOffset.collectAsState()
    val asrOffset by viewModel.asrOffset.collectAsState()
    val maghribOffset by viewModel.maghribOffset.collectAsState()
    val ishaOffset by viewModel.ishaOffset.collectAsState()

    val fajrEqamaWait by viewModel.fajrEqamaWait.collectAsState()
    val dhuhrEqamaWait by viewModel.dhuhrEqamaWait.collectAsState()
    val jumuahEqamaWait by viewModel.jumuahEqamaWait.collectAsState()
    val asrEqamaWait by viewModel.asrEqamaWait.collectAsState()
    val maghribEqamaWait by viewModel.maghribEqamaWait.collectAsState()
    val ishaEqamaWait by viewModel.ishaEqamaWait.collectAsState()
    val jumuahOffset by viewModel.jumuahOffset.collectAsState()
    val jumuahTime by viewModel.jumuahTime.collectAsState()
    val prayerTimes by viewModel.prayerTimes.collectAsState()
    val adhanEnabledMap by viewModel.adhanEnabledMap.collectAsState()
    val customPrayerTimes by viewModel.customPrayerTimes.collectAsState()

    val selectedMuazzinIndex by viewModel.selectedMuazzinIndex.collectAsState()
    val selectedIqamahSoundIndex by viewModel.selectedIqamahSoundIndex.collectAsState()
    val isIqamahPlaying by viewModel.isIqamahPlaying.collectAsState()
    val quranTransLang by viewModel.quranTranslationLang.collectAsState()
    val onlineAutoTranslate by viewModel.onlineAutoTranslateEnabled.collectAsState()
    val dhikrReminderEnabled by viewModel.dhikrReminderEnabled.collectAsState()
    val dhikrIntervalMinutes by viewModel.dhikrIntervalMinutes.collectAsState()
    val dhikrSelectedIds by viewModel.dhikrSelectedIds.collectAsState()

    var showPresetDialog by remember { mutableStateOf(false) }
    var showCustomDialog by remember { mutableStateOf(false) }
    var showMethodDialog by remember { mutableStateOf(false) }
    var showWorldLangDialog by remember { mutableStateOf(false) }
    var showVoiceDhikrDialog by remember { mutableStateOf(false) }

    // Clean accordion states (only expand what the user taps)
    var expandedSection by remember { mutableStateOf<String?>(null) }
    var expandedPrayer by remember { mutableStateOf<String?>(null) }

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var isSharingApk by remember { mutableStateOf(false) }

    val langDisplay = when (appLang) {
        "am" -> "አማርኛ"
        "ar" -> "العربية"
        else -> "English"
    }

    Scaffold(
        containerColor = SanctuaryPalette.DeepNight,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = IslamicTranslations.get("settings", appLang),
                        fontWeight = FontWeight.Bold,
                        fontSize = 19.sp
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("settings_back_button")
                    ) {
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
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // 1. ELEGANT OVERVIEW CARD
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
                                .padding(18.dp)
                        ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = locationName,
                                    color = Color.White,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "${currentMethod.name}  •  ${WorldLocations.formatUtcOffset(timezoneOffset)}",
                                    color = Color.White.copy(alpha = 0.8f),
                                    fontSize = 12.sp
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = Color.White.copy(alpha = 0.14f)
                            ) {
                                Text(
                                    text = langDisplay,
                                    color = Color(0xFFF6E6B4),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }

                        HorizontalDivider(color = Color.White.copy(alpha = 0.15f))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (autoAdhanEnabled) Color(0xFF7CE8A6) else Color(0xFFFFB4AB)
                                        )
                                )
                                Text(
                                    text = when {
                                        autoAdhanEnabled && appLang == "am" -> "ራስ-ሰር አዛን፡ በርቷል"
                                        autoAdhanEnabled && appLang == "ar" -> "الأذان التلقائي: مفعل"
                                        autoAdhanEnabled -> "Auto Adhan: Active"
                                        appLang == "am" -> "ራስ-ሰር አዛን፡ ጠፍቷል"
                                        appLang == "ar" -> "الأذان التلقائي: متوقف"
                                        else -> "Auto Adhan: Off"
                                    },
                                    color = Color.White.copy(alpha = 0.92f),
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                            Text(
                                text = viewModel.muazzinNames.getOrElse(selectedMuazzinIndex) { "" }
                                    .substringBefore(" ("),
                                color = Color(0xFFF6E6B4),
                                fontSize = 12.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    }
                }
            }

            // 2. GENERAL SETTINGS GROUP (Language, Location, Method & Timezone)
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionLabel(
                        text = when (appLang) {
                            "am" -> "አጠቃላይ"
                            "ar" -> "عام"
                            else -> "GENERAL"
                        }
                    )
                    SettingsGroupCard {
                        // Language row
                        val activeWorldLang = WorldLanguages.findByCode(quranTransLang)
                        SettingsRowItem(
                            icon = Icons.Default.Language,
                            title = IslamicTranslations.get("language", appLang),
                            subtitle = "$langDisplay • Quran: ${activeWorldLang.nameNative}",
                            trailingIcon = if (expandedSection == "lang") Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            onClick = {
                                expandedSection = if (expandedSection == "lang") null else "lang"
                            }
                        )
                        AnimatedVisibility(
                            visible = expandedSection == "lang",
                            enter = expandVertically() + fadeIn(),
                            exit = shrinkVertically() + fadeOut()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(SettingsPalette.SubtleTint)
                                    .padding(horizontal = 16.dp, vertical = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                CleanRadioRow(
                                    title = "አማርኛ (Amharic — Offline)",
                                    selected = appLang == "am",
                                    onClick = { viewModel.setQuranTranslationLang("am") }
                                )
                                CleanRadioRow(
                                    title = "العربية (Arabic — Offline)",
                                    selected = appLang == "ar",
                                    onClick = { viewModel.setQuranTranslationLang("ar") }
                                )
                                CleanRadioRow(
                                    title = "English (Offline)",
                                    selected = appLang == "en",
                                    onClick = { viewModel.setQuranTranslationLang("en") }
                                )
                                HorizontalDivider(color = SettingsPalette.Hairline, modifier = Modifier.padding(vertical = 6.dp))
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = if (appLang == "am") "ኦንላይን አውቶ ትርጉም" else "Online Auto-Translate",
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = SettingsPalette.TextPrimary
                                        )
                                        Text(
                                            text = if (appLang == "am") "በኦንላይን ከተተረጎመ በኋላ ኦፍላይን ይቀመጣል" else "Cached locally for offline reading",
                                            fontSize = 11.sp,
                                            color = SettingsPalette.TextSecondary
                                        )
                                    }
                                    Switch(
                                        checked = onlineAutoTranslate,
                                        onCheckedChange = { viewModel.setOnlineAutoTranslateEnabled(it) },
                                        colors = SwitchDefaults.colors(
                                            checkedThumbColor = SanctuaryPalette.TextOnGold,
                                            checkedTrackColor = SanctuaryPalette.Gold
                                        )
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Button(
                                    onClick = { showWorldLangDialog = true },
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = SanctuaryPalette.Gold,
                                        contentColor = SanctuaryPalette.TextOnGold
                                    ),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .heightIn(min = 48.dp)
                                ) {
                                    Icon(Icons.Default.Translate, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = if (appLang == "am") "ሁሉም የዓለም ቋንቋዎች (65+)" else "All World Languages (65+)",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp
                                    )
                                }
                            }
                        }

                        SectionDivider()

                        // Location row
                        SettingsRowItem(
                            icon = Icons.Default.LocationOn,
                            title = IslamicTranslations.get("location", appLang),
                            subtitle = "$locationName  (${String.format("%.2f", lat)}, ${String.format("%.2f", lng)})",
                            trailingIcon = if (expandedSection == "loc") Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            onClick = {
                                expandedSection = if (expandedSection == "loc") null else "loc"
                            }
                        )
                        AnimatedVisibility(
                            visible = expandedSection == "loc",
                            enter = expandVertically() + fadeIn(),
                            exit = shrinkVertically() + fadeOut()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(SettingsPalette.SubtleTint)
                                    .padding(14.dp),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Button(
                                    onClick = { showPresetDialog = true },
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = SanctuaryPalette.Gold,
                                        contentColor = SanctuaryPalette.TextOnGold
                                    ),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(
                                        text = IslamicTranslations.get("select_city", appLang),
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                OutlinedButton(
                                    onClick = { showCustomDialog = true },
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp),
                                    border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong),
                                    colors = ButtonDefaults.outlinedButtonColors(contentColor = SanctuaryPalette.GoldBright),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(
                                        text = when (appLang) {
                                            "am" -> "መጋጠሚያ"
                                            "ar" -> "إحداثيات"
                                            else -> "Coordinates"
                                        },
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1
                                    )
                                }
                            }
                        }

                        SectionDivider()

                        // Calculation method row
                        SettingsRowItem(
                            icon = Icons.Default.Explore,
                            title = IslamicTranslations.get("calc_method", appLang),
                            subtitle = currentMethod.name,
                            trailingIcon = Icons.Default.ChevronRight,
                            onClick = { showMethodDialog = true }
                        )

                        SectionDivider()

                        // Timezone row with clean inline stepper
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconBadge(Icons.Default.Schedule)
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = IslamicTranslations.get("timezone_offset_title", appLang),
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = SettingsPalette.TextPrimary
                                )
                                Text(
                                    text = WorldLocations.formatUtcOffset(timezoneOffset),
                                    fontSize = 12.sp,
                                    color = SettingsPalette.TextSecondary
                                )
                            }
                            CompactStepper(
                                valueText = "${if (timezoneOffset >= 0) "+" else ""}${if (timezoneOffset % 1.0 == 0.0) String.format("%.0f", timezoneOffset) else String.format("%.1f", timezoneOffset)}",
                                onDecrement = { viewModel.setTimezoneOffset((timezoneOffset - 0.5).coerceAtLeast(-12.0)) },
                                onIncrement = { viewModel.setTimezoneOffset((timezoneOffset + 0.5).coerceAtMost(14.0)) }
                            )
                        }
                    }
                }
            }

            // 3. ADHAN & IQAMAH SOUND GROUP
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionLabel(
                        text = when (appLang) {
                            "am" -> "አዛን እና ኢቃማህ ድምፅ"
                            "ar" -> "الأذان والإقامة"
                            else -> "ADHAN & ALERTS"
                        }
                    )
                    SettingsGroupCard {
                        // Auto Adhan toggle
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconBadge(Icons.Default.NotificationsActive)
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = when (appLang) {
                                        "am" -> "አዛን በራስ-ሰር አጫውት"
                                        "ar" -> "تشغيل الأذان تلقائياً"
                                        else -> "Automatic Adhan"
                                    },
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = SettingsPalette.TextPrimary
                                )
                                Text(
                                    text = when (appLang) {
                                        "am" -> "የሶላት ሰዓት ሲደርስ በሙሉ ስክሪንና በድምፅ ያሳውቃል"
                                        "ar" -> "شاشة كاملة وصوت عند كل صلاة"
                                        else -> "Full-screen alert with sound at prayer time"
                                    },
                                    fontSize = 12.sp,
                                    color = SettingsPalette.TextSecondary
                                )
                            }
                            Switch(
                                checked = autoAdhanEnabled,
                                onCheckedChange = { viewModel.setAutoAdhanEnabled(it) },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = SanctuaryPalette.TextOnGold,
                                    checkedTrackColor = SanctuaryPalette.Gold,
                                    uncheckedThumbColor = SanctuaryPalette.TextSecondary,
                                    uncheckedTrackColor = SanctuaryPalette.DeepNight,
                                    uncheckedBorderColor = SanctuaryPalette.GoldBorder
                                )
                            )
                        }

                        SectionDivider()

                        // Muazzin voice selector
                        SettingsRowItem(
                            icon = Icons.Default.RecordVoiceOver,
                            title = when (appLang) {
                                "am" -> "የሙአዚን ድምፅ"
                                "ar" -> "صوت المؤذن"
                                else -> "Muazzin Voice"
                            },
                            subtitle = viewModel.muazzinNames.getOrElse(selectedMuazzinIndex) { "" },
                            trailingIcon = if (expandedSection == "muazzin") Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            onClick = {
                                expandedSection = if (expandedSection == "muazzin") null else "muazzin"
                            }
                        )
                        AnimatedVisibility(
                            visible = expandedSection == "muazzin",
                            enter = expandVertically() + fadeIn(),
                            exit = shrinkVertically() + fadeOut()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(SettingsPalette.SubtleTint)
                                    .padding(horizontal = 16.dp, vertical = 6.dp)
                            ) {
                                viewModel.muazzinNames.forEachIndexed { idx, name ->
                                    CleanRadioRow(
                                        title = name,
                                        selected = selectedMuazzinIndex == idx,
                                        onClick = { viewModel.setSelectedMuazzinIndex(idx) }
                                    )
                                }
                            }
                        }

                        SectionDivider()

                        // Iqamah tone selector
                        SettingsRowItem(
                            icon = Icons.Default.VolumeUp,
                            title = when (appLang) {
                                "am" -> "የኢቃማህ ማንቂያ ድምፅ"
                                "ar" -> "نغمة الإقامة"
                                else -> "Iqamah Tone"
                            },
                            subtitle = viewModel.iqamahSoundNames.getOrElse(selectedIqamahSoundIndex) { "" },
                            trailingIcon = if (expandedSection == "iqamah") Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            onClick = {
                                expandedSection = if (expandedSection == "iqamah") null else "iqamah"
                            }
                        )
                        AnimatedVisibility(
                            visible = expandedSection == "iqamah",
                            enter = expandVertically() + fadeIn(),
                            exit = shrinkVertically() + fadeOut()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(SettingsPalette.SubtleTint)
                                    .padding(horizontal = 16.dp, vertical = 8.dp)
                            ) {
                                viewModel.iqamahSoundNames.forEachIndexed { idx, name ->
                                    CleanRadioRow(
                                        title = name,
                                        selected = selectedIqamahSoundIndex == idx,
                                        onClick = { viewModel.setSelectedIqamahSoundIndex(idx) }
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                OutlinedButton(
                                    onClick = { viewModel.toggleIqamahPlay() },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .heightIn(min = 48.dp),
                                    border = BorderStroke(1.dp, SettingsPalette.Primary),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(
                                        imageVector = if (isIqamahPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                                        contentDescription = null,
                                        tint = SettingsPalette.Primary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (isIqamahPlaying) {
                                            when (appLang) {
                                                "am" -> "ድምፅ አቁም"
                                                "ar" -> "إيقاف"
                                                else -> "Stop Tone"
                                            }
                                        } else {
                                            when (appLang) {
                                                "am" -> "ድምፅ ፈትሽ"
                                                "ar" -> "تجربة النغمة"
                                                else -> "Test Tone"
                                            }
                                        },
                                        color = SettingsPalette.Primary,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }

                        SectionDivider()

                        // Test actions row (Voice & Full-screen Alarm)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = { viewModel.toggleAdhanPlay() },
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp),
                                border = BorderStroke(1.dp, SettingsPalette.Primary),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(
                                    imageVector = if (isAdhanPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                                    contentDescription = null,
                                    tint = SettingsPalette.Primary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = if (isAdhanPlaying) {
                                        if (appLang == "am") "አቁም" else "Stop"
                                    } else {
                                        when (appLang) {
                                            "am" -> "ድምፅ ፈትሽ"
                                            "ar" -> "تجربة الصوت"
                                            else -> "Test Voice"
                                        }
                                    },
                                    color = SettingsPalette.Primary,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1
                                )
                            }

                            Button(
                                onClick = {
                                    val testIntent = Intent(context, AdhanAlarmReceiver::class.java).apply {
                                        putExtra(AdhanAlarmScheduler.EXTRA_PRAYER_NAME, "Fajr")
                                        putExtra(AdhanAlarmScheduler.EXTRA_IS_IQAMAH, false)
                                        putExtra(AdhanAlarmScheduler.EXTRA_IS_TEST, true)
                                    }
                                    context.sendBroadcast(testIntent)
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("test_fullscreen_adhan_button"),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = SanctuaryPalette.Gold,
                                    contentColor = SanctuaryPalette.TextOnGold
                                ),
                                shape = RoundedCornerShape(12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AlarmOn,
                                    contentDescription = null,
                                    tint = SanctuaryPalette.TextOnGold,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = when (appLang) {
                                        "am" -> "ስክሪን ፈትሽ"
                                        "ar" -> "تجربة الشاشة"
                                        else -> "Test Alarm"
                                    },
                                    color = SanctuaryPalette.TextOnGold,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1
                                )
                            }
                        }

                        SectionDivider()

                        // Periodic Voice Dhikr Reminder (40 authentic Dhikr)
                        val activeDhikrCount = if (dhikrSelectedIds.isEmpty()) com.example.data.DhikrLibrary.allDhikr.size else dhikrSelectedIds.size
                        SettingsRowItem(
                            icon = Icons.Default.RecordVoiceOver,
                            title = when (appLang) {
                                "am" -> "በድምፅ ዚክር ማስታወሻ (40 ዚክር)"
                                "ar" -> "تذكير الذكر بالصوت (40 ذكر)"
                                else -> "Voice Dhikr Reminder (40)"
                            },
                            subtitle = when {
                                dhikrReminderEnabled && appLang == "am" -> "የሰው ድምፅ • በየ $dhikrIntervalMinutes ደቂቃ ($activeDhikrCount ዚክሮች)"
                                dhikrReminderEnabled && appLang == "ar" -> "صوت بشري • كل $dhikrIntervalMinutes دقيقة ($activeDhikrCount)"
                                dhikrReminderEnabled -> "Human voice • Every $dhikrIntervalMinutes min ($activeDhikrCount Azkar)"
                                appLang == "am" -> "ጠፍቷል • 40 ትክክለኛ የሰው ድምፅ ዚክሮች (ኦፍላይን)"
                                else -> "Off • 40 real human-voice Azkar (Offline)"
                            },
                            trailingIcon = Icons.Default.ChevronRight,
                            onClick = { showVoiceDhikrDialog = true }
                        )

                        // Live multi-day Adhan & Iqamah alarm status + Android reliability checks
                        val lifecycleOwner = androidx.lifecycle.compose.LocalLifecycleOwner.current
                        var statusTick by remember { mutableIntStateOf(0) }
                        DisposableEffect(lifecycleOwner) {
                            val observer = androidx.lifecycle.LifecycleEventObserver { _, event ->
                                if (event == androidx.lifecycle.Lifecycle.Event.ON_RESUME) {
                                    statusTick++
                                }
                            }
                            lifecycleOwner.lifecycle.addObserver(observer)
                            onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
                        }
                        val alarmStatus = remember(
                            statusTick,
                            autoAdhanEnabled,
                            adhanEnabledMap,
                            fajrEqamaWait,
                            dhuhrEqamaWait,
                            asrEqamaWait,
                            maghribEqamaWait,
                            ishaEqamaWait,
                            jumuahEqamaWait
                        ) {
                            AdhanAlarmScheduler.getScheduledStatus(context)
                        }

                        if (alarmStatus.autoAdhanEnabled) {
                            SectionDivider()
                            val statusColor = if (alarmStatus.exactAlarmGranted && alarmStatus.armedAdhanCount > 0) {
                                Color(0xFF34D399)
                            } else {
                                SettingsPalette.Warning
                            }
                            val nextText = if (alarmStatus.nextAlarmTimeMs != null && !alarmStatus.nextAlarmPrayer.isNullOrBlank()) {
                                val fmt = java.text.SimpleDateFormat("EEE hh:mm a", java.util.Locale.US)
                                val kindLabel = when {
                                    alarmStatus.nextAlarmIsIqamah && appLang == "am" -> "ኢቃማ"
                                    alarmStatus.nextAlarmIsIqamah -> "Iqamah"
                                    appLang == "am" -> "አዛን"
                                    else -> "Adhan"
                                }
                                "$kindLabel: ${alarmStatus.nextAlarmPrayer} (${fmt.format(java.util.Date(alarmStatus.nextAlarmTimeMs))})"
                            } else {
                                ""
                            }
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AlarmOn,
                                    contentDescription = null,
                                    tint = statusColor,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = when (appLang) {
                                            "am" -> "የተዘጋጁ: ${alarmStatus.enabledDailyCount}/5 ሶላቶች • በሳምንት 7 ቀን ቀጣይነት ያለው (${alarmStatus.armedAdhanCount} አዛን • ${alarmStatus.armedIqamahCount} ኢቃማ)"
                                            "ar" -> "جاهز: ${alarmStatus.enabledDailyCount}/5 صلوات • 7 أيام متجددة تلقائياً (${alarmStatus.armedAdhanCount} أذان • ${alarmStatus.armedIqamahCount} إقامة)"
                                            else -> "Armed: ${alarmStatus.enabledDailyCount}/5 prayers • Full 7-day auto-rolling week (${alarmStatus.armedAdhanCount} Adhan • ${alarmStatus.armedIqamahCount} Iqamah)"
                                        },
                                        color = statusColor,
                                        fontSize = 12.5.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    if (nextText.isNotBlank()) {
                                        Text(
                                            text = if (appLang == "am") "ቀጣይ ማንቂያ • $nextText" else "Next alert • $nextText",
                                            color = SettingsPalette.TextSecondary,
                                            fontSize = 11.5.sp
                                        )
                                    }
                                }
                            }
                        }

                        // Exact Alarm permission prompt on Android 12+
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && !alarmStatus.exactAlarmGranted) {
                            SectionDivider()
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        try {
                                            val intent = Intent(
                                                Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM
                                            ).apply {
                                                data = Uri.parse("package:${context.packageName}")
                                            }
                                            context.startActivity(intent)
                                        } catch (_: Exception) {
                                        }
                                    }
                                    .padding(horizontal = 16.dp, vertical = 12.dp)
                                    .testTag("enable_exact_alarm_row"),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Warning,
                                    contentDescription = null,
                                    tint = SettingsPalette.Warning,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = when (appLang) {
                                        "am" -> "ትክክለኛ ሰዓት አዛን ፍቃድ አብራ (Exact Alarm)"
                                        "ar" -> "تفعيل إذن المنبه الدقيق للأذان"
                                        else -> "Enable Exact Alarm permission"
                                    },
                                    color = SettingsPalette.Warning,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.weight(1f)
                                )
                                Icon(
                                    imageVector = Icons.Default.ChevronRight,
                                    contentDescription = null,
                                    tint = SettingsPalette.Warning
                                )
                            }
                        }

                        // Battery optimization prompt (Play-Policy-safe standard Settings intent)
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !alarmStatus.batteryUnrestricted) {
                            SectionDivider()
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        try {
                                            context.startActivity(
                                                Intent(Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS)
                                            )
                                        } catch (_: Exception) {
                                            try {
                                                context.startActivity(
                                                    Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                                                        data = Uri.parse("package:${context.packageName}")
                                                    }
                                                )
                                            } catch (_: Exception) {
                                            }
                                        }
                                    }
                                    .padding(horizontal = 16.dp, vertical = 12.dp)
                                    .testTag("battery_optimization_row"),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.BatteryAlert,
                                    contentDescription = null,
                                    tint = SettingsPalette.Warning,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = when (appLang) {
                                            "am" -> "ባትሪ ቆጣቢ አዛንን እንዳያቆመው አስተካክል"
                                            "ar" -> "إلغاء تقييد البطارية لضمان عمل الأذان"
                                            else -> "Allow Unrestricted Battery for Adhan"
                                        },
                                        color = SettingsPalette.Warning,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = when (appLang) {
                                            "am" -> "ነገም ሁሉም አዛኖች በሰዓቱ እንዲደውሉ አፑን Unrestricted ያድርጉት"
                                            "ar" -> "اختر «غير مقيد» ليعمل الأذان يومياً بدون توقف"
                                            else -> "Prevents phone sleep from skipping tomorrow's Adhan"
                                        },
                                        color = SettingsPalette.TextSecondary,
                                        fontSize = 11.5.sp
                                    )
                                }
                                Icon(
                                    imageVector = Icons.Default.ChevronRight,
                                    contentDescription = null,
                                    tint = SettingsPalette.Warning
                                )
                            }
                        }

                        // Full-screen intent permission prompt on Android 14+
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE && !alarmStatus.fullScreenIntentAllowed) {
                            SectionDivider()
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        try {
                                            val intent = Intent(
                                                Settings.ACTION_MANAGE_APP_USE_FULL_SCREEN_INTENT
                                            ).apply {
                                                data = Uri.parse("package:${context.packageName}")
                                            }
                                            context.startActivity(intent)
                                        } catch (_: Exception) {
                                        }
                                    }
                                    .padding(horizontal = 16.dp, vertical = 12.dp)
                                    .testTag("full_screen_intent_row"),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.NotificationsActive,
                                    contentDescription = null,
                                    tint = SettingsPalette.Warning,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = when (appLang) {
                                        "am" -> "የሙሉ ስክሪን አዛን ማሳያ ፍቃድ አብራ"
                                        "ar" -> "تفعيل عرض الأذان على كامل الشاشة"
                                        else -> "Enable Full-Screen Adhan Alert"
                                    },
                                    color = SettingsPalette.Warning,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.weight(1f)
                                )
                                Icon(
                                    imageVector = Icons.Default.ChevronRight,
                                    contentDescription = null,
                                    tint = SettingsPalette.Warning
                                )
                            }
                        }
                    }
                }
            }

            // 4. PER-PRAYER ADHAN, JUMU'AH, CUSTOM TIME & IQAMAH (ONE CLEAN UNIFIED CARD!)
            item {
                val pTimes = prayerTimes ?: PrayerTimesCalculator.PrayerTimes(
                    fajr = "05:21", sunrise = "06:36", dhuhr = "12:24",
                    asr = "15:43", maghrib = "18:12", isha = "19:23"
                )
                val prayers = listOf(
                    PrayerAdjustItem("Fajr", IslamicTranslations.get("fajr", appLang), "ፈጅር / الفجر", pTimes.fajr, fajrOffset, fajrEqamaWait, Icons.Default.WbTwilight),
                    PrayerAdjustItem("Dhuhr", IslamicTranslations.get("dhuhr", appLang), "ዙህር / الظهر", pTimes.dhuhr, dhuhrOffset, dhuhrEqamaWait, Icons.Default.WbSunny),
                    PrayerAdjustItem(
                        "Jumuah",
                        when (appLang) {
                            "am" -> "ጁምዓ (ዓርብ)"
                            "ar" -> "الجمعة"
                            else -> "Jumu'ah (Friday)"
                        },
                        "ጁምዓ / الجمعة",
                        jumuahTime,
                        jumuahOffset,
                        jumuahEqamaWait,
                        Icons.Default.Mosque
                    ),
                    PrayerAdjustItem("Asr", IslamicTranslations.get("asr", appLang), "ዐስር / العصر", pTimes.asr, asrOffset, asrEqamaWait, Icons.Default.LightMode),
                    PrayerAdjustItem("Maghrib", IslamicTranslations.get("maghrib", appLang), "መግሪብ / المغرب", pTimes.maghrib, maghribOffset, maghribEqamaWait, Icons.Default.NightsStay),
                    PrayerAdjustItem("Isha", IslamicTranslations.get("isha", appLang), "ዒሻእ / العشاء", pTimes.isha, ishaOffset, ishaEqamaWait, Icons.Default.Bedtime)
                )

                val enabledCount = prayers.count { adhanEnabledMap[it.key] != false }

                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        SectionLabel(
                            text = when (appLang) {
                                "am" -> "የአዛን ምርጫ፣ ጁምዓ እና ሰዓት"
                                "ar" -> "تخصيص الأذان والجمعة"
                                else -> "ADHAN, JUMU'AH & CUSTOM TIME"
                            }
                        )
                        Text(
                            text = "$enabledCount/${prayers.size}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = SanctuaryPalette.GoldSoft,
                            modifier = Modifier.padding(end = 6.dp)
                        )
                    }
                    SettingsGroupCard {
                        // Quick All On / All Off helper bar
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(SettingsPalette.SubtleTint)
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = when (appLang) {
                                    "am" -> "የፈለጉትን ብቻ ይምረጡ"
                                    "ar" -> "اختر الصلوات"
                                    else -> "Choose which ring:"
                                },
                                fontSize = 11.5.sp,
                                color = SettingsPalette.TextSecondary,
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedButton(
                                onClick = { viewModel.setAllPrayersAdhanEnabled(true) },
                                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong),
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("adhan_all_on_button")
                            ) {
                                Text(
                                    text = if (appLang == "am") "ሁሉም" else "All On",
                                    fontSize = 11.5.sp,
                                    color = SanctuaryPalette.GoldBright,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            OutlinedButton(
                                onClick = { viewModel.setAllPrayersAdhanEnabled(false) },
                                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder),
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("adhan_all_off_button")
                            ) {
                                Text(
                                    text = if (appLang == "am") "ሁሉን ዝጋ" else "Mute All",
                                    fontSize = 11.5.sp,
                                    color = SettingsPalette.TextSecondary
                                )
                            }
                        }
                        SectionDivider()

                        prayers.forEachIndexed { index, item ->
                            val isOpen = expandedPrayer == item.key
                            val isAdhanOn = adhanEnabledMap[item.key] != false
                            val hasCustomTime = !customPrayerTimes[item.key].isNullOrBlank()
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        expandedPrayer = if (isOpen) null else item.key
                                    }
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                IconBadge(
                                    item.icon,
                                    tint = if (isAdhanOn) SanctuaryPalette.GoldBright else SanctuaryPalette.TextSecondary.copy(alpha = 0.6f)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = item.displayName,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = if (isAdhanOn) SettingsPalette.TextPrimary else SettingsPalette.TextSecondary
                                        )
                                        if (hasCustomTime) {
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = SanctuaryPalette.Gold.copy(alpha = 0.22f)
                                            ) {
                                                Text(
                                                    text = if (appLang == "am") "ብጁ" else "Custom",
                                                    fontSize = 9.5.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = SanctuaryPalette.GoldBright,
                                                    modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                                )
                                            }
                                        }
                                    }
                                    Text(
                                        text = "${item.effectiveTime}  •  " + (if (appLang == "am") "ኢቃማ ${item.iqamah}ደ" else "Iqamah ${item.iqamah}m"),
                                        fontSize = 12.sp,
                                        fontFamily = FontFamily.Monospace,
                                        color = if (hasCustomTime) SanctuaryPalette.GoldSoft else SettingsPalette.TextSecondary
                                    )
                                }
                                Switch(
                                    checked = isAdhanOn,
                                    onCheckedChange = { viewModel.setPrayerAdhanEnabled(item.key, it) },
                                    modifier = Modifier.testTag("adhan_switch_${item.key.lowercase()}"),
                                    colors = SwitchDefaults.colors(
                                        checkedThumbColor = SanctuaryPalette.TextOnGold,
                                        checkedTrackColor = SanctuaryPalette.Gold,
                                        uncheckedThumbColor = SanctuaryPalette.TextSecondary,
                                        uncheckedTrackColor = SanctuaryPalette.DeepNight,
                                        uncheckedBorderColor = SanctuaryPalette.GoldBorder
                                    )
                                )
                                Icon(
                                    imageVector = if (isOpen) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = if (isOpen) "Collapse" else "Expand",
                                    tint = SettingsPalette.TextSecondary,
                                    modifier = Modifier
                                        .padding(start = 2.dp)
                                        .size(20.dp)
                                )
                            }

                            AnimatedVisibility(
                                visible = isOpen,
                                enter = expandVertically() + fadeIn(),
                                exit = shrinkVertically() + fadeOut()
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(SettingsPalette.SubtleTint)
                                        .padding(horizontal = 16.dp, vertical = 12.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    // 1-tap "Only this prayer" shortcut (e.g., Only Asr / Only Fajr)
                                    OutlinedButton(
                                        onClick = { viewModel.setOnlyPrayerAdhanEnabled(item.key) },
                                        border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong),
                                        shape = RoundedCornerShape(12.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .heightIn(min = 48.dp)
                                            .testTag("adhan_only_${item.key.lowercase()}_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.NotificationsActive,
                                            contentDescription = null,
                                            tint = SanctuaryPalette.GoldBright,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = when (appLang) {
                                                "am" -> "${item.displayName} ብቻ አዛን እንዲል ምረጥ"
                                                "ar" -> "الأذان لـ ${item.displayName} فقط"
                                                else -> "Ring Adhan for ${item.displayName} Only"
                                            },
                                            fontSize = 12.5.sp,
                                            color = SanctuaryPalette.GoldBright,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }

                                    // Custom Exact Adhan Time Picker row
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Button(
                                            onClick = {
                                                val parts = item.effectiveTime.split(":")
                                                val initH = parts.getOrNull(0)?.toIntOrNull() ?: 12
                                                val initM = parts.getOrNull(1)?.toIntOrNull() ?: 0
                                                android.app.TimePickerDialog(
                                                    context,
                                                    { _, h, m ->
                                                        val formatted = String.format(java.util.Locale.US, "%02d:%02d", h, m)
                                                        viewModel.setCustomPrayerTime(item.key, formatted)
                                                    },
                                                    initH,
                                                    initM,
                                                    false
                                                ).show()
                                            },
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = SanctuaryPalette.Gold,
                                                contentColor = SanctuaryPalette.TextOnGold
                                            ),
                                            shape = RoundedCornerShape(12.dp),
                                            modifier = Modifier
                                                .weight(1f)
                                                .heightIn(min = 48.dp)
                                                .testTag("pick_time_${item.key.lowercase()}_button")
                                        ) {
                                            Icon(Icons.Default.Schedule, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = if (appLang == "am") "ሰዓት ምረጥ (${item.effectiveTime})" else "Pick Time (${item.effectiveTime})",
                                                fontSize = 12.5.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        if (hasCustomTime) {
                                            OutlinedButton(
                                                onClick = { viewModel.setCustomPrayerTime(item.key, "") },
                                                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong),
                                                shape = RoundedCornerShape(12.dp),
                                                modifier = Modifier.heightIn(min = 48.dp)
                                            ) {
                                                Text(
                                                    text = if (appLang == "am") "አውቶ" else "Auto",
                                                    fontSize = 12.sp,
                                                    color = SanctuaryPalette.GoldBright
                                                )
                                            }
                                        }
                                    }

                                    if (!hasCustomTime) {
                                        HorizontalDivider(color = SettingsPalette.Hairline)
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween
                                        ) {
                                            Column {
                                                Text(
                                                    text = when (appLang) {
                                                        "am" -> "የአዛን ሰዓት ማስተካከያ"
                                                        "ar" -> "تعديل وقت الأذان"
                                                        else -> "Adhan Offset"
                                                    },
                                                    fontSize = 13.sp,
                                                    fontWeight = FontWeight.Medium,
                                                    color = SettingsPalette.TextPrimary
                                                )
                                                Text(
                                                    text = when (appLang) {
                                                        "am" -> "በደቂቃ"
                                                        "ar" -> "بالدقائق"
                                                        else -> "Minutes shift"
                                                    },
                                                    fontSize = 11.sp,
                                                    color = SettingsPalette.TextSecondary
                                                )
                                            }
                                            CompactStepper(
                                                valueText = "${if (item.offset >= 0) "+" else ""}${item.offset}m",
                                                onDecrement = { viewModel.setPrayerOffset(item.key, item.offset - 1) },
                                                onIncrement = { viewModel.setPrayerOffset(item.key, item.offset + 1) }
                                            )
                                        }
                                    }

                                    HorizontalDivider(color = SettingsPalette.Hairline)

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Column {
                                            Text(
                                                text = when (appLang) {
                                                    "am" -> "የኢቃማህ መጠባበቂያ"
                                                    "ar" -> "انتظار الإقامة"
                                                    else -> "Iqamah Wait"
                                                },
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.Medium,
                                                color = SettingsPalette.TextPrimary
                                            )
                                            Text(
                                                text = when (appLang) {
                                                    "am" -> "ከአዛን በኋላ (ደቂቃ)"
                                                    "ar" -> "بعد الأذان (دقائق)"
                                                    else -> "Minutes after Adhan"
                                                },
                                                fontSize = 11.sp,
                                                color = SettingsPalette.TextSecondary
                                            )
                                        }
                                        CompactStepper(
                                            valueText = "${item.iqamah}m",
                                            onDecrement = { viewModel.setEqamaWait(item.key, (item.iqamah - 1).coerceAtLeast(0)) },
                                            onIncrement = { viewModel.setEqamaWait(item.key, (item.iqamah + 1).coerceAtMost(60)) }
                                        )
                                    }
                                }
                            }

                            if (index < prayers.lastIndex) {
                                SectionDivider()
                            }
                        }
                    }
                }
            }

            // 5. SHARE APP (APK) GROUP
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionLabel(
                        text = when (appLang) {
                            "am" -> "አፑን አጋራ"
                            "ar" -> "المشاركة"
                            else -> "SHARE"
                        }
                    )
                    SettingsGroupCard {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    if (!isSharingApk) {
                                        isSharingApk = true
                                        coroutineScope.launch {
                                            AppSharer.shareAppApk(context, appLang)
                                            isSharingApk = false
                                        }
                                    }
                                }
                                .padding(16.dp)
                                .testTag("share_app_settings_button"),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconBadge(Icons.Default.Share, tint = SettingsPalette.Gold)
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = when (appLang) {
                                        "am" -> "አፑን ለሌሎች አጋራ (APK)"
                                        "ar" -> "مشاركة التطبيق (APK)"
                                        else -> "Share App (APK)"
                                    },
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = SettingsPalette.TextPrimary
                                )
                                Text(
                                    text = when (appLang) {
                                        "am" -> "በቴሌግራም፣ ዋትስአፕ ወይም ብሉቱዝ በቀጥታ ይላኩ"
                                        "ar" -> "أرسل التطبيق عبر تيليجرام أو واتساب أو البلوتوث"
                                        else -> "Send via Telegram, WhatsApp, or Bluetooth"
                                    },
                                    fontSize = 12.sp,
                                    color = SettingsPalette.TextSecondary
                                )
                            }
                            if (isSharingApk) {
                                CircularProgressIndicator(
                                    color = SettingsPalette.Primary,
                                    strokeWidth = 2.dp,
                                    modifier = Modifier.size(20.dp)
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Default.ChevronRight,
                                    contentDescription = "Share App",
                                    tint = SettingsPalette.TextSecondary
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
        }
    }

    // DIALOG: WORLDWIDE CITIES & COUNTRIES PICKER (Auto Timezone + Auto Method)
    if (showPresetDialog) {
        WorldLocationPickerDialog(
            appLang = appLang,
            currentLocationName = locationName,
            onSelect = { loc ->
                viewModel.selectWorldLocation(loc)
                showPresetDialog = false
            },
            onDismiss = { showPresetDialog = false }
        )
    }

    // DIALOG: CUSTOM COORDINATES ENTRY
    if (showCustomDialog) {
        var label by remember { mutableStateOf(locationName) }
        var latitudeInput by remember { mutableStateOf(lat.toString()) }
        var longitudeInput by remember { mutableStateOf(lng.toString()) }

        AlertDialog(
            onDismissRequest = { showCustomDialog = false },
            containerColor = SanctuaryPalette.Surface,
            title = {
                Text(
                    text = IslamicTranslations.get("custom_location", appLang),
                    fontWeight = FontWeight.Bold,
                    color = SanctuaryPalette.GoldBright
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = label,
                        onValueChange = { label = it },
                        label = { Text("City / Location") },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = SanctuaryPalette.TextPrimary,
                            unfocusedTextColor = SanctuaryPalette.TextPrimary,
                            focusedBorderColor = SanctuaryPalette.Gold,
                            unfocusedBorderColor = SanctuaryPalette.GoldBorder,
                            focusedLabelColor = SanctuaryPalette.GoldBright,
                            unfocusedLabelColor = SanctuaryPalette.TextSecondary
                        )
                    )
                    OutlinedTextField(
                        value = latitudeInput,
                        onValueChange = { latitudeInput = it },
                        label = { Text("Latitude") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = SanctuaryPalette.TextPrimary,
                            unfocusedTextColor = SanctuaryPalette.TextPrimary,
                            focusedBorderColor = SanctuaryPalette.Gold,
                            unfocusedBorderColor = SanctuaryPalette.GoldBorder,
                            focusedLabelColor = SanctuaryPalette.GoldBright,
                            unfocusedLabelColor = SanctuaryPalette.TextSecondary
                        )
                    )
                    OutlinedTextField(
                        value = longitudeInput,
                        onValueChange = { longitudeInput = it },
                        label = { Text("Longitude") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = SanctuaryPalette.TextPrimary,
                            unfocusedTextColor = SanctuaryPalette.TextPrimary,
                            focusedBorderColor = SanctuaryPalette.Gold,
                            unfocusedBorderColor = SanctuaryPalette.GoldBorder,
                            focusedLabelColor = SanctuaryPalette.GoldBright,
                            unfocusedLabelColor = SanctuaryPalette.TextSecondary
                        )
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val inputLat = latitudeInput.toDoubleOrNull() ?: 9.0192
                        val inputLng = longitudeInput.toDoubleOrNull() ?: 38.7468
                        viewModel.setLocation(label, inputLat, inputLng)
                        showCustomDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SanctuaryPalette.Gold,
                        contentColor = SanctuaryPalette.TextOnGold
                    )
                ) {
                    Text(if (appLang == "am") "አስቀምጥ" else "Save", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showCustomDialog = false }) {
                    Text(
                        text = if (appLang == "am") "ሰርዝ" else "Cancel",
                        color = SanctuaryPalette.TextSecondary
                    )
                }
            }
        )
    }

    // DIALOG: CHOOSE CALCULATION METHOD
    if (showMethodDialog) {
        val methods = PrayerTimesCalculator.CalculationMethod.entries
        AlertDialog(
            onDismissRequest = { showMethodDialog = false },
            containerColor = SanctuaryPalette.Surface,
            title = {
                Text(
                    text = IslamicTranslations.get("calc_method", appLang),
                    fontWeight = FontWeight.Bold,
                    color = SettingsPalette.TextPrimary
                )
            },
            text = {
                LazyColumn {
                    items(methods) { m ->
                        CleanRadioRow(
                            title = m.name,
                            selected = currentMethod == m,
                            onClick = {
                                viewModel.setCalculationMethod(m)
                                showMethodDialog = false
                            }
                        )
                        HorizontalDivider(color = SettingsPalette.Hairline)
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showMethodDialog = false }) {
                    Text(
                        text = if (appLang == "am") "ዝጋ" else "Close",
                        color = SettingsPalette.Primary,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        )
    }

    if (showWorldLangDialog) {
        WorldLanguagePickerDialog(
            selectedCode = quranTransLang,
            onlineEnabled = onlineAutoTranslate,
            onToggleOnline = { viewModel.setOnlineAutoTranslateEnabled(it) },
            onSelect = { lang ->
                viewModel.setQuranTranslationLang(lang.code)
                showWorldLangDialog = false
            },
            onDismiss = { showWorldLangDialog = false }
        )
    }

    if (showVoiceDhikrDialog) {
        DhikrReminderDialog(
            viewModel = viewModel,
            onDismiss = { showVoiceDhikrDialog = false }
        )
    }
}

private data class PrayerAdjustItem(
    val key: String,
    val displayName: String,
    val subLabel: String,
    val effectiveTime: String,
    val offset: Int,
    val iqamah: Int,
    val icon: ImageVector
)

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        fontSize = 12.sp,
        fontWeight = FontWeight.Bold,
        color = SanctuaryPalette.GoldBright,
        letterSpacing = 1.sp,
        modifier = Modifier.padding(start = 6.dp)
    )
}

@Composable
private fun SettingsGroupCard(content: @Composable ColumnScope.() -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = SanctuaryPalette.Surface,
        border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder),
        tonalElevation = 0.dp
    ) {
        Column(modifier = Modifier.fillMaxWidth(), content = content)
    }
}

@Composable
private fun SectionDivider() {
    HorizontalDivider(
        color = SanctuaryPalette.Hairline,
        thickness = 1.dp,
        modifier = Modifier.padding(start = 66.dp, end = 16.dp)
    )
}

@Composable
private fun IconBadge(icon: ImageVector, tint: Color = SanctuaryPalette.GoldBright) {
    val iconRes: Int? = when (icon) {
        Icons.Default.Language, Icons.Default.Translate -> R.drawable.ic_menu_translation
        Icons.Default.LocationOn -> R.drawable.ic_set_location
        Icons.Default.Explore -> R.drawable.ic_menu_qibla
        Icons.Default.Schedule, Icons.Default.AlarmOn -> R.drawable.ic_set_clock
        Icons.Default.NotificationsActive, Icons.Default.VolumeUp -> R.drawable.ic_set_adhan
        Icons.Default.RecordVoiceOver -> R.drawable.ic_menu_quran_audio
        Icons.Default.Mosque -> R.drawable.ic_menu_prayers
        Icons.Default.Share -> R.drawable.ic_set_share
        Icons.Default.Settings -> R.drawable.ic_menu_settings
        else -> null
    }
    if (iconRes != null) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .border(
                    width = 1.dp,
                    color = SanctuaryPalette.GoldBright.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(12.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            AsyncImage(
                model = iconRes,
                contentDescription = null,
                placeholder = if (LocalInspectionMode.current) painterResource(iconRes) else null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(12.dp))
            )
        }
    } else {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(SanctuaryPalette.GoldSubtleBg),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun SettingsRowItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    trailingIcon: ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .heightIn(min = 66.dp)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconBadge(icon)
        Spacer(modifier = Modifier.width(14.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = SanctuaryPalette.TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (subtitle.isNotBlank()) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = SanctuaryPalette.TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        Spacer(modifier = Modifier.width(8.dp))
        Icon(
            imageVector = trailingIcon,
            contentDescription = null,
            tint = SanctuaryPalette.Gold.copy(alpha = 0.8f),
            modifier = Modifier.size(20.dp)
        )
    }
}

@Composable
private fun CleanRadioRow(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .heightIn(min = 48.dp)
            .padding(horizontal = 6.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            fontSize = 14.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
            color = if (selected) SanctuaryPalette.GoldBright else SanctuaryPalette.TextPrimary
        )
        RadioButton(
            selected = selected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = SanctuaryPalette.Gold,
                unselectedColor = SanctuaryPalette.TextSecondary
            )
        )
    }
}

@Composable
private fun CompactStepper(
    valueText: String,
    onDecrement: () -> Unit,
    onIncrement: () -> Unit
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .background(SanctuaryPalette.DeepNight)
            .padding(horizontal = 2.dp)
    ) {
        IconButton(onClick = onDecrement) {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(CircleShape)
                    .background(SanctuaryPalette.GoldSubtleBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Remove,
                    contentDescription = "Decrease",
                    tint = SanctuaryPalette.GoldBright,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
        Text(
            text = valueText,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = SanctuaryPalette.GoldSoft,
            fontFamily = FontFamily.Monospace,
            modifier = Modifier.widthIn(min = 42.dp),
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
        IconButton(onClick = onIncrement) {
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(CircleShape)
                    .background(SanctuaryPalette.GoldSubtleBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Increase",
                    tint = SanctuaryPalette.GoldBright,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}
