package com.example.ui.screens

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.VolumeOff
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.Tasbih
import com.example.ui.IslamicViewModel
import com.example.ui.theme.QuranArabicFontFamily
import com.example.ui.translation.IslamicTranslations

const val DIGITAL_TASBIH_ROUND_SIZE = 33
const val TASBIH_RESET_CONFIRMATION_AMHARIC = "ቆጠራው ይጥፋ?"
private const val PREF_FILE_DIGITAL_TASBIH = "islamic_settings"

data class DigitalTasbihProgress(
    val currentCount: Int,
    val completedRounds: Int
)

/**
 * Pure state-transition rule for every main button press:
 * - Increments count by exactly 1.
 * - On reaching 33, increments completedRounds by 1 and restarts main counter at 0 (0000).
 */
fun advanceDigitalTasbih(
    currentCount: Int,
    completedRounds: Int,
    roundSize: Int = DIGITAL_TASBIH_ROUND_SIZE
): Pair<DigitalTasbihProgress, Boolean> {
    val safeRoundSize = roundSize.coerceAtLeast(1)
    val next = currentCount + 1
    return if (next >= safeRoundSize) {
        DigitalTasbihProgress(currentCount = 0, completedRounds = completedRounds + 1) to true
    } else {
        DigitalTasbihProgress(currentCount = next, completedRounds = completedRounds) to false
    }
}

/**
 * Saves exact counter and completed rounds locally for offline persistence across restarts.
 */
fun saveDigitalTasbihState(
    prefs: SharedPreferences,
    tasbihId: Int,
    currentCount: Int,
    completedRounds: Int
) {
    prefs.edit()
        .putInt("tasbih_digital_count_$tasbihId", currentCount.coerceAtLeast(0))
        .putInt("tasbih_digital_rounds_$tasbihId", completedRounds.coerceAtLeast(0))
        .putBoolean("tasbih_digital_saved_$tasbihId", true)
        .apply()
}

/**
 * Loads saved counter and completed rounds locally, seamlessly migrating any prior Room count.
 */
fun loadDigitalTasbihState(
    prefs: SharedPreferences,
    tasbihId: Int,
    fallbackRoomTotal: Int,
    roundSize: Int = DIGITAL_TASBIH_ROUND_SIZE
): DigitalTasbihProgress {
    val hasSaved = prefs.getBoolean("tasbih_digital_saved_$tasbihId", false)
    val safeRoundSize = roundSize.coerceAtLeast(1)
    return if (hasSaved) {
        DigitalTasbihProgress(
            currentCount = prefs.getInt("tasbih_digital_count_$tasbihId", 0).coerceIn(0, safeRoundSize - 1),
            completedRounds = prefs.getInt("tasbih_digital_rounds_$tasbihId", 0).coerceAtLeast(0)
        )
    } else {
        val safeTotal = fallbackRoomTotal.coerceAtLeast(0)
        DigitalTasbihProgress(
            currentCount = safeTotal % safeRoundSize,
            completedRounds = safeTotal / safeRoundSize
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TasbihScreen(
    viewModel: IslamicViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val appLang by viewModel.appLanguage.collectAsState()
    val tasbihsList by viewModel.allTasbihs.collectAsState(emptyList())
    val dhikrReminderEnabled by viewModel.dhikrReminderEnabled.collectAsState()
    val dhikrIntervalMinutes by viewModel.dhikrIntervalMinutes.collectAsState()
    val dhikrSelectedIds by viewModel.dhikrSelectedIds.collectAsState()

    val context = LocalContext.current
    val sharedPrefs = remember(context) {
        context.getSharedPreferences(PREF_FILE_DIGITAL_TASBIH, Context.MODE_PRIVATE)
    }

    var activeTasbih by remember { mutableStateOf<Tasbih?>(null) }
    var currentCount by remember { mutableIntStateOf(0) }
    var completedRounds by remember { mutableIntStateOf(0) }
    var lastLoadedTasbihId by remember { mutableIntStateOf(-1) }
    var roundFlashToken by remember { mutableIntStateOf(0) }

    var showAddDialog by remember { mutableStateOf(false) }
    var showResetConfirmDialog by remember { mutableStateOf(false) }
    var showVoiceDhikrDialog by remember { mutableStateOf(false) }
    var soundEnabled by remember {
        mutableStateOf(sharedPrefs.getBoolean("tasbih_bead_sound", true))
    }

    fun selectTasbih(t: Tasbih) {
        activeTasbih = t
        lastLoadedTasbihId = t.id
        val saved = loadDigitalTasbihState(sharedPrefs, t.id, t.count, DIGITAL_TASBIH_ROUND_SIZE)
        currentCount = saved.currentCount
        completedRounds = saved.completedRounds
        sharedPrefs.edit().putInt("last_active_tasbih_id", t.id).apply()
    }

    LaunchedEffect(tasbihsList) {
        val savedId = sharedPrefs.getInt("last_active_tasbih_id", -1)
        if (activeTasbih == null && tasbihsList.isNotEmpty()) {
            val initial = tasbihsList.find { it.id == savedId } ?: tasbihsList.first()
            selectTasbih(initial)
        } else if (activeTasbih != null) {
            val updated = tasbihsList.find { it.id == activeTasbih!!.id }
            if (updated != null) {
                activeTasbih = updated
                if (updated.id != lastLoadedTasbihId) {
                    selectTasbih(updated)
                }
            } else if (tasbihsList.isNotEmpty()) {
                selectTasbih(tasbihsList.first())
            }
        }
    }

    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_tasbih_digital_bg)
    } else {
        null
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(DigitalTasbihPalette.DeepNavyBg)
    ) {
        // Full-bleed royal midnight-blue silk, mosque arch & serene glowing domes background
        AsyncImage(
            model = R.drawable.img_tasbih_digital_bg,
            contentDescription = null,
            placeholder = previewPainter,
            error = previewPainter,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Gentle upper scrim so Arabic/Amharic/English text and tabs pop crisply on any screen
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xA6020A22),
                            Color(0x45030D2B),
                            Color.Transparent
                        )
                    )
                )
        )

        // Responsive screen layout preserving all existing controls & centering the digital device cleanly
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
        ) {
            val screenHeight = maxHeight
            val isCompactHeight = screenHeight < 640.dp
            val scrollState = rememberScrollState()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .let { if (isCompactHeight) it.verticalScroll(scrollState) else it }
                    .padding(horizontal = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Top Bar (Back, Title, Reset with confirmation, Delete custom, Add +)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = DigitalTasbihPalette.TextPrimary
                        )
                    }
                    Text(
                        text = IslamicTranslations.get("tasbih", appLang),
                        color = DigitalTasbihPalette.TextPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 19.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    activeTasbih?.let { t ->
                        IconButton(
                            onClick = { showResetConfirmDialog = true },
                            modifier = Modifier.testTag("tasbih_reset_button")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Refresh,
                                contentDescription = IslamicTranslations.get("reset", appLang),
                                tint = DigitalTasbihPalette.TextSecondary
                            )
                        }
                        if (!defaultTasbihNames.contains(t.name)) {
                            IconButton(
                                onClick = {
                                    sharedPrefs.edit()
                                        .remove("tasbih_digital_count_${t.id}")
                                        .remove("tasbih_digital_rounds_${t.id}")
                                        .remove("tasbih_digital_saved_${t.id}")
                                        .apply()
                                    viewModel.removeTasbih(t.id)
                                    activeTasbih = null
                                },
                                modifier = Modifier.testTag("tasbih_delete_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.DeleteOutline,
                                    contentDescription = if (appLang == "am") "አጥፋ" else "Delete",
                                    tint = DigitalTasbihPalette.DangerSoft
                                )
                            }
                        }
                    }
                    IconButton(
                        onClick = { showAddDialog = true },
                        modifier = Modifier.testTag("tasbih_add_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = IslamicTranslations.get("add_tasbih", appLang),
                            tint = DigitalTasbihPalette.TextPrimary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(if (isCompactHeight) 2.dp else 4.dp))

                // Voice Dhikr Reminder (40) Card — preserved identically
                val activeDhikrCount = if (dhikrSelectedIds.isEmpty()) {
                    com.example.data.DhikrLibrary.allDhikr.size
                } else {
                    dhikrSelectedIds.size
                }
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 560.dp)
                        .clickable { showVoiceDhikrDialog = true },
                    shape = RoundedCornerShape(16.dp),
                    color = DigitalTasbihPalette.GlassCard,
                    border = BorderStroke(1.dp, DigitalTasbihPalette.ElectricBlueSoft)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = if (isCompactHeight) 6.dp else 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(Color(0xFF0A3A8A), Color(0xFF072357))
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.RecordVoiceOver,
                                contentDescription = null,
                                tint = DigitalTasbihPalette.TextPrimary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = when (appLang) {
                                    "am" -> "በድምፅ ዚክር ማስታወሻ (40)"
                                    "ar" -> "تذكير الذكر بالصوت (40)"
                                    else -> "Voice Dhikr Reminder (40)"
                                },
                                color = DigitalTasbihPalette.TextPrimary,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.5.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = when {
                                    dhikrReminderEnabled && appLang == "am" -> "የሰው ድምፅ • በየ $dhikrIntervalMinutes ደቂቃ ($activeDhikrCount)"
                                    dhikrReminderEnabled -> "Human voice • Every $dhikrIntervalMinutes min ($activeDhikrCount)"
                                    appLang == "am" -> "40 ትክክለኛ የሰው ድምፅ ዚክሮች (ኦፍላይን)"
                                    else -> "40 real human-voice Azkar (Offline)"
                                },
                                color = DigitalTasbihPalette.TextSecondary,
                                fontSize = 11.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Switch(
                            checked = dhikrReminderEnabled,
                            onCheckedChange = { viewModel.setDhikrReminderEnabled(it) },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = DigitalTasbihPalette.TextPrimary,
                                checkedTrackColor = DigitalTasbihPalette.ElectricBlue,
                                uncheckedThumbColor = DigitalTasbihPalette.SilverMid,
                                uncheckedTrackColor = Color(0xFF091B3E),
                                uncheckedBorderColor = DigitalTasbihPalette.ElectricBlueSoft
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(2.dp))

                // Dhikr Selector Tabs — preserved identically
                if (tasbihsList.isNotEmpty()) {
                    val selectedIdx = tasbihsList.indexOfFirst { it.id == activeTasbih?.id }.coerceAtLeast(0)
                    ScrollableTabRow(
                        selectedTabIndex = selectedIdx,
                        containerColor = Color.Transparent,
                        contentColor = DigitalTasbihPalette.TextPrimary,
                        edgePadding = 4.dp,
                        divider = {},
                        indicator = { tabPositions ->
                            if (selectedIdx in tabPositions.indices) {
                                TabRowDefaults.SecondaryIndicator(
                                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedIdx]),
                                    height = 2.5.dp,
                                    color = DigitalTasbihPalette.ElectricBlue
                                )
                            }
                        }
                    ) {
                        tasbihsList.forEach { t ->
                            val isSelected = activeTasbih?.id == t.id
                            Tab(
                                selected = isSelected,
                                onClick = { selectTasbih(t) },
                                text = {
                                    Text(
                                        text = t.name,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        fontSize = 13.sp,
                                        maxLines = 1
                                    )
                                },
                                selectedContentColor = DigitalTasbihPalette.TextPrimary,
                                unselectedContentColor = DigitalTasbihPalette.TextSecondary
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(if (isCompactHeight) 4.dp else 6.dp))

                // Main Glowing Electric-Blue Dhikr Card — Arabic, Amharic, English & Audio Listen preserved identically
                activeTasbih?.let { t ->
                    val details = getDhikrDetails(t.name)
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 560.dp),
                        shape = RoundedCornerShape(20.dp),
                        color = DigitalTasbihPalette.GlassCardStrong,
                        border = BorderStroke(1.4.dp, DigitalTasbihPalette.ElectricBlue)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    horizontal = 16.dp,
                                    vertical = if (isCompactHeight) 8.dp else 12.dp
                                ),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Text(
                                text = details.arabic,
                                color = DigitalTasbihPalette.TextPrimary,
                                fontSize = if (isCompactHeight) 26.sp else 31.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                fontFamily = QuranArabicFontFamily
                            )
                            Text(
                                text = if (details.amharicMeaning.isNotEmpty()) {
                                    "${details.amharicTranslit} • ${details.amharicMeaning}"
                                } else {
                                    details.amharicTranslit
                                },
                                color = DigitalTasbihPalette.TextPrimary,
                                fontSize = if (isCompactHeight) 12.sp else 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            if (details.english.isNotEmpty()) {
                                Text(
                                    text = details.english,
                                    color = DigitalTasbihPalette.GoldEnglish,
                                    fontSize = if (isCompactHeight) 14.sp else 15.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            Spacer(modifier = Modifier.height(1.dp))
                            OutlinedButton(
                                onClick = {
                                    val libMatch = com.example.data.DhikrLibrary.findByName(t.name)
                                    viewModel.speakDhikrNow(libMatch?.id)
                                },
                                border = BorderStroke(1.2.dp, DigitalTasbihPalette.ElectricBlue),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    containerColor = Color(0x8804122E),
                                    contentColor = DigitalTasbihPalette.TextPrimary
                                ),
                                shape = RoundedCornerShape(12.dp),
                                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 0.dp),
                                modifier = Modifier.heightIn(min = 48.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                                    contentDescription = "Listen",
                                    tint = DigitalTasbihPalette.ElectricBlue,
                                    modifier = Modifier.size(19.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (appLang == "am") "በድምፅ አዳምጥ" else "Listen",
                                    color = DigitalTasbihPalette.TextPrimary,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(if (isCompactHeight) 6.dp else 10.dp))

                // Compact status bar: Completed Rounds badge + Total count + Sound toggle button
                val totalCount = completedRounds * DIGITAL_TASBIH_ROUND_SIZE + currentCount
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 520.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = DigitalTasbihPalette.GlassCardStrong,
                        border = BorderStroke(1.dp, DigitalTasbihPalette.ElectricBlue),
                        modifier = Modifier.testTag("tasbih_rounds_badge")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = when (appLang) {
                                    "am" -> "ዙሮች"
                                    "ar" -> "الدورات"
                                    else -> "Rounds"
                                },
                                color = DigitalTasbihPalette.TextSecondary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = completedRounds.toString(),
                                color = DigitalTasbihPalette.GoldEnglish,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.ExtraBold,
                                fontFamily = FontFamily.Monospace,
                                modifier = Modifier.testTag("tasbih_rounds_value")
                            )
                            Text(
                                text = "•",
                                color = DigitalTasbihPalette.ElectricBlueSoft,
                                fontSize = 12.sp
                            )
                            Text(
                                text = "$currentCount / $DIGITAL_TASBIH_ROUND_SIZE",
                                color = DigitalTasbihPalette.TextPrimary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (totalCount > 0) {
                            Surface(
                                shape = RoundedCornerShape(999.dp),
                                color = DigitalTasbihPalette.GlassCard,
                                border = BorderStroke(1.dp, DigitalTasbihPalette.ElectricBlueSoft)
                            ) {
                                Text(
                                    text = when (appLang) {
                                        "am" -> "ጠቅላላ: $totalCount"
                                        "ar" -> "المجموع: $totalCount"
                                        else -> "Total: $totalCount"
                                    },
                                    color = DigitalTasbihPalette.TextSecondary,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    fontFamily = FontFamily.Monospace,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }

                        Surface(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .clickable {
                                    val next = !soundEnabled
                                    soundEnabled = next
                                    sharedPrefs.edit().putBoolean("tasbih_bead_sound", next).apply()
                                }
                                .testTag("tasbih_sound_toggle"),
                            shape = CircleShape,
                            color = DigitalTasbihPalette.GlassCardStrong,
                            border = BorderStroke(1.2.dp, DigitalTasbihPalette.ElectricBlue)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = if (soundEnabled) {
                                        Icons.AutoMirrored.Filled.VolumeUp
                                    } else {
                                        Icons.AutoMirrored.Filled.VolumeOff
                                    },
                                    contentDescription = when (appLang) {
                                        "am" -> if (soundEnabled) "የአዝራር ድምፅ አጥፋ" else "የአዝራር ድምፅ አብራ"
                                        "ar" -> if (soundEnabled) "إيقاف صوت الزر" else "تشغيل صوت الزر"
                                        else -> if (soundEnabled) "Mute click sound" else "Enable click sound"
                                    },
                                    tint = if (soundEnabled) {
                                        DigitalTasbihPalette.ElectricBlue
                                    } else {
                                        DigitalTasbihPalette.TextSecondary
                                    },
                                    modifier = Modifier.size(21.dp)
                                )
                            }
                        }
                    }
                }

                // Centered realistic physical digital finger Tasbih counter — responsive, never cut off
                activeTasbih?.let { t ->
                    val deviceContainerModifier = if (isCompactHeight) {
                        Modifier
                            .fillMaxWidth()
                            .height(330.dp)
                            .padding(vertical = 8.dp)
                    } else {
                        Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(top = 4.dp, bottom = 10.dp)
                    }

                    DigitalFingerTasbihCounter(
                        count = currentCount,
                        completedRounds = completedRounds,
                        appLang = appLang,
                        soundEnabled = soundEnabled,
                        roundFlashToken = roundFlashToken,
                        onCountPress = {
                            val (nextState, completedRound) = advanceDigitalTasbih(
                                currentCount = currentCount,
                                completedRounds = completedRounds,
                                roundSize = DIGITAL_TASBIH_ROUND_SIZE
                            )
                            currentCount = nextState.currentCount
                            completedRounds = nextState.completedRounds
                            if (completedRound) {
                                roundFlashToken += 1
                            }
                            saveDigitalTasbihState(
                                prefs = sharedPrefs,
                                tasbihId = t.id,
                                currentCount = nextState.currentCount,
                                completedRounds = nextState.completedRounds
                            )
                            val newTotal = nextState.completedRounds * DIGITAL_TASBIH_ROUND_SIZE + nextState.currentCount
                            viewModel.updateTasbihCount(t, newTotal)
                        },
                        onResetPress = { showResetConfirmDialog = true },
                        modifier = deviceContainerModifier
                    )
                } ?: Spacer(modifier = Modifier.weight(1f))
            }
        }
    }

    // Reset Confirmation Dialog (exact requested Amharic prompt: "ቆጠራው ይጥፋ?")
    if (showResetConfirmDialog) {
        activeTasbih?.let { t ->
            AlertDialog(
                onDismissRequest = { showResetConfirmDialog = false },
                containerColor = Color(0xFF071A40),
                modifier = Modifier.testTag("tasbih_reset_dialog"),
                title = {
                    Text(
                        text = TASBIH_RESET_CONFIRMATION_AMHARIC,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = DigitalTasbihPalette.TextPrimary
                    )
                },
                text = {
                    Text(
                        text = when (appLang) {
                            "am" -> "የአሁኑ ቆጠራ (${formatDigitalLcdDigits(currentCount)}) እና የተጠናቀቁ ዙሮች ($completedRounds) ወደ 0000 ይመለሳሉ።"
                            "ar" -> "سيتم تصفير العداد الحالي (${formatDigitalLcdDigits(currentCount)}) والدورات المكتملة ($completedRounds)."
                            else -> "Current count (${formatDigitalLcdDigits(currentCount)}) and completed rounds ($completedRounds) will reset to 0000."
                        },
                        color = DigitalTasbihPalette.TextSecondary,
                        fontSize = 14.sp
                    )
                },
                confirmButton = {
                    Button(
                        onClick = {
                            currentCount = 0
                            completedRounds = 0
                            saveDigitalTasbihState(
                                prefs = sharedPrefs,
                                tasbihId = t.id,
                                currentCount = 0,
                                completedRounds = 0
                            )
                            viewModel.resetTasbih(t)
                            showResetConfirmDialog = false
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = DigitalTasbihPalette.DangerSoft,
                            contentColor = DigitalTasbihPalette.DeepNavyBg
                        ),
                        modifier = Modifier.testTag("tasbih_reset_confirm_button")
                    ) {
                        Text(
                            text = when (appLang) {
                                "am" -> "አዎ፣ አጥፋ"
                                "ar" -> "نعم، تصفير"
                                else -> "Reset"
                            },
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = { showResetConfirmDialog = false },
                        modifier = Modifier.testTag("tasbih_reset_cancel_button")
                    ) {
                        Text(
                            text = when (appLang) {
                                "am" -> "ሰርዝ"
                                "ar" -> "إلغاء"
                                else -> "Cancel"
                            },
                            color = DigitalTasbihPalette.TextSecondary
                        )
                    }
                }
            )
        }
    }

    if (showAddDialog) {
        var dhikrName by remember { mutableStateOf("") }
        var targetCountStr by remember { mutableStateOf("33") }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            containerColor = Color(0xFF071A40),
            title = {
                Text(
                    text = IslamicTranslations.get("add_tasbih", appLang),
                    fontWeight = FontWeight.Bold,
                    color = DigitalTasbihPalette.TextPrimary
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = dhikrName,
                        onValueChange = { dhikrName = it },
                        label = { Text(IslamicTranslations.get("tasbih_name", appLang)) },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = DigitalTasbihPalette.TextPrimary,
                            unfocusedTextColor = DigitalTasbihPalette.TextPrimary,
                            focusedBorderColor = DigitalTasbihPalette.ElectricBlue,
                            unfocusedBorderColor = DigitalTasbihPalette.ElectricBlueSoft,
                            focusedLabelColor = DigitalTasbihPalette.ElectricBlue,
                            unfocusedLabelColor = DigitalTasbihPalette.TextSecondary
                        )
                    )
                    OutlinedTextField(
                        value = targetCountStr,
                        onValueChange = { targetCountStr = it },
                        label = { Text(IslamicTranslations.get("tasbih_target", appLang)) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = DigitalTasbihPalette.TextPrimary,
                            unfocusedTextColor = DigitalTasbihPalette.TextPrimary,
                            focusedBorderColor = DigitalTasbihPalette.ElectricBlue,
                            unfocusedBorderColor = DigitalTasbihPalette.ElectricBlueSoft,
                            focusedLabelColor = DigitalTasbihPalette.ElectricBlue,
                            unfocusedLabelColor = DigitalTasbihPalette.TextSecondary
                        )
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val target = (targetCountStr.toIntOrNull() ?: 33).coerceAtLeast(1)
                        if (dhikrName.isNotBlank()) {
                            viewModel.addCustomTasbih(dhikrName.trim(), target)
                        }
                        showAddDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = DigitalTasbihPalette.ElectricBlue,
                        contentColor = DigitalTasbihPalette.DeepNavyBg
                    )
                ) {
                    Text(IslamicTranslations.get("save", appLang), fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text(
                        text = if (appLang == "am") "ሰርዝ" else "Cancel",
                        color = DigitalTasbihPalette.TextSecondary
                    )
                }
            }
        )
    }

    if (showVoiceDhikrDialog) {
        DhikrReminderDialog(
            viewModel = viewModel,
            onDismiss = { showVoiceDhikrDialog = false }
        )
    }
}

private val defaultTasbihNames = setOf(
    "Subhanallah",
    "Alhamdulillah",
    "Allahu Akbar",
    "La ilaha illa Allah",
    "Astaghfirullah",
    "Subhanallahi wa bihamdihi",
    "La hawla wa la quwwata illa billah",
    "Allahumma Salli ala Muhammad"
)

data class DhikrDetails(
    val arabic: String,
    val amharicTranslit: String,
    val amharicMeaning: String,
    val english: String
)

val dhikrDetailsMap = mapOf(
    "Subhanallah" to DhikrDetails(
        arabic = "سُبْحَانَ اللَّهِ",
        amharicTranslit = "ሱብሐነላህ",
        amharicMeaning = "ጥራት ለአላህ ይገባው",
        english = "Glory be to Allah"
    ),
    "Alhamdulillah" to DhikrDetails(
        arabic = "الْحَمْدُ لِلَّهِ",
        amharicTranslit = "አልሐምዱሊላህ",
        amharicMeaning = "ምስጋና ለአላህ ይገባው",
        english = "Praise be to Allah"
    ),
    "Allahu Akbar" to DhikrDetails(
        arabic = "اللَّهُ أَكْبَرُ",
        amharicTranslit = "አላሁ አክበር",
        amharicMeaning = "አላህ ታላቅ ነው",
        english = "Allah is the Greatest"
    ),
    "La ilaha illa Allah" to DhikrDetails(
        arabic = "لَا إِلَٰهَ إِلَّا اللَّهُ",
        amharicTranslit = "ላ ኢላሀ ኢለላህ",
        amharicMeaning = "ከአላህ በስተቀር በእውነት የሚመለክ አምላክ የለም",
        english = "There is no deity but Allah"
    ),
    "Astaghfirullah" to DhikrDetails(
        arabic = "أَسْتَغْفِرُ اللَّهَ",
        amharicTranslit = "አስተግፊሩላህ",
        amharicMeaning = "አላህን ምህረት እጠይቃለሁ",
        english = "I seek forgiveness from Allah"
    ),
    "Subhanallahi wa bihamdihi" to DhikrDetails(
        arabic = "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ",
        amharicTranslit = "ሱብሐነላሂ ወቢሐምዲሂ",
        amharicMeaning = "ጥራት ለአላህ ይገባው ምስጋናም ለእሱ ይሁን",
        english = "Glory be to Allah and Praise is to Him"
    ),
    "La hawla wa la quwwata illa billah" to DhikrDetails(
        arabic = "لَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ",
        amharicTranslit = "ላ ሐውለ ወላ ቁወተ ኢላ ቢላህ",
        amharicMeaning = "ምንም ብልሃትም ሆነ ኃይል የለም በአላህ ቢሆን እንጂ",
        english = "There is no power nor strength except by Allah"
    ),
    "Allahumma Salli ala Muhammad" to DhikrDetails(
        arabic = "اللَّهُمَّ صَلِّ عَلَىٰ مُحَمَّدٍ",
        amharicTranslit = "አላሁመ ሰሊ አላ ሙሐመድ",
        amharicMeaning = "አላህ ሆይ! በሙሐመድ ላይ እዝነትህንና በረከትህን አውርድ",
        english = "O Allah, send blessings upon Muhammad"
    )
)

fun getDhikrDetails(name: String): DhikrDetails {
    dhikrDetailsMap[name]?.let { return it }
    val libItem = com.example.data.DhikrLibrary.findByName(name)
    if (libItem != null) {
        return DhikrDetails(
            arabic = libItem.arabic,
            amharicTranslit = libItem.amharicTranslit,
            amharicMeaning = libItem.amharicMeaning,
            english = libItem.englishMeaning
        )
    }
    return DhikrDetails(
        arabic = "ذِكْرُ اللَّهِ",
        amharicTranslit = name,
        amharicMeaning = "",
        english = ""
    )
}
