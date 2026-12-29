package com.example.ui.screens

import android.app.AlarmManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.alarm.DhikrReminderScheduler
import com.example.alarm.DhikrVoiceService
import com.example.data.DhikrItem
import com.example.data.DhikrLibrary
import com.example.ui.IslamicViewModel
import com.example.ui.theme.QuranArabicFontFamily
import com.example.ui.theme.SanctuaryPalette
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/**
 * Dedicated standalone screen for the 40 offline real human-voice Hisn al-Muslim
 * Azkar with full Amharic translations and a transparent, timezone-aware reminder schedule.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AzkarScreen(
    viewModel: IslamicViewModel,
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val appLang by viewModel.appLanguage.collectAsState()
    val enabled by viewModel.dhikrReminderEnabled.collectAsState()
    val intervalMinutes by viewModel.dhikrIntervalMinutes.collectAsState()
    val repeatCount by viewModel.dhikrRepeatCount.collectAsState()
    val activeHoursOnly by viewModel.dhikrActiveHoursOnly.collectAsState()
    val randomOrder by viewModel.dhikrRandomOrder.collectAsState()
    val selectedIds by viewModel.dhikrSelectedIds.collectAsState()

    val playingDhikrId by DhikrVoiceService.playingDhikrId.collectAsState()
    val isPlaying by DhikrVoiceService.isPlaying.collectAsState()
    val nextTriggerMs by DhikrReminderScheduler.nextTriggerMs.collectAsState()

    LaunchedEffect(enabled) {
        DhikrReminderScheduler.ensureScheduled(context)
    }

    var activeTab by remember { mutableIntStateOf(0) } // 0 = 40 Azkar, 1 = Schedule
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
                                "am" -> "አዝካር እና የድምፅ አስታዋሽ"
                                "ar" -> "الأذكار والتذكير"
                                else -> "Azkar & Reminders"
                            },
                            color = SanctuaryPalette.GoldBright,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                        Text(
                            text = when (appLang) {
                                "am" -> if (enabled) "በርቷል • በየ ${DhikrReminderScheduler.formatIntervalLabel(intervalMinutes, "am")} ($activeCount ዚክር)" else "40 ዚክሮች • ከአማርኛ ትርጉም ጋር"
                                "ar" -> if (enabled) "مفعّل • كل ${DhikrReminderScheduler.formatIntervalLabel(intervalMinutes, "ar")} ($activeCount)" else "صوت بشري بدون إنترنت • 40 ذكراً"
                                else -> if (enabled) "Active • Every ${DhikrReminderScheduler.formatIntervalLabel(intervalMinutes, "en")} ($activeCount)" else "40 Azkar • Arabic & Amharic"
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
                                Icon(Icons.Default.Schedule, contentDescription = null, modifier = Modifier.size(16.dp))
                                Text(
                                    text = when (appLang) {
                                        "am" -> "የጊዜ ሰሌዳ"
                                        "ar" -> "الجدول الزمني"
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
                        bottomExtraPadding = if (currentlyPlayingItem != null) 88.dp else 18.dp,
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
                        selectedIds = selectedIds,
                        nextTriggerMs = nextTriggerMs,
                        isPlaying = isPlaying,
                        bottomExtraPadding = if (currentlyPlayingItem != null) 88.dp else 24.dp,
                        onToggleEnabled = { viewModel.setDhikrReminderEnabled(it) },
                        onSelectInterval = { viewModel.setDhikrIntervalMinutes(it) },
                        onSelectRepeatCount = { viewModel.setDhikrRepeatCount(it) },
                        onToggleActiveHours = { viewModel.setDhikrActiveHoursOnly(it) },
                        onToggleRandom = { viewModel.setDhikrRandomOrder(it) },
                        onTestVoice = { viewModel.speakDhikrNow(null) },
                        onPlayNextItem = { itemId -> viewModel.speakDhikrNow(itemId) },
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
                                    text = "${playing.amharicTranslit} — ${playing.amharicMeaning}",
                                    color = SanctuaryPalette.TextPrimary,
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
        val q = searchQuery.trim().lowercase(Locale.US)
        DhikrLibrary.allDhikr.filter { item ->
            val catMatch = selectedCategory == "All" || item.category == selectedCategory
            val qMatch = q.isEmpty() ||
                item.arabic.contains(q) ||
                item.latin.lowercase(Locale.US).contains(q) ||
                item.amharicTranslit.lowercase(Locale.US).contains(q) ||
                item.amharicMeaning.lowercase(Locale.US).contains(q) ||
                item.englishMeaning.lowercase(Locale.US).contains(q) ||
                item.category.lowercase(Locale.US).contains(q)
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
                            else -> "Search Azkar (Amharic / Arabic / English)..."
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
                    Text(
                        text = if (appLang == "am") "ሁሉም (40)" else "All (40)",
                        fontSize = 11.5.sp,
                        color = SanctuaryPalette.GoldBright
                    )
                }
                OutlinedButton(
                    onClick = onClearAll,
                    border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 0.dp),
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text(
                        text = if (appLang == "am") "#1 ብቻ" else "Only #1",
                        fontSize = 11.5.sp,
                        color = SanctuaryPalette.TextSecondary
                    )
                }
                DhikrLibrary.categories.forEach { cat ->
                    FilterChip(
                        selected = selectedCategory == cat,
                        onClick = { onCategoryChange(cat) },
                        label = {
                            Text(
                                text = DhikrReminderScheduler.formatCategoryLabel(cat, appLang),
                                fontSize = 11.5.sp
                            )
                        },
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
            verticalArrangement = Arrangement.spacedBy(10.dp)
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
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        // Header Row: Checkbox + Number/Category/Count + Play Button
                        Row(
                            modifier = Modifier.fillMaxWidth(),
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
                            Surface(
                                shape = RoundedCornerShape(6.dp),
                                color = SanctuaryPalette.EmeraldMid
                            ) {
                                Text(
                                    text = "#${item.id} • ${DhikrReminderScheduler.formatCategoryLabel(item.category, appLang)}",
                                    color = SanctuaryPalette.GoldBright,
                                    fontSize = 10.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "${item.durationSec}s • ${item.recommendedCount}×",
                                color = SanctuaryPalette.TextSecondary,
                                fontSize = 10.5.sp,
                                fontFamily = FontFamily.Monospace,
                                modifier = Modifier.weight(1f)
                            )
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

                        // Arabic Text (Full, RTL-friendly)
                        Text(
                            text = item.arabic,
                            fontFamily = QuranArabicFontFamily,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.Bold,
                            color = SanctuaryPalette.GoldSoft,
                            lineHeight = 30.sp,
                            textAlign = TextAlign.End,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 6.dp)
                        )

                        // Amharic Transliteration (ALWAYS shown clearly!)
                        Text(
                            text = item.amharicTranslit,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFFE8F5E9),
                            lineHeight = 19.sp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 6.dp)
                        )

                        // Full Amharic Meaning Box (NEVER truncated, ALWAYS visible in all languages!)
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = SanctuaryPalette.DeepNight.copy(alpha = 0.65f),
                            border = BorderStroke(0.6.dp, SanctuaryPalette.GoldBorder.copy(alpha = 0.5f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Text(
                                    text = "ትርጉም፡ ${item.amharicMeaning}",
                                    fontSize = 12.5.sp,
                                    color = SanctuaryPalette.TextPrimary,
                                    lineHeight = 19.sp
                                )
                                if (appLang == "en") {
                                    Text(
                                        text = item.englishMeaning,
                                        fontSize = 11.5.sp,
                                        color = SanctuaryPalette.TextSecondary,
                                        lineHeight = 16.sp
                                    )
                                }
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
    selectedIds: Set<Int>,
    nextTriggerMs: Long,
    isPlaying: Boolean,
    bottomExtraPadding: Dp,
    onToggleEnabled: (Boolean) -> Unit,
    onSelectInterval: (Int) -> Unit,
    onSelectRepeatCount: (Int) -> Unit,
    onToggleActiveHours: (Boolean) -> Unit,
    onToggleRandom: (Boolean) -> Unit,
    onTestVoice: () -> Unit,
    onPlayNextItem: (Int) -> Unit,
    onStopVoice: () -> Unit,
    onOpenLibrary: () -> Unit
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var nowTick by remember { mutableLongStateOf(System.currentTimeMillis()) }

    LaunchedEffect(Unit) {
        while (true) {
            nowTick = System.currentTimeMillis()
            delay(15_000L)
        }
    }

    var resumeTick by remember { mutableIntStateOf(0) }
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                DhikrReminderScheduler.ensureScheduled(context)
                resumeTick++
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    val effectiveNextMs = remember(nextTriggerMs, enabled, resumeTick) {
        val saved = if (nextTriggerMs > 0L) nextTriggerMs else DhikrReminderScheduler.getSavedNextTriggerMs(context)
        if (enabled && saved > System.currentTimeMillis()) saved else 0L
    }

    val selectedTz = remember(resumeTick) { DhikrReminderScheduler.getSelectedTimeZone(context) }
    val inQuietHoursNow = remember(nowTick, activeHoursOnly, resumeTick) {
        DhikrReminderScheduler.isInQuietHoursNow(context)
    }

    val exactAlarmGranted = remember(resumeTick) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val am = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
            am.canScheduleExactAlarms()
        } else {
            true
        }
    }

    val nextDhikrPreview = remember(selectedIds, enabled, nowTick) {
        DhikrReminderScheduler.peekNextDhikr(context)
    }

    val nextTimeLabel = remember(effectiveNextMs, nowTick, selectedTz, appLang) {
        if (effectiveNextMs <= 0L) return@remember ""
        val calNow = Calendar.getInstance(selectedTz).apply { timeInMillis = nowTick }
        val calNext = Calendar.getInstance(selectedTz).apply { timeInMillis = effectiveNextMs }
        val sameDay = calNow.get(Calendar.YEAR) == calNext.get(Calendar.YEAR) &&
            calNow.get(Calendar.DAY_OF_YEAR) == calNext.get(Calendar.DAY_OF_YEAR)
        val tomorrowCal = (calNow.clone() as Calendar).apply { add(Calendar.DAY_OF_YEAR, 1) }
        val isTomorrow = tomorrowCal.get(Calendar.YEAR) == calNext.get(Calendar.YEAR) &&
            tomorrowCal.get(Calendar.DAY_OF_YEAR) == calNext.get(Calendar.DAY_OF_YEAR)

        val dayWord = when {
            sameDay && appLang == "am" -> "ዛሬ"
            sameDay && appLang == "ar" -> "اليوم"
            sameDay -> "Today"
            isTomorrow && appLang == "am" -> "ነገ"
            isTomorrow && appLang == "ar" -> "غداً"
            isTomorrow -> "Tomorrow"
            else -> SimpleDateFormat("EEE", Locale.US).apply { timeZone = selectedTz }.format(Date(effectiveNextMs))
        }
        val timeFmt = SimpleDateFormat("hh:mm a", Locale.US).apply { timeZone = selectedTz }
        val formattedTime = timeFmt.format(Date(effectiveNextMs))

        val diffMin = ((effectiveNextMs - nowTick).coerceAtLeast(0L) + 59_999L) / 60_000L
        val remainingText = when {
            diffMin >= 60 -> {
                val h = diffMin / 60
                val m = diffMin % 60
                if (appLang == "am") {
                    if (m > 0) "ከ $h ሰዓት $m ደቂቃ በኋላ" else "ከ $h ሰዓት በኋላ"
                } else {
                    if (m > 0) "in ${h}h ${m}m" else "in ${h}h"
                }
            }
            else -> if (appLang == "am") "ከ $diffMin ደቂቃ በኋላ" else "in $diffMin min"
        }

        "$dayWord $formattedTime • $remainingText"
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
        contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 14.dp, bottom = bottomExtraPadding),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // LIVE NEXT REMINDER SUMMARY CARD (Crystal clear!)
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = if (enabled) SanctuaryPalette.EmeraldMid else SanctuaryPalette.Surface,
                border = BorderStroke(
                    1.2.dp,
                    if (enabled) SanctuaryPalette.Gold else SanctuaryPalette.GoldBorder
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = if (enabled) Icons.Default.AlarmOn else Icons.Default.NotificationsOff,
                                contentDescription = null,
                                tint = if (enabled) Color(0xFF34D399) else SanctuaryPalette.TextSecondary,
                                modifier = Modifier.size(22.dp)
                            )
                            Text(
                                text = when (appLang) {
                                    "am" -> if (enabled) "አስታዋሹ በርቷል" else "አስታዋሹ ጠፍቷል"
                                    "ar" -> if (enabled) "التذكير مفعّل" else "التذكير متوقف"
                                    else -> if (enabled) "Reminder Active" else "Reminder Off"
                                },
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = if (enabled) Color(0xFF34D399) else SanctuaryPalette.TextSecondary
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

                    if (enabled && nextTimeLabel.isNotBlank()) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = SanctuaryPalette.DeepNight.copy(alpha = 0.72f),
                            border = BorderStroke(0.8.dp, SanctuaryPalette.GoldBorderStrong),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = if (appLang == "am") "ቀጣይ የሚሰማው ዚክር ሰዓት" else "Next Scheduled Reminder",
                                    fontSize = 11.sp,
                                    color = SanctuaryPalette.TextSecondary
                                )
                                Text(
                                    text = nextTimeLabel,
                                    fontSize = 15.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SanctuaryPalette.GoldBright
                                )
                                if (inQuietHoursNow) {
                                    Text(
                                        text = if (appLang == "am") {
                                            "🌙 የሌሊት ዝምታ ሰዓት ስለሆነ ጠዋት 6:00 AM (12:00 ጠዋት) ይቀጥላል።"
                                        } else {
                                            "🌙 Quiet night hours active — resumes at 6:00 AM."
                                        },
                                        fontSize = 11.5.sp,
                                        color = Color(0xFFFDE68A)
                                    )
                                }
                            }
                        }

                        // Plain-language summary of the active schedule rule
                        val orderText = if (randomOrder) {
                            if (appLang == "am") "በዘፈቀደ" else "Random"
                        } else {
                            if (appLang == "am") "በተራ (1→40)" else "In order (1→40)"
                        }
                        val hoursText = if (activeHoursOnly) {
                            if (appLang == "am") "6:00 AM – 10:00 PM" else "6 AM – 10 PM"
                        } else {
                            if (appLang == "am") "24 ሰዓት" else "24 hours"
                        }
                        Text(
                            text = if (appLang == "am") {
                                "ሰሌዳ፡ በየ ${DhikrReminderScheduler.formatIntervalLabel(intervalMinutes, "am")} • ${repeatCount}× ድግግሞሽ • $activeCount ዚክር • $orderText • $hoursText"
                            } else {
                                "Plan: Every ${DhikrReminderScheduler.formatIntervalLabel(intervalMinutes, "en")} • ${repeatCount}× • $activeCount Azkar • $orderText • $hoursText"
                            },
                            fontSize = 11.5.sp,
                            color = SanctuaryPalette.TextPrimary,
                            lineHeight = 16.sp
                        )
                    } else if (!enabled) {
                        Text(
                            text = if (appLang == "am") {
                                "ከላይ ያለውን ማብሪያ ሲያበሩ የቀጣዩን ዚክር ትክክለኛ ሰዓት እዚህ ያዩታል።"
                            } else {
                                "Toggle on above to see the exact next scheduled time and preview."
                            },
                            fontSize = 12.sp,
                            color = SanctuaryPalette.TextSecondary
                        )
                    }
                }
            }
        }

        // Exact Alarm warning inside Schedule tab if denied on Android 12+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && !exactAlarmGranted) {
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Color(0xFF3B2A09),
                    border = BorderStroke(1.dp, Color(0xFFF59E0B)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            try {
                                val intent = Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM).apply {
                                    data = Uri.parse("package:${context.packageName}")
                                }
                                context.startActivity(intent)
                            } catch (_: Exception) {
                            }
                        }
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(Icons.Default.Warning, contentDescription = null, tint = Color(0xFFFBBF24))
                        Text(
                            text = if (appLang == "am") {
                                "ትክክለኛ ሰዓት እንዲጠብቅ Exact Alarm ፍቃድን እዚህ ነክተው ያብሩ።"
                            } else {
                                "Tap to enable Exact Alarm permission for on-time reminders."
                            },
                            color = Color(0xFFFDE68A),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color(0xFFFBBF24))
                    }
                }
            }
        }

        // Next Dhikr Preview Card (with full Amharic meaning!)
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = SanctuaryPalette.Surface,
                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = if (appLang == "am") "ቀጣይ የሚጫወተው ዚክር (#${nextDhikrPreview.id})" else "Up Next (#${nextDhikrPreview.id})",
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.5.sp,
                            color = SanctuaryPalette.GoldBright
                        )
                        TextButton(
                            onClick = { onPlayNextItem(nextDhikrPreview.id) },
                            modifier = Modifier.heightIn(min = 48.dp)
                        ) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null, tint = SanctuaryPalette.GoldBright, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(if (appLang == "am") "አሁን አጫውት" else "Play Now", color = SanctuaryPalette.GoldBright, fontSize = 12.sp)
                        }
                    }
                    Text(
                        text = nextDhikrPreview.arabic,
                        fontFamily = QuranArabicFontFamily,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = SanctuaryPalette.GoldSoft,
                        lineHeight = 27.sp,
                        textAlign = TextAlign.End,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = nextDhikrPreview.amharicTranslit,
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFFE8F5E9)
                    )
                    Text(
                        text = "ትርጉም፡ ${nextDhikrPreview.amharicMeaning}",
                        fontSize = 12.sp,
                        color = SanctuaryPalette.TextPrimary,
                        lineHeight = 18.sp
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
                                "am" -> "በየስንት ጊዜ ያስታውስ?"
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
                            FilterChip(
                                selected = intervalMinutes == min,
                                onClick = { onSelectInterval(min) },
                                label = {
                                    Text(
                                        text = DhikrReminderScheduler.formatIntervalLabel(min, appLang),
                                        fontWeight = FontWeight.Bold
                                    )
                                },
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
                            text = if (appLang == "am") "ብጁ ደቂቃ (5 – 240)" else "Custom minutes (5 – 240)",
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
                            label = { Text("${count}×", fontWeight = FontWeight.Bold) },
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
                                fontSize = 11.5.sp,
                                color = SanctuaryPalette.TextSecondary,
                                lineHeight = 16.sp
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
                                text = if (appLang == "am") "ከጠፋ በተራ ከ1 እስከ 40 ይጫወታል" else "Off = sequential order 1→40",
                                fontSize = 11.5.sp,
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
                    text = if (appLang == "am") "ሁሉንም 40 አዝካር እና ትርጉም ይክፈቱ" else "Browse All 40 Azkar & Translations",
                    color = SanctuaryPalette.GoldBright,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
