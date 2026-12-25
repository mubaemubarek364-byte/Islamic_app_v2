package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.alarm.DhikrReminderScheduler
import com.example.alarm.DhikrVoiceService
import com.example.data.DhikrItem
import com.example.data.DhikrLibrary
import com.example.ui.IslamicViewModel
import com.example.ui.theme.QuranArabicFontFamily
import com.example.ui.theme.SanctuaryPalette

/**
 * Dedicated standalone screen for the 40 offline real human-voice Hisn al-Muslim
 * Azkar and periodic voice reminders — accessible directly from the Home bar.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AzkarScreen(
    viewModel: IslamicViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val appLang by viewModel.appLanguage.collectAsState()
    val enabled by viewModel.dhikrReminderEnabled.collectAsState()
    val intervalMinutes by viewModel.dhikrIntervalMinutes.collectAsState()
    val repeatCount by viewModel.dhikrRepeatCount.collectAsState()
    val activeHoursOnly by viewModel.dhikrActiveHoursOnly.collectAsState()
    val randomOrder by viewModel.dhikrRandomOrder.collectAsState()
    val selectedIds by viewModel.dhikrSelectedIds.collectAsState()

    val playingDhikrId by DhikrVoiceService.playingDhikrId.collectAsState()
    val isPlaying by DhikrVoiceService.isPlaying.collectAsState()

    var activeTab by remember { mutableIntStateOf(0) } // 0 = 40 Azkar, 1 = Reminder Settings
    var selectedCategory by remember { mutableStateOf("All") }
    var searchQuery by remember { mutableStateOf("") }

    val activeCount = if (selectedIds.isEmpty()) DhikrLibrary.allDhikr.size else selectedIds.size
    val currentlyPlayingItem = remember(playingDhikrId) {
        playingDhikrId?.let { DhikrLibrary.findById(it) }
    }

    Scaffold(
        containerColor = SanctuaryPalette.DeepNight,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = when (appLang) {
                                "am" -> "አስታዋሽ • 40 አዝካር"
                                "ar" -> "الأذكار والتذكير"
                                else -> "Azkar & Reminders"
                            },
                            color = SanctuaryPalette.GoldBright,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text(
                            text = when (appLang) {
                                "am" -> if (enabled) "በርቷል • በየ $intervalMinutes ደቂቃ ($activeCount)" else "የሰው ድምፅ (ኦፍላይን) • 40 ዚክሮች"
                                "ar" -> if (enabled) "مفعّل • كل $intervalMinutes دقيقة ($activeCount)" else "صوت بشري بدون إنترنت • 40 ذكر"
                                else -> if (enabled) "Active • Every $intervalMinutes min ($activeCount)" else "Real human voice • 40 Azkar"
                            },
                            color = SanctuaryPalette.TextSecondary,
                            fontSize = 11.5.sp
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("azkar_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = SanctuaryPalette.GoldBright
                        )
                    }
                },
                actions = {
                    Switch(
                        checked = enabled,
                        onCheckedChange = { viewModel.setDhikrReminderEnabled(it) },
                        modifier = Modifier
                            .padding(end = 10.dp)
                            .testTag("azkar_header_switch"),
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = SanctuaryPalette.TextOnGold,
                            checkedTrackColor = SanctuaryPalette.Gold,
                            uncheckedThumbColor = SanctuaryPalette.TextSecondary,
                            uncheckedTrackColor = SanctuaryPalette.Surface,
                            uncheckedBorderColor = SanctuaryPalette.GoldBorder
                        )
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SanctuaryPalette.EmeraldMid
                )
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            SanctuaryPalette.EmeraldMid.copy(alpha = 0.35f),
                            SanctuaryPalette.DeepNight
                        )
                    )
                )
                .padding(innerPadding)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Tab bar: 40 Azkar | Schedule
                TabRow(
                    selectedTabIndex = activeTab,
                    containerColor = SanctuaryPalette.Surface,
                    contentColor = SanctuaryPalette.GoldBright
                ) {
                    Tab(
                        selected = activeTab == 0,
                        onClick = { activeTab = 0 },
                        modifier = Modifier.testTag("azkar_tab_library"),
                        text = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Default.LibraryBooks, contentDescription = null, modifier = Modifier.size(16.dp))
                                Text(
                                    text = when (appLang) {
                                        "am" -> "40 አዝካር ($activeCount)"
                                        "ar" -> "الأذكار ($activeCount)"
                                        else -> "40 Azkar ($activeCount)"
                                    },
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    )
                    Tab(
                        selected = activeTab == 1,
                        onClick = { activeTab = 1 },
                        modifier = Modifier.testTag("azkar_tab_schedule"),
                        text = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Default.NotificationsActive, contentDescription = null, modifier = Modifier.size(16.dp))
                                Text(
                                    text = when (appLang) {
                                        "am" -> "ሰዓትና ማስታወሻ"
                                        "ar" -> "الوقت والتكرار"
                                        else -> "Schedule"
                                    },
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    )
                }

                if (activeTab == 0) {
                    AzkarLibraryContent(
                        appLang = appLang,
                        selectedCategory = selectedCategory,
                        searchQuery = searchQuery,
                        selectedIds = selectedIds,
                        playingDhikrId = playingDhikrId,
                        isPlaying = isPlaying,
                        bottomExtraPadding = if (currentlyPlayingItem != null) 84.dp else 16.dp,
                        onCategoryChange = { selectedCategory = it },
                        onSearchChange = { searchQuery = it },
                        onToggleId = { viewModel.toggleDhikrSelected(it) },
                        onSelectAll = { viewModel.selectAllDhikr() },
                        onClearAll = { viewModel.clearSelectedDhikr() },
                        onPlayToggle = { item ->
                            if (isPlaying && playingDhikrId == item.id) {
                                viewModel.stopDhikrVoice()
                            } else {
                                viewModel.speakDhikrNow(item.id)
                            }
                        }
                    )
                } else {
                    AzkarScheduleContent(
                        appLang = appLang,
                        enabled = enabled,
                        intervalMinutes = intervalMinutes,
                        repeatCount = repeatCount,
                        activeHoursOnly = activeHoursOnly,
                        randomOrder = randomOrder,
                        activeCount = activeCount,
                        isPlaying = isPlaying,
                        bottomExtraPadding = if (currentlyPlayingItem != null) 84.dp else 20.dp,
                        onToggleEnabled = { viewModel.setDhikrReminderEnabled(it) },
                        onSelectInterval = { viewModel.setDhikrIntervalMinutes(it) },
                        onSelectRepeatCount = { viewModel.setDhikrRepeatCount(it) },
                        onToggleActiveHours = { viewModel.setDhikrActiveHoursOnly(it) },
                        onToggleRandom = { viewModel.setDhikrRandomOrder(it) },
                        onTestVoice = { viewModel.speakDhikrNow(null) },
                        onStopVoice = { viewModel.stopDhikrVoice() },
                        onOpenLibrary = { activeTab = 0 }
                    )
                }
            }

            // Floating Mini Player when an Azkar MP3 is playing
            AnimatedVisibility(
                visible = isPlaying && currentlyPlayingItem != null,
                enter = slideInVertically { it } + fadeIn(),
                exit = slideOutVertically { it } + fadeOut(),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(horizontal = 12.dp, vertical = 12.dp)
            ) {
                currentlyPlayingItem?.let { playing ->
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = SanctuaryPalette.EmeraldMid,
                        border = BorderStroke(1.2.dp, SanctuaryPalette.Gold),
                        shadowElevation = 8.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(SanctuaryPalette.Gold),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.GraphicEq,
                                    contentDescription = null,
                                    tint = SanctuaryPalette.TextOnGold,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = playing.arabic,
                                    fontFamily = QuranArabicFontFamily,
                                    color = SanctuaryPalette.GoldSoft,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = if (appLang == "am") {
                                        "${playing.amharicTranslit} • በመጫወት ላይ"
                                    } else {
                                        "${playing.latin} • Playing"
                                    },
                                    color = SanctuaryPalette.TextSecondary,
                                    fontSize = 11.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            IconButton(
                                onClick = { viewModel.speakDhikrNow(null) },
                                modifier = Modifier.testTag("azkar_mini_next_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.SkipNext,
                                    contentDescription = "Next Azkar",
                                    tint = SanctuaryPalette.GoldBright
                                )
                            }
                            IconButton(
                                onClick = { viewModel.stopDhikrVoice() },
                                modifier = Modifier.testTag("azkar_mini_stop_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.StopCircle,
                                    contentDescription = "Stop",
                                    tint = SanctuaryPalette.GoldBright
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ColumnScope.AzkarLibraryContent(
    appLang: String,
    selectedCategory: String,
    searchQuery: String,
    selectedIds: Set<Int>,
    playingDhikrId: Int?,
    isPlaying: Boolean,
    bottomExtraPadding: Dp,
    onCategoryChange: (String) -> Unit,
    onSearchChange: (String) -> Unit,
    onToggleId: (Int) -> Unit,
    onSelectAll: () -> Unit,
    onClearAll: () -> Unit,
    onPlayToggle: (DhikrItem) -> Unit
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
                item.englishMeaning.lowercase().contains(q) ||
                item.category.lowercase().contains(q)
            catMatch && qMatch
        }
    }

    Column(modifier = Modifier.weight(1f)) {
        // Search + Filters
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(SanctuaryPalette.Surface)
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchChange,
                singleLine = true,
                placeholder = {
                    Text(
                        text = when (appLang) {
                            "am" -> "ዚክር ፈልግ (አማርኛ / Arabic / English)..."
                            "ar" -> "ابحث في 40 ذكراً..."
                            else -> "Search 40 Azkar..."
                        },
                        fontSize = 13.sp,
                        color = SanctuaryPalette.TextSecondary
                    )
                },
                leadingIcon = {
                    Icon(Icons.Default.Search, contentDescription = null, tint = SanctuaryPalette.GoldBright)
                },
                trailingIcon = {
                    if (searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchChange("") }) {
                            Icon(Icons.Default.Clear, contentDescription = "Clear", tint = SanctuaryPalette.TextSecondary)
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("azkar_search_field"),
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
                    Text(if (appLang == "am") "አንዱን ብቻ" else "1 Only", fontSize = 11.sp, color = SanctuaryPalette.TextSecondary)
                }
                DhikrLibrary.categories.forEach { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { onCategoryChange(cat) },
                        label = { Text(cat, fontSize = 11.sp) },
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
            contentPadding = PaddingValues(start = 12.dp, end = 12.dp, top = 12.dp, bottom = bottomExtraPadding),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            items(filteredList, key = { it.id }) { item ->
                val isChecked = allActive || selectedIds.contains(item.id)
                val isThisPlaying = isPlaying && playingDhikrId == item.id

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = when {
                        isThisPlaying -> SanctuaryPalette.EmeraldMid
                        isChecked -> SanctuaryPalette.SurfaceActive
                        else -> SanctuaryPalette.Surface
                    },
                    border = BorderStroke(
                        if (isThisPlaying) 1.5.dp else if (isChecked) 1.dp else 0.7.dp,
                        when {
                            isThisPlaying -> SanctuaryPalette.GoldBright
                            isChecked -> SanctuaryPalette.Gold
                            else -> SanctuaryPalette.GoldBorder
                        }
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onPlayToggle(item) }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp, vertical = 10.dp),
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
                                .padding(horizontal = 6.dp)
                        ) {
                            Text(
                                text = "${item.id}. ${item.arabic}",
                                fontFamily = QuranArabicFontFamily,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = SanctuaryPalette.GoldSoft,
                                lineHeight = 26.sp
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = when (appLang) {
                                    "am" -> "${item.amharicTranslit}\n${item.amharicMeaning}"
                                    "ar" -> item.englishMeaning
                                    else -> "${item.latin}\n${item.englishMeaning}"
                                },
                                fontSize = 12.sp,
                                color = SanctuaryPalette.TextPrimary,
                                lineHeight = 16.sp,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(5.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = SanctuaryPalette.EmeraldMid
                                ) {
                                    Text(
                                        text = item.category,
                                        color = SanctuaryPalette.GoldBright,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = "${item.durationSec}s • ${if (appLang == "am") "የሰው ድምፅ" else "Human Voice"}",
                                    color = SanctuaryPalette.TextSecondary,
                                    fontSize = 10.sp,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                        }
                        IconButton(
                            onClick = { onPlayToggle(item) },
                            modifier = Modifier.testTag("azkar_play_${item.id}")
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (isThisPlaying) SanctuaryPalette.Gold else SanctuaryPalette.GoldSubtleBg
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (isThisPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                                    contentDescription = if (isThisPlaying) "Stop" else "Play ${item.latin}",
                                    tint = if (isThisPlaying) SanctuaryPalette.TextOnGold else SanctuaryPalette.GoldBright,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ColumnScope.AzkarScheduleContent(
    appLang: String,
    enabled: Boolean,
    intervalMinutes: Int,
    repeatCount: Int,
    activeHoursOnly: Boolean,
    randomOrder: Boolean,
    activeCount: Int,
    isPlaying: Boolean,
    bottomExtraPadding: Dp,
    onToggleEnabled: (Boolean) -> Unit,
    onSelectInterval: (Int) -> Unit,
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
        contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 14.dp, bottom = bottomExtraPadding),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Real Human Voice Verified Banner
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = SanctuaryPalette.EmeraldMid,
                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Verified,
                        contentDescription = null,
                        tint = SanctuaryPalette.GoldBright,
                        modifier = Modifier.size(26.dp)
                    )
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = when (appLang) {
                                "am" -> "40 እውነተኛ የሰው ድምፅ አዝካር (ኦፍላይን)"
                                "ar" -> "40 ذكراً بصوت بشري حقيقي (حصن المسلم)"
                                else -> "40 Real Human-Voice Azkar (Offline)"
                            },
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = SanctuaryPalette.GoldSoft
                        )
                        Text(
                            text = when (appLang) {
                                "am" -> "ያለ ኢንተርኔት እና ያለ AI ድምፅ • $activeCount የተመረጡ ዚክሮች"
                                "ar" -> "يعمل بدون إنترنت وبصوت بشري حقيقي • $activeCount ذكر"
                                else -> "Zero internet & zero AI voice • $activeCount selected"
                            },
                            fontSize = 11.5.sp,
                            color = SanctuaryPalette.TextSecondary
                        )
                    }
                }
            }
        }

        // Master Switch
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
                        imageVector = if (enabled) Icons.Default.NotificationsActive else Icons.Default.NotificationsOff,
                        contentDescription = null,
                        tint = if (enabled) SanctuaryPalette.GoldBright else SanctuaryPalette.TextSecondary,
                        modifier = Modifier.size(26.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = when (appLang) {
                                "am" -> "ራስ-ሰር የድምፅ አስታዋሽ አብራ"
                                "ar" -> "تفعيل التذكير الصوتي التلقائي"
                                else -> "Enable Auto Voice Reminders"
                            },
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = SanctuaryPalette.TextPrimary
                        )
                        Text(
                            text = when (appLang) {
                                "am" -> if (enabled) "በየ $intervalMinutes ደቂቃው ዚክር ያስታውስዎታል" else "አሁን ጠፍቷል — ለመጀመር ያብሩ"
                                "ar" -> if (enabled) "كل $intervalMinutes دقيقة" else "متوقف حالياً"
                                else -> if (enabled) "Plays a rotating Azkar every $intervalMinutes min" else "Currently off — toggle on to start"
                            },
                            fontSize = 11.5.sp,
                            color = SanctuaryPalette.TextSecondary
                        )
                    }
                    Switch(
                        checked = enabled,
                        onCheckedChange = onToggleEnabled,
                        modifier = Modifier.testTag("azkar_master_switch"),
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

        // Interval Picker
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
                                "am" -> "በየስንት ደቂቃ ያስታውስ?"
                                "ar" -> "كل كم دقيقة؟"
                                else -> "Repeat Interval"
                            },
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = SanctuaryPalette.GoldBright
                        )
                        Text(
                            text = "$intervalMinutes min",
                            fontFamily = FontFamily.Monospace,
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
                            FilterChip(
                                selected = intervalMinutes == min,
                                onClick = { onSelectInterval(min) },
                                label = { Text("${min}m", fontWeight = FontWeight.Bold) },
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
                                textAlign = TextAlign.Center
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

        // Repeat count per reminder
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = SanctuaryPalette.Surface,
                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (appLang == "am") "በአንድ ጊዜ ድግግሞሽ:" else "Repeat per alert:",
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = SanctuaryPalette.TextPrimary,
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

        // Quiet Night Hours & Random Order
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = SanctuaryPalette.Surface,
                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (appLang == "am") "በሌሊት ዝም በል (22:00 – 06:00)" else "Quiet Night Hours (22:00 – 06:00)",
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = SanctuaryPalette.TextPrimary
                            )
                            Text(
                                text = if (appLang == "am") "እንቅልፍ እንዳይረብሽ" else "Pause while sleeping",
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

        // Test & Stop + Browse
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
                        .testTag("azkar_test_voice_button")
                ) {
                    Icon(Icons.Default.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (appLang == "am") "ድምፅ ፈትሽ" else "Test Voice",
                        fontWeight = FontWeight.Bold
                    )
                }
                OutlinedButton(
                    onClick = onStopVoice,
                    enabled = isPlaying,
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
                    text = if (appLang == "am") "ሁሉንም 40 አዝካር ይክፈቱ" else "Browse All 40 Azkar",
                    color = SanctuaryPalette.GoldBright,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
