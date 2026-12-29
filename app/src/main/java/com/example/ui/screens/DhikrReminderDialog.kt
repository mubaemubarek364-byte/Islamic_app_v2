package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.alarm.DhikrReminderScheduler
import com.example.data.DhikrItem
import com.example.data.DhikrLibrary
import com.example.ui.IslamicViewModel
import com.example.ui.theme.QuranArabicFontFamily
import com.example.ui.theme.SanctuaryPalette

@Composable
fun DhikrReminderDialog(
    viewModel: IslamicViewModel,
    onDismiss: () -> Unit
) {
    val appLang by viewModel.appLanguage.collectAsState()
    val enabled by viewModel.dhikrReminderEnabled.collectAsState()
    val intervalMinutes by viewModel.dhikrIntervalMinutes.collectAsState()
    val voiceLang by viewModel.dhikrVoiceLang.collectAsState()
    val repeatCount by viewModel.dhikrRepeatCount.collectAsState()
    val activeHoursOnly by viewModel.dhikrActiveHoursOnly.collectAsState()
    val randomOrder by viewModel.dhikrRandomOrder.collectAsState()
    val selectedIds by viewModel.dhikrSelectedIds.collectAsState()

    var activeTab by remember { mutableIntStateOf(0) } // 0 = Schedule & Voice, 1 = 40 Dhikr Library
    var selectedCategory by remember { mutableStateOf("All") }
    var searchQuery by remember { mutableStateOf("") }

    val activeCount = if (selectedIds.isEmpty()) DhikrLibrary.allDhikr.size else selectedIds.size

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.9f)
                .padding(horizontal = 12.dp, vertical = 16.dp),
            shape = RoundedCornerShape(24.dp),
            color = SanctuaryPalette.DeepNight,
            border = BorderStroke(1.2.dp, SanctuaryPalette.GoldBorderStrong)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Header
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(SanctuaryPalette.EmeraldMid)
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = when (appLang) {
                                "am" -> "በድምፅ ዚክር ማስታወሻ"
                                "ar" -> "تذكير الذكر بالصوت"
                                else -> "Voice Dhikr Reminder"
                            },
                            color = SanctuaryPalette.GoldBright,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = when (appLang) {
                                "am" -> if (enabled) "ትክክለኛ የሰው ድምፅ • በየ $intervalMinutes ደቂቃ ($activeCount)" else "ትክክለኛ የሰው ድምፅ (ኦፍላይን) • 40 ዚክሮች"
                                "ar" -> if (enabled) "صوت بشري حقيقي • كل $intervalMinutes دقيقة ($activeCount)" else "صوت بشري بدون إنترنت • 40 ذكر"
                                else -> if (enabled) "Real human voice • Every $intervalMinutes min ($activeCount)" else "Real human voice (Offline) • 40 Azkar"
                            },
                            color = SanctuaryPalette.TextSecondary,
                            fontSize = 11.5.sp
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = SanctuaryPalette.GoldBright
                        )
                    }
                }

                // 2 Tabs: Schedule | 40 Dhikr
                TabRow(
                    selectedTabIndex = activeTab,
                    containerColor = SanctuaryPalette.Surface,
                    contentColor = SanctuaryPalette.GoldBright
                ) {
                    Tab(
                        selected = activeTab == 0,
                        onClick = { activeTab = 0 },
                        text = {
                            Text(
                                text = when (appLang) {
                                    "am" -> "ሰዓትና ድምፅ"
                                    "ar" -> "الوقت والصوت"
                                    else -> "Schedule & Voice"
                                },
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    )
                    Tab(
                        selected = activeTab == 1,
                        onClick = { activeTab = 1 },
                        text = {
                            Text(
                                text = when (appLang) {
                                    "am" -> "ዚክሮች (${DhikrLibrary.allDhikr.size})"
                                    "ar" -> "الأذكار (${DhikrLibrary.allDhikr.size})"
                                    else -> "40 Dhikr ($activeCount)"
                                },
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    )
                }

                if (activeTab == 0) {
                    ScheduleAndVoiceTab(
                        appLang = appLang,
                        enabled = enabled,
                        intervalMinutes = intervalMinutes,
                        voiceLang = voiceLang,
                        repeatCount = repeatCount,
                        activeHoursOnly = activeHoursOnly,
                        randomOrder = randomOrder,
                        onToggleEnabled = { viewModel.setDhikrReminderEnabled(it) },
                        onSelectInterval = { viewModel.setDhikrIntervalMinutes(it) },
                        onSelectVoiceLang = { viewModel.setDhikrVoiceLang(it) },
                        onSelectRepeatCount = { viewModel.setDhikrRepeatCount(it) },
                        onToggleActiveHours = { viewModel.setDhikrActiveHoursOnly(it) },
                        onToggleRandom = { viewModel.setDhikrRandomOrder(it) },
                        onTestVoice = { viewModel.speakDhikrNow(null) },
                        onStopVoice = { viewModel.stopDhikrVoice() },
                        onOpenLibrary = { activeTab = 1 }
                    )
                } else {
                    DhikrLibraryTab(
                        appLang = appLang,
                        selectedCategory = selectedCategory,
                        searchQuery = searchQuery,
                        selectedIds = selectedIds,
                        onCategoryChange = { selectedCategory = it },
                        onSearchChange = { searchQuery = it },
                        onToggleId = { viewModel.toggleDhikrSelected(it) },
                        onSelectAll = { viewModel.selectAllDhikr() },
                        onClearAll = { viewModel.clearSelectedDhikr() },
                        onPlaySingle = { item -> viewModel.speakDhikrNow(item.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ColumnScope.ScheduleAndVoiceTab(
    appLang: String,
    enabled: Boolean,
    intervalMinutes: Int,
    voiceLang: String,
    repeatCount: Int,
    activeHoursOnly: Boolean,
    randomOrder: Boolean,
    onToggleEnabled: (Boolean) -> Unit,
    onSelectInterval: (Int) -> Unit,
    onSelectVoiceLang: (String) -> Unit,
    onSelectRepeatCount: (Int) -> Unit,
    onToggleActiveHours: (Boolean) -> Unit,
    onToggleRandom: (Boolean) -> Unit,
    onTestVoice: () -> Unit,
    onStopVoice: () -> Unit,
    onOpenLibrary: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
        contentPadding = PaddingValues(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Master Toggle
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = SanctuaryPalette.Surface,
                border = BorderStroke(1.dp, if (enabled) SanctuaryPalette.Gold else SanctuaryPalette.GoldBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (enabled) Icons.Default.RecordVoiceOver else Icons.Default.VolumeOff,
                        contentDescription = null,
                        tint = if (enabled) SanctuaryPalette.GoldBright else SanctuaryPalette.TextSecondary,
                        modifier = Modifier.size(26.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = when (appLang) {
                                "am" -> "ራስ-ሰር የድምፅ ዚክር አብራ"
                                "ar" -> "تفعيل الذكر الصوتي التلقائي"
                                else -> "Auto Voice Dhikr"
                            },
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = SanctuaryPalette.TextPrimary
                        )
                        Text(
                            text = when (appLang) {
                                "am" -> "በየጊዜው ዚክሩን በድምፅ ያስታውስዎታል"
                                "ar" -> "يذكرك بالأذكار صوتياً بشكل دوري"
                                else -> "Speaks a rotating Dhikr at your chosen interval"
                            },
                            fontSize = 11.5.sp,
                            color = SanctuaryPalette.TextSecondary
                        )
                    }
                    Switch(
                        checked = enabled,
                        onCheckedChange = onToggleEnabled,
                        modifier = Modifier.testTag("dhikr_reminder_master_switch"),
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = SanctuaryPalette.TextOnGold,
                            checkedTrackColor = SanctuaryPalette.Gold,
                            uncheckedThumbColor = SanctuaryPalette.TextSecondary,
                            uncheckedTrackColor = SanctuaryPalette.DeepNight,
                            uncheckedBorderColor = SanctuaryPalette.GoldBorder
                        )
                    )
                }
            }
        }

        // Interval Picker (10..120 presets + custom minute stepper)
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = SanctuaryPalette.Surface,
                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = when (appLang) {
                                "am" -> "በየስንት ደቂቃ ይናገር?"
                                "ar" -> "كل كم دقيقة؟"
                                else -> "Repeat Interval"
                            },
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = SanctuaryPalette.GoldBright
                        )
                        Text(
                            text = DhikrReminderScheduler.formatIntervalLabel(intervalMinutes, appLang),
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = SanctuaryPalette.TextPrimary
                        )
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        DhikrReminderScheduler.presetIntervals.forEach { min ->
                            val selected = intervalMinutes == min
                            FilterChip(
                                selected = selected,
                                onClick = { onSelectInterval(min) },
                                label = { Text(DhikrReminderScheduler.formatIntervalLabel(min, appLang), fontWeight = FontWeight.Bold) },
                                modifier = Modifier.heightIn(min = 48.dp),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = SanctuaryPalette.Gold,
                                    selectedLabelColor = SanctuaryPalette.TextOnGold,
                                    containerColor = SanctuaryPalette.DeepNight,
                                    labelColor = SanctuaryPalette.TextPrimary
                                )
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (appLang == "am") "ብጁ ደቂቃ (5–240)" else "Custom minutes (5–240)",
                            fontSize = 12.sp,
                            color = SanctuaryPalette.TextSecondary
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = { onSelectInterval((intervalMinutes - 5).coerceAtLeast(5)) }
                            ) {
                                Icon(Icons.Default.RemoveCircleOutline, contentDescription = "Decrease", tint = SanctuaryPalette.GoldBright)
                            }
                            Text(
                                text = "$intervalMinutes",
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Bold,
                                color = SanctuaryPalette.GoldSoft,
                                modifier = Modifier.widthIn(min = 34.dp),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Center
                            )
                            IconButton(
                                onClick = { onSelectInterval((intervalMinutes + 5).coerceAtMost(240)) }
                            ) {
                                Icon(Icons.Default.AddCircleOutline, contentDescription = "Increase", tint = SanctuaryPalette.GoldBright)
                            }
                        }
                    }
                }
            }
        }

        // Authentic Human Voice Info & Repeat Count
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = SanctuaryPalette.Surface,
                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = when (appLang) {
                            "am" -> "ትክክለኛ የሰው ድምፅ እና ድግግሞሽ"
                            "ar" -> "الصوت البشري الحقيقي والتكرار"
                            else -> "Real Human Voice & Repeats"
                        },
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = SanctuaryPalette.GoldBright
                    )
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = SanctuaryPalette.EmeraldMid,
                        border = BorderStroke(0.8.dp, SanctuaryPalette.GoldBorderStrong),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Verified,
                                contentDescription = null,
                                tint = SanctuaryPalette.GoldBright,
                                modifier = Modifier.size(20.dp)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = when (appLang) {
                                        "am" -> "40 እውነተኛ የአረብኛ ዚክሮች (ሂስኑል ሙስሊም)"
                                        "ar" -> "40 ذكراً بصوت بشري حقيقي (حصن المسلم)"
                                        else -> "40 Real Arabic Recordings (Hisn al-Muslim)"
                                    },
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SanctuaryPalette.GoldSoft
                                )
                                Text(
                                    text = when (appLang) {
                                        "am" -> "100% ኦፍላይን • ያለ ኢንተርኔት እና ያለ AI ድምፅ"
                                        "ar" -> "100% بدون إنترنت • تلاوة حقيقية بدون ذكاء اصطناعي"
                                        else -> "100% offline • Zero robotic/AI voice"
                                    },
                                    fontSize = 11.sp,
                                    color = SanctuaryPalette.TextSecondary
                                )
                            }
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (appLang == "am") "ድግግሞሽ:" else "Repeat:",
                            fontSize = 12.5.sp,
                            color = SanctuaryPalette.TextSecondary,
                            modifier = Modifier.weight(1f)
                        )
                        listOf(1, 2, 3).forEach { count ->
                            FilterChip(
                                selected = repeatCount == count,
                                onClick = { onSelectRepeatCount(count) },
                                label = { Text("${count}x", fontWeight = FontWeight.Bold) },
                                modifier = Modifier.heightIn(min = 48.dp),
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = SanctuaryPalette.Gold,
                                    selectedLabelColor = SanctuaryPalette.TextOnGold,
                                    containerColor = SanctuaryPalette.DeepNight,
                                    labelColor = SanctuaryPalette.TextPrimary
                                )
                            )
                        }
                    }
                }
            }
        }

        // Options: Quiet Night Hours & Random Order
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = SanctuaryPalette.Surface,
                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder)
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (appLang == "am") "በሌሊት ዝም በል (10:00 PM – 6:00 AM)" else "Quiet Night Hours (10:00 PM – 6:00 AM)",
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = SanctuaryPalette.TextPrimary
                            )
                            Text(
                                text = if (appLang == "am") {
                                    "ከምሽቱ 4:00 እስከ ጠዋቱ 12:00 (22:00 – 06:00) እንቅልፍ እንዳይረብሽ ያቆማል"
                                } else {
                                    "Pauses overnight (22:00 – 06:00) and resumes automatically at 6:00 AM"
                                },
                                fontSize = 11.sp,
                                color = SanctuaryPalette.TextSecondary
                            )
                        }
                        Switch(
                            checked = activeHoursOnly,
                            onCheckedChange = onToggleActiveHours,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = SanctuaryPalette.TextOnGold,
                                checkedTrackColor = SanctuaryPalette.Gold
                            )
                        )
                    }
                    HorizontalDivider(color = SanctuaryPalette.Hairline)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (appLang == "am") "በዘፈቀደ (Random) አቀያይር" else "Random Rotation",
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = SanctuaryPalette.TextPrimary
                            )
                            Text(
                                text = if (appLang == "am") "ከጠፋ በተራ 1→40 ይጫወታል" else "Off = sequential order 1→40",
                                fontSize = 11.sp,
                                color = SanctuaryPalette.TextSecondary
                            )
                        }
                        Switch(
                            checked = randomOrder,
                            onCheckedChange = onToggleRandom,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = SanctuaryPalette.TextOnGold,
                                checkedTrackColor = SanctuaryPalette.Gold
                            )
                        )
                    }
                }
            }
        }

        // Test & Stop Voice + Jump to Library
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onTestVoice,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SanctuaryPalette.Gold,
                        contentColor = SanctuaryPalette.TextOnGold
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 50.dp)
                        .testTag("dhikr_test_voice_button")
                ) {
                    Icon(Icons.Default.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (appLang == "am") "ድምፅ ፈትሽ" else "Test Voice", fontWeight = FontWeight.Bold)
                }
                OutlinedButton(
                    onClick = onStopVoice,
                    border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.heightIn(min = 50.dp)
                ) {
                    Icon(Icons.Default.Stop, contentDescription = "Stop", tint = SanctuaryPalette.GoldBright, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (appLang == "am") "አቁም" else "Stop", color = SanctuaryPalette.GoldBright)
                }
            }
        }
        item {
            OutlinedButton(
                onClick = onOpenLibrary,
                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
            ) {
                Icon(Icons.Default.LibraryBooks, contentDescription = null, tint = SanctuaryPalette.GoldBright, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (appLang == "am") "ሁሉንም 40 ዚክሮች ምረጥና አዳምጥ" else "Browse & Select from 40 Dhikr",
                    color = SanctuaryPalette.GoldBright,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun ColumnScope.DhikrLibraryTab(
    appLang: String,
    selectedCategory: String,
    searchQuery: String,
    selectedIds: Set<Int>,
    onCategoryChange: (String) -> Unit,
    onSearchChange: (String) -> Unit,
    onToggleId: (Int) -> Unit,
    onSelectAll: () -> Unit,
    onClearAll: () -> Unit,
    onPlaySingle: (DhikrItem) -> Unit
) {
    val allActive = selectedIds.isEmpty()
    val filteredList = remember(selectedCategory, searchQuery) {
        val q = searchQuery.trim().lowercase()
        DhikrLibrary.allDhikr.filter { item ->
            val catMatch = selectedCategory == "All" || item.category == selectedCategory
            val qMatch = q.isEmpty() ||
                item.arabic.contains(q) ||
                item.latin.lowercase().contains(q) ||
                item.amharicTranslit.lowercase().contains(q) ||
                item.amharicMeaning.lowercase().contains(q) ||
                item.englishMeaning.lowercase().contains(q)
            catMatch && qMatch
        }
    }

    Column(modifier = Modifier.weight(1f)) {
        // Search + Select All / Clear row
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(SanctuaryPalette.Surface)
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchChange,
                singleLine = true,
                placeholder = {
                    Text(
                        text = if (appLang == "am") "ዚክር ፈልግ..." else "Search 40 Dhikr...",
                        fontSize = 13.sp,
                        color = SanctuaryPalette.TextSecondary
                    )
                },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = SanctuaryPalette.GoldBright) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = SanctuaryPalette.TextPrimary,
                    unfocusedTextColor = SanctuaryPalette.TextPrimary,
                    focusedBorderColor = SanctuaryPalette.Gold,
                    unfocusedBorderColor = SanctuaryPalette.GoldBorder
                )
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onSelectAll,
                    border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 0.dp),
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text(if (appLang == "am") "ሁሉም (40)" else "All (40)", fontSize = 11.sp, color = SanctuaryPalette.GoldBright)
                }
                OutlinedButton(
                    onClick = onClearAll,
                    border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 0.dp),
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text(if (appLang == "am") "#1 ብቻ" else "Only #1", fontSize = 11.sp, color = SanctuaryPalette.TextSecondary)
                }
                DhikrLibrary.categories.forEach { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { onCategoryChange(cat) },
                        label = { Text(DhikrReminderScheduler.formatCategoryLabel(cat, appLang), fontSize = 11.sp) },
                        modifier = Modifier.heightIn(min = 48.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = SanctuaryPalette.Gold,
                            selectedLabelColor = SanctuaryPalette.TextOnGold,
                            containerColor = SanctuaryPalette.DeepNight,
                            labelColor = SanctuaryPalette.TextPrimary
                        )
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(filteredList, key = { it.id }) { item ->
                val isChecked = allActive || selectedIds.contains(item.id)
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (isChecked) SanctuaryPalette.SurfaceActive else SanctuaryPalette.Surface,
                    border = BorderStroke(
                        if (isChecked) 1.dp else 0.7.dp,
                        if (isChecked) SanctuaryPalette.Gold else SanctuaryPalette.GoldBorder
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onToggleId(item.id) }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = isChecked,
                            onCheckedChange = { onToggleId(item.id) },
                            colors = CheckboxDefaults.colors(
                                checkedColor = SanctuaryPalette.Gold,
                                checkmarkColor = SanctuaryPalette.TextOnGold,
                                uncheckedColor = SanctuaryPalette.TextSecondary
                            )
                        )
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 6.dp),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = "${item.id}. ${item.arabic}",
                                fontFamily = QuranArabicFontFamily,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = SanctuaryPalette.GoldSoft
                            )
                            Text(
                                text = item.amharicTranslit,
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFFE8F5E9)
                            )
                            Text(
                                text = "ትርጉም፡ ${item.amharicMeaning}",
                                fontSize = 11.5.sp,
                                color = SanctuaryPalette.TextPrimary,
                                lineHeight = 16.sp
                            )
                            if (appLang == "en") {
                                Text(
                                    text = item.englishMeaning,
                                    fontSize = 10.5.sp,
                                    color = SanctuaryPalette.TextSecondary,
                                    lineHeight = 14.sp
                                )
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = SanctuaryPalette.EmeraldMid
                                ) {
                                    Text(
                                        text = DhikrReminderScheduler.formatCategoryLabel(item.category, appLang),
                                        color = SanctuaryPalette.GoldBright,
                                        fontSize = 9.5.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = "${item.durationSec}s • ${if (appLang == "am") "የሰው ድምፅ" else "Human"}",
                                    color = SanctuaryPalette.TextSecondary,
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                        }
                        IconButton(
                            onClick = { onPlaySingle(item) },
                            modifier = Modifier.testTag("play_dhikr_${item.id}")
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                                    .background(SanctuaryPalette.GoldSubtleBg),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.VolumeUp,
                                    contentDescription = "Speak ${item.latin}",
                                    tint = SanctuaryPalette.GoldBright,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
