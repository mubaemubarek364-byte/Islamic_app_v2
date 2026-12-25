package com.example.ui.screens

import android.content.Context
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Tasbih
import com.example.ui.IslamicViewModel
import com.example.ui.theme.QuranArabicFontFamily
import com.example.ui.theme.SanctuaryBackdrop
import com.example.ui.theme.SanctuaryPalette
import com.example.ui.translation.IslamicTranslations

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
    val sharedPrefs = remember(context) { context.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE) }

    var activeTasbih by remember { mutableStateOf<Tasbih?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }
    var showVoiceDhikrDialog by remember { mutableStateOf(false) }

    LaunchedEffect(tasbihsList) {
        val savedId = sharedPrefs.getInt("last_active_tasbih_id", -1)
        if (activeTasbih == null && tasbihsList.isNotEmpty()) {
            activeTasbih = tasbihsList.find { it.id == savedId } ?: tasbihsList.first()
        } else if (activeTasbih != null) {
            val updated = tasbihsList.find { it.id == activeTasbih!!.id }
            if (updated != null) activeTasbih = updated
            else if (tasbihsList.isNotEmpty()) activeTasbih = tasbihsList.first()
        }
    }

    Scaffold(
        containerColor = SanctuaryPalette.DeepNight,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = IslamicTranslations.get("tasbih", appLang),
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
                actions = {
                    IconButton(onClick = { showAddDialog = true }) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = IslamicTranslations.get("add_tasbih", appLang),
                            tint = SanctuaryPalette.GoldBright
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
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                // Periodic Voice Dhikr Reminder Card (40 authentic Dhikr)
                val activeDhikrCount = if (dhikrSelectedIds.isEmpty()) com.example.data.DhikrLibrary.allDhikr.size else dhikrSelectedIds.size
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showVoiceDhikrDialog = true },
                    shape = RoundedCornerShape(18.dp),
                    color = SanctuaryPalette.Surface,
                    border = BorderStroke(1.dp, if (dhikrReminderEnabled) SanctuaryPalette.Gold else SanctuaryPalette.GoldBorderStrong)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(SanctuaryPalette.GoldSubtleBg),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.RecordVoiceOver,
                                contentDescription = null,
                                tint = SanctuaryPalette.GoldBright,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = when (appLang) {
                                    "am" -> "በድምፅ ዚክር ማስታወሻ (40 ዚክር)"
                                    "ar" -> "تذكير الذكر بالصوت (40 ذكر)"
                                    else -> "Voice Dhikr Reminder (40)"
                                },
                                color = SanctuaryPalette.GoldBright,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            Text(
                                text = when {
                                    dhikrReminderEnabled && appLang == "am" -> "የሰው ድምፅ • በየ $dhikrIntervalMinutes ደቂቃ ($activeDhikrCount)"
                                    dhikrReminderEnabled -> "Human voice • Every $dhikrIntervalMinutes min ($activeDhikrCount)"
                                    appLang == "am" -> "40 ትክክለኛ የሰው ድምፅ ዚክሮች (ኦፍላይን)"
                                    else -> "40 real human-voice Azkar (Offline)"
                                },
                                color = SanctuaryPalette.TextSecondary,
                                fontSize = 11.5.sp
                            )
                        }
                        Switch(
                            checked = dhikrReminderEnabled,
                            onCheckedChange = { viewModel.setDhikrReminderEnabled(it) },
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

                // Dhikr Selector Tabs
                if (tasbihsList.isNotEmpty()) {
                    ScrollableTabRow(
                        selectedTabIndex = tasbihsList.indexOfFirst { it.id == activeTasbih?.id }.coerceAtLeast(0),
                        containerColor = Color.Transparent,
                        contentColor = SanctuaryPalette.GoldBright,
                        edgePadding = 4.dp,
                        divider = {}
                    ) {
                        tasbihsList.forEach { t ->
                            val isSelected = activeTasbih?.id == t.id
                            Tab(
                                selected = isSelected,
                                onClick = {
                                    activeTasbih = t
                                    sharedPrefs.edit().putInt("last_active_tasbih_id", t.id).apply()
                                },
                                text = {
                                    Text(
                                        text = t.name,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        fontSize = 13.sp
                                    )
                                },
                                selectedContentColor = SanctuaryPalette.GoldBright,
                                unselectedContentColor = SanctuaryPalette.TextSecondary
                            )
                        }
                    }
                }

                activeTasbih?.let { t ->
                    val details = getDhikrDetails(t.name)
                    val progress = if (t.target > 0) (t.count.toFloat() / t.target).coerceIn(0f, 1f) else 0f

                    // Royal Sanctuary Dhikr Card
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        color = SanctuaryPalette.Surface,
                        border = BorderStroke(1.2.dp, SanctuaryPalette.GoldBorderStrong)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = details.arabic,
                                color = SanctuaryPalette.GoldSoft,
                                fontSize = 34.sp,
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
                                color = SanctuaryPalette.TextPrimary,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center
                            )
                            if (details.english.isNotEmpty()) {
                                Text(
                                    text = details.english,
                                    color = SanctuaryPalette.TextSecondary,
                                    fontSize = 13.sp,
                                    textAlign = TextAlign.Center
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            OutlinedButton(
                                onClick = {
                                    val libMatch = com.example.data.DhikrLibrary.findByName(t.name)
                                    viewModel.speakDhikrNow(libMatch?.id)
                                },
                                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.heightIn(min = 48.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.VolumeUp,
                                    contentDescription = "Listen",
                                    tint = SanctuaryPalette.GoldBright,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (appLang == "am") "በድምፅ አዳምጥ" else "Listen",
                                    color = SanctuaryPalette.GoldBright,
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }

                    // Count & Target Display
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(16.dp),
                            color = SanctuaryPalette.Surface,
                            border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = when (appLang) {
                                        "am" -> "ቆጠራ"
                                        "ar" -> "العدد"
                                        else -> "Count"
                                    },
                                    fontSize = 12.sp,
                                    color = SanctuaryPalette.TextSecondary
                                )
                                Text(
                                    text = t.count.toString(),
                                    fontSize = 32.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    fontFamily = FontFamily.Monospace,
                                    color = SanctuaryPalette.GoldBright
                                )
                            }
                        }

                        Surface(
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(16.dp),
                            color = SanctuaryPalette.Surface,
                            border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder)
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = when (appLang) {
                                        "am" -> "ግብ"
                                        "ar" -> "الهدف"
                                        else -> "Target"
                                    },
                                    fontSize = 12.sp,
                                    color = SanctuaryPalette.TextSecondary
                                )
                                Text(
                                    text = "${t.target}  (${(progress * 100).toInt()}%)",
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold,
                                    fontFamily = FontFamily.Monospace,
                                    color = SanctuaryPalette.TextPrimary,
                                    modifier = Modifier.padding(top = 6.dp)
                                )
                            }
                        }
                    }

                    // Luminous Golden Ring + Sculpted Emerald Tap Medallion
                    val haptic = LocalHapticFeedback.current
                    Box(
                        modifier = Modifier
                            .size(216.dp)
                            .padding(6.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val strokeWidth = 10.dp.toPx()
                            drawArc(
                                color = Color(0xFF1A4F3D),
                                startAngle = 0f,
                                sweepAngle = 360f,
                                useCenter = false,
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                            )
                            drawArc(
                                color = Color(0xFFF0D483),
                                startAngle = -90f,
                                sweepAngle = 360f * progress,
                                useCenter = false,
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                            )
                        }

                        Box(
                            modifier = Modifier
                                .size(170.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.radialGradient(
                                        colors = listOf(SanctuaryPalette.SurfaceActive, SanctuaryPalette.DeepNight)
                                    )
                                )
                                .border(2.dp, SanctuaryPalette.Gold, CircleShape)
                                .clickable {
                                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                    viewModel.incrementTasbih(t)
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    imageVector = Icons.Default.TouchApp,
                                    contentDescription = "Count",
                                    tint = SanctuaryPalette.GoldBright,
                                    modifier = Modifier.size(40.dp)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = when (appLang) {
                                        "am" -> "ንካ"
                                        "ar" -> "اضغط"
                                        else -> "TAP"
                                    },
                                    color = SanctuaryPalette.GoldSoft,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.5.sp
                                )
                            }
                        }
                    }

                    // Bottom Action Buttons
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 4.dp, bottom = 14.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = { viewModel.resetTasbih(t) },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 50.dp),
                            border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = SanctuaryPalette.GoldBright),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(IslamicTranslations.get("reset", appLang), fontWeight = FontWeight.SemiBold)
                        }

                        if (!defaultTasbihNames.contains(t.name)) {
                            OutlinedButton(
                                onClick = {
                                    viewModel.removeTasbih(t.id)
                                    activeTasbih = null
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 50.dp),
                                border = BorderStroke(1.dp, SanctuaryPalette.Danger.copy(alpha = 0.7f)),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = SanctuaryPalette.Danger),
                                shape = RoundedCornerShape(14.dp)
                            ) {
                                Icon(Icons.Default.DeleteOutline, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = when (appLang) {
                                        "am" -> "አጥፋ"
                                        "ar" -> "حذف"
                                        else -> "Delete"
                                    },
                                    fontWeight = FontWeight.SemiBold
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        var dhikrName by remember { mutableStateOf("") }
        var targetCountStr by remember { mutableStateOf("33") }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            containerColor = SanctuaryPalette.Surface,
            title = {
                Text(
                    text = IslamicTranslations.get("add_tasbih", appLang),
                    fontWeight = FontWeight.Bold,
                    color = SanctuaryPalette.GoldBright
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
                            focusedTextColor = SanctuaryPalette.TextPrimary,
                            unfocusedTextColor = SanctuaryPalette.TextPrimary,
                            focusedBorderColor = SanctuaryPalette.Gold,
                            unfocusedBorderColor = SanctuaryPalette.GoldBorder,
                            focusedLabelColor = SanctuaryPalette.GoldBright,
                            unfocusedLabelColor = SanctuaryPalette.TextSecondary
                        )
                    )
                    OutlinedTextField(
                        value = targetCountStr,
                        onValueChange = { targetCountStr = it },
                        label = { Text(IslamicTranslations.get("tasbih_target", appLang)) },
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
                        val target = (targetCountStr.toIntOrNull() ?: 33).coerceAtLeast(1)
                        if (dhikrName.isNotBlank()) {
                            viewModel.addCustomTasbih(dhikrName.trim(), target)
                        }
                        showAddDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SanctuaryPalette.Gold,
                        contentColor = SanctuaryPalette.TextOnGold
                    )
                ) {
                    Text(IslamicTranslations.get("save", appLang), fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text(
                        text = if (appLang == "am") "ሰርዝ" else "Cancel",
                        color = SanctuaryPalette.TextSecondary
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
