package com.example.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PrayerTimesCalculator
import com.example.ui.IslamicViewModel
import com.example.ui.translation.IslamicTranslations
import com.example.util.AppSharer
import kotlinx.coroutines.launch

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
    val asrEqamaWait by viewModel.asrEqamaWait.collectAsState()
    val maghribEqamaWait by viewModel.maghribEqamaWait.collectAsState()
    val ishaEqamaWait by viewModel.ishaEqamaWait.collectAsState()

    val selectedMuazzinIndex by viewModel.selectedMuazzinIndex.collectAsState()
    val selectedIqamahSoundIndex by viewModel.selectedIqamahSoundIndex.collectAsState()
    val isIqamahPlaying by viewModel.isIqamahPlaying.collectAsState()

    var showPresetDialog by remember { mutableStateOf(false) }
    var showCustomDialog by remember { mutableStateOf(false) }
    var showMethodDialog by remember { mutableStateOf(false) }

    // ACCORDION EXPANSION STATE: Highly organized UI to prevent "scattered/messy" (zeberekrek) settings
    var isLanguageExpanded by remember { mutableStateOf(false) }
    var isLocationExpanded by remember { mutableStateOf(false) }
    var isAdhanExpanded by remember { mutableStateOf(false) }
    var isIqamahSoundExpanded by remember { mutableStateOf(false) }
    var isPrayerTimesExpanded by remember { mutableStateOf(true) } // Keep the unified section open by default
    var isCalcExpanded by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var isSharingApk by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        text = IslamicTranslations.get("settings", appLang),
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    ) 
                },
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
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFFF7F5F0)) // Warm soft neutral background
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp)
        ) {
            
            // 1. DYNAMIC SUMMARY HEADBOARD (Quick View status chips)
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.5.dp, Color(0xFFE5DEC9))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = if (appLang == "am") "የአሁኑ ቅንብሮች ማጠቃለያ" else "CURRENT SETTINGS SUMMARY",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF7F5F3F),
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        
                        // Column of row chips
                        Column(
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(modifier = Modifier.weight(1f)) {
                                    StatusChip(
                                        label = when (appLang) {
                                            "am" -> "አማርኛ"
                                            "ar" -> "العربية"
                                            else -> "English"
                                        },
                                        icon = Icons.Default.Language,
                                        iconColor = Color(0xFFB58D3D),
                                        bgColor = Color(0xFFFFF9EE),
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                                Box(modifier = Modifier.weight(1f)) {
                                    StatusChip(
                                        label = locationName,
                                        icon = Icons.Default.LocationOn,
                                        iconColor = Color(0xFF1E88E5),
                                        bgColor = Color(0xFFF0F6FA),
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box(modifier = Modifier.weight(1f)) {
                                    StatusChip(
                                        label = currentMethod.name,
                                        icon = Icons.Default.CompassCalibration,
                                        iconColor = Color(0xFF7C4DFF),
                                        bgColor = Color(0xFFF9F5FF),
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                                Box(modifier = Modifier.weight(1f)) {
                                    StatusChip(
                                        label = if (autoAdhanEnabled) {
                                            if (appLang == "am") "አዛን፡ የበራ" else "Adhan: ON"
                                        } else {
                                            if (appLang == "am") "አዛን፡ የጠፋ" else "Adhan: OFF"
                                        },
                                        icon = if (autoAdhanEnabled) Icons.Default.VolumeUp else Icons.Default.VolumeOff,
                                        iconColor = if (autoAdhanEnabled) Color(0xFF2E7D32) else Color(0xFFC62828),
                                        bgColor = if (autoAdhanEnabled) Color(0xFFE8F5E9) else Color(0xFFFFEBEE),
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 2. LANGUAGE SETTINGS (Warm Gold/Amber theme)
            item {
                ExpandableSettingsCard(
                    title = IslamicTranslations.get("language", appLang),
                    icon = Icons.Default.Language,
                    iconColor = Color(0xFFB58D3D),
                    cardBg = Color(0xFFFFF9EE),
                    borderStroke = BorderStroke(1.2.dp, Color(0xFFF5D6A5)),
                    isExpanded = isLanguageExpanded,
                    onToggleExpand = { isLanguageExpanded = !isLanguageExpanded }
                ) {
                    Column(modifier = Modifier.padding(bottom = 8.dp)) {
                        LanguageOption(
                            title = "አማርኛ (Amharic)",
                            isSelected = appLang == "am",
                            onClick = { viewModel.setLanguage("am") },
                            accentColor = Color(0xFFB58D3D)
                        )
                        Divider(color = Color(0xFFF5D6A5).copy(alpha = 0.5f))
                        LanguageOption(
                            title = "العربية (Arabic)",
                            isSelected = appLang == "ar",
                            onClick = { viewModel.setLanguage("ar") },
                            accentColor = Color(0xFFB58D3D)
                        )
                        Divider(color = Color(0xFFF5D6A5).copy(alpha = 0.5f))
                        LanguageOption(
                            title = "English",
                            isSelected = appLang == "en",
                            onClick = { viewModel.setLanguage("en") },
                            accentColor = Color(0xFFB58D3D)
                        )
                    }
                }
            }

            // 3. LOCATION SETTINGS (Ocean Breeze Sky Blue Theme)
            item {
                ExpandableSettingsCard(
                    title = IslamicTranslations.get("location", appLang),
                    icon = Icons.Default.LocationOn,
                    iconColor = Color(0xFF1E88E5),
                    cardBg = Color(0xFFF0F6FA),
                    borderStroke = BorderStroke(1.2.dp, Color(0xFFBFD7EA)),
                    isExpanded = isLocationExpanded,
                    onToggleExpand = { isLocationExpanded = !isLocationExpanded }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = locationName,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.Black,
                                    fontSize = 15.sp
                                )
                                Text(
                                    text = "Lat: ${String.format("%.4f", lat)}, Lng: ${String.format("%.4f", lng)}",
                                    fontSize = 12.sp,
                                    color = Color.Gray,
                                    fontFamily = FontFamily.Monospace
                                )
                            }
                            Icon(
                                imageVector = Icons.Default.MyLocation,
                                contentDescription = null,
                                tint = Color(0xFF1E88E5),
                                modifier = Modifier.size(24.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = { showPresetDialog = true },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5)),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Icon(Icons.Default.List, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = IslamicTranslations.get("select_city", appLang),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            OutlinedButton(
                                onClick = { showCustomDialog = true },
                                modifier = Modifier.weight(1f),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF1E88E5)),
                                border = BorderStroke(1.dp, Color(0xFF1E88E5)),
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Icon(Icons.Default.AddLocation, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (appLang == "am") "ብጁ መጋጠሚያ" else "Custom Lat/Lng",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // 4. UNIFIED PRAYER TIMES & IQAMAH WAITING TIMES (BURNT ORANGE / SUNSET ACCENTS)
            // THE UNIFIED CARD REQUESTED BY USER: "Ahun be ande sehuf ser adregew sat masetekakeya ena ye azan sat ena ye iqam sat leyebcha le 1 le a adregeh beyseru asgebaw"
            item {
                ExpandableSettingsCard(
                    title = if (appLang == "am") "የሶላት ሰዓት እና የኢቃማህ ማስተካከያ" else "Prayer Times & Iqamah Setup",
                    icon = Icons.Default.Tune,
                    iconColor = Color(0xFFE65100),
                    cardBg = Color(0xFFFFF3E0),
                    borderStroke = BorderStroke(1.2.dp, Color(0xFFFFD8B3)),
                    isExpanded = isPrayerTimesExpanded,
                    onToggleExpand = { isPrayerTimesExpanded = !isPrayerTimesExpanded }
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = if (appLang == "am") 
                                "የእያንዳንዱን ሶላት ሰዓት ማስተካከያ (አፍሴት) እና የኢቃማህ መጠባበቂያ ሰዓት እዚህ ለየብቻ ያስተካክሉ" 
                            else 
                                "Adjust individual prayer time offset and congregation iqamah waiting times separately for each:",
                            fontSize = 11.sp,
                            color = Color(0xFF5D4037),
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp)
                        )
                        
                        // Fajr Configuration Card
                        PrayerUnifiedControlCard(
                            prayerKey = "Fajr",
                            displayName = IslamicTranslations.get("fajr", appLang),
                            amharicSub = "ሱብህ / ፈጅር",
                            offsetValue = fajrOffset,
                            iqamahValue = fajrEqamaWait,
                            icon = Icons.Default.AccessTime,
                            themeColor = Color(0xFF3F51B5), // Indigo for dawn
                            cardBg = Color(0xFFE8EAF6),
                            appLang = appLang,
                            onOffsetChange = { viewModel.setPrayerOffset("Fajr", it) },
                            onIqamahChange = { viewModel.setEqamaWait("Fajr", it) }
                        )

                        // Dhuhr Configuration Card
                        PrayerUnifiedControlCard(
                            prayerKey = "Dhuhr",
                            displayName = IslamicTranslations.get("dhuhr", appLang),
                            amharicSub = "ዙህር",
                            offsetValue = dhuhrOffset,
                            iqamahValue = dhuhrEqamaWait,
                            icon = Icons.Default.WbSunny, // Sun for noon
                            themeColor = Color(0xFFF57C00), // Dark Orange for noon
                            cardBg = Color(0xFFFFF3E0),
                            appLang = appLang,
                            onOffsetChange = { viewModel.setPrayerOffset("Dhuhr", it) },
                            onIqamahChange = { viewModel.setEqamaWait("Dhuhr", it) }
                        )

                        // Asr Configuration Card
                        PrayerUnifiedControlCard(
                            prayerKey = "Asr",
                            displayName = IslamicTranslations.get("asr", appLang),
                            amharicSub = "ዐስር",
                            offsetValue = asrOffset,
                            iqamahValue = asrEqamaWait,
                            icon = Icons.Default.Cloud, // Cloud for afternoon
                            themeColor = Color(0xFF795548), // Brown for afternoon sun
                            cardBg = Color(0xFFEFEBE9),
                            appLang = appLang,
                            onOffsetChange = { viewModel.setPrayerOffset("Asr", it) },
                            onIqamahChange = { viewModel.setEqamaWait("Asr", it) }
                        )

                        // Maghrib Configuration Card
                        PrayerUnifiedControlCard(
                            prayerKey = "Maghrib",
                            displayName = IslamicTranslations.get("maghrib", appLang),
                            amharicSub = "መግሪብ",
                            offsetValue = maghribOffset,
                            iqamahValue = maghribEqamaWait,
                            icon = Icons.Default.WbCloudy, // Sunset cloud
                            themeColor = Color(0xFFE91E63), // Pink/Crimson for dusk sunset
                            cardBg = Color(0xFFFCE4EC),
                            appLang = appLang,
                            onOffsetChange = { viewModel.setPrayerOffset("Maghrib", it) },
                            onIqamahChange = { viewModel.setEqamaWait("Maghrib", it) }
                        )

                        // Isha Configuration Card
                        PrayerUnifiedControlCard(
                            prayerKey = "Isha",
                            displayName = IslamicTranslations.get("isha", appLang),
                            amharicSub = "ዒሻዕ",
                            offsetValue = ishaOffset,
                            iqamahValue = ishaEqamaWait,
                            icon = Icons.Default.Star, // Star for night
                            themeColor = Color(0xFF546E7A), // Blue Grey for starry night
                            cardBg = Color(0xFFECEFF1),
                            appLang = appLang,
                            onOffsetChange = { viewModel.setPrayerOffset("Isha", it) },
                            onIqamahChange = { viewModel.setEqamaWait("Isha", it) }
                        )
                    }
                }
            }

            // 5. AUTO-ADHAN & MUAZZIN VOICE (Vibrant Crimson/Rose Theme)
            item {
                ExpandableSettingsCard(
                    title = if (appLang == "am") "የአዛን ማንቂያ እና ሙአዚን ድምፅ" else "Auto Adhan & Muazzin Voice",
                    icon = Icons.Default.NotificationsActive,
                    iconColor = Color(0xFFD81B60),
                    cardBg = Color(0xFFFFF1F3),
                    borderStroke = BorderStroke(1.2.dp, Color(0xFFFFD1D8)),
                    isExpanded = isAdhanExpanded,
                    onToggleExpand = { isAdhanExpanded = !isAdhanExpanded }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        
                        // Switch for Auto Adhan Playback
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.White, RoundedCornerShape(8.dp))
                                .border(1.dp, Color(0xFFFFD1D8), RoundedCornerShape(8.dp))
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (appLang == "am") "አዛን በራስ-ሰር አጫውት" else "Automatic Adhan Sound",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = Color.Black
                                )
                                Text(
                                    text = if (appLang == "am") "የሶላት ሰዓት ሲደርስ የአዛን ድምጽ በራስ-ሰር ይጫወታል" else "Plays the Adhan sound automatically at each prayer time.",
                                    fontSize = 11.sp,
                                    color = Color.Gray
                                )
                            }
                            Switch(
                                checked = autoAdhanEnabled,
                                onCheckedChange = { viewModel.setAutoAdhanEnabled(it) },
                                colors = SwitchDefaults.colors(
                                    checkedThumbColor = Color.White,
                                    checkedTrackColor = Color(0xFFD81B60)
                                )
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Selected voice label
                        Text(
                            text = if (appLang == "am") "የሙአዚን ድምፅ ምርጫ" else "Select Muazzin Voice:",
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = Color(0xFFD81B60)
                        )
                        Spacer(modifier = Modifier.height(6.dp))

                        // Muazzin choices
                        viewModel.muazzinNames.forEachIndexed { idx, name ->
                            val isSelected = selectedMuazzinIndex == idx
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { viewModel.setSelectedMuazzinIndex(idx) }
                                    .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = isSelected,
                                    onClick = { viewModel.setSelectedMuazzinIndex(idx) },
                                    colors = RadioButtonDefaults.colors(selectedColor = Color(0xFFD81B60))
                                )
                                Text(
                                    text = name,
                                    fontSize = 13.sp,
                                    color = if (isSelected) Color(0xFFD81B60) else Color.Black,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Test Button
                        Button(
                            onClick = { viewModel.toggleAdhanPlay() },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isAdhanPlaying) Color(0xFFC2185B) else Color(0xFFD81B60)
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (isAdhanPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isAdhanPlaying) {
                                        if (appLang == "am") "አዛን አቁም" else "Stop Adhan Voice"
                                    } else {
                                        if (appLang == "am") "አዛን ድምፅ ፈትሽ" else "Test Muazzin Adhan"
                                    },
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // 6. IQAMAH ALERTS & SOUNDS (Fresh Emerald/Teal Theme)
            item {
                ExpandableSettingsCard(
                    title = if (appLang == "am") "የኢቃማህ ማንቂያ እና ድምፅ ቅንብሮች" else "Iqamah Alert Sound & Tones",
                    icon = Icons.Default.VolumeUp,
                    iconColor = Color(0xFF00796B),
                    cardBg = Color(0xFFE0F2F1),
                    borderStroke = BorderStroke(1.2.dp, Color(0xFFB2DFDB)),
                    isExpanded = isIqamahSoundExpanded,
                    onToggleExpand = { isIqamahSoundExpanded = !isIqamahSoundExpanded }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = if (appLang == "am") "የማንቂያ ድምፅ ይምረጡ" else "Select Iqamah Tone:",
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp,
                            color = Color(0xFF00796B)
                        )
                        Spacer(modifier = Modifier.height(6.dp))

                        viewModel.iqamahSoundNames.forEachIndexed { idx, name ->
                            val isSelected = selectedIqamahSoundIndex == idx
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { viewModel.setSelectedIqamahSoundIndex(idx) }
                                    .padding(vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = isSelected,
                                    onClick = { viewModel.setSelectedIqamahSoundIndex(idx) },
                                    colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF00796B))
                                )
                                Text(
                                    text = name,
                                    fontSize = 13.sp,
                                    color = if (isSelected) Color(0xFF00796B) else Color.Black,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = { viewModel.toggleIqamahPlay() },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isIqamahPlaying) Color(0xFF004D40) else Color(0xFF00796B)
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = if (isIqamahPlaying) Icons.Default.Stop else Icons.Default.PlayArrow,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (isIqamahPlaying) {
                                        if (appLang == "am") "ድምፅ አቁም" else "Stop Test Tone"
                                    } else {
                                        if (appLang == "am") "የማንቂያ ድምፅ ፈትሽ" else "Test Iqamah Alert"
                                    },
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // 7. CALCULATION METHOD & TIMEZONE (Royal Indigo/Cosmic Violet Theme)
            item {
                ExpandableSettingsCard(
                    title = if (appLang == "am") "ስሌት እና ሰዓት ዞን" else "Calculation & Timezone",
                    icon = Icons.Default.CompassCalibration,
                    iconColor = Color(0xFF673AB7),
                    cardBg = Color(0xFFF5F3FC),
                    borderStroke = BorderStroke(1.2.dp, Color(0xFFD6CFF0)),
                    isExpanded = isCalcExpanded,
                    onToggleExpand = { isCalcExpanded = !isCalcExpanded }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        // Calc method button
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .clickable { showMethodDialog = true }
                                .background(Color.White)
                                .border(1.dp, Color(0xFFD6CFF0), RoundedCornerShape(8.dp))
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = IslamicTranslations.get("calc_method", appLang),
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF673AB7)
                                )
                                Text(
                                    text = currentMethod.name,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 14.sp,
                                    color = Color.Black
                                )
                            }
                            Icon(Icons.Default.Edit, contentDescription = null, tint = Color(0xFF673AB7), modifier = Modifier.size(18.dp))
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Timezone Adjust Row
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.White, RoundedCornerShape(8.dp))
                                .border(1.dp, Color(0xFFD6CFF0), RoundedCornerShape(8.dp))
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = IslamicTranslations.get("timezone_offset_title", appLang),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = Color.Black
                                )
                                Text(
                                    text = "UTC ${if (timezoneOffset >= 0) "+" else ""}${String.format("%.1f", timezoneOffset)} Hours",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color(0xFF673AB7)
                                )
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(
                                    onClick = { viewModel.setTimezoneOffset(timezoneOffset - 1.0) },
                                    modifier = Modifier
                                        .size(32.dp)
                                        .background(Color(0xFFF5F3FC), CircleShape)
                                ) {
                                    Icon(Icons.Default.Remove, contentDescription = "Decrease", tint = Color(0xFF673AB7), modifier = Modifier.size(16.dp))
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                IconButton(
                                    onClick = { viewModel.setTimezoneOffset(timezoneOffset + 1.0) },
                                    modifier = Modifier
                                        .size(32.dp)
                                        .background(Color(0xFFF5F3FC), CircleShape)
                                ) {
                                    Icon(Icons.Default.Add, contentDescription = "Increase", tint = Color(0xFF673AB7), modifier = Modifier.size(16.dp))
                                }
                            }
                        }
                    }
                }
            }

            // 8. SHARE APP (APK) CARD
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("share_app_settings_card"),
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F5E9)),
                    border = BorderStroke(1.2.dp, Color(0xFF0F5A44))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f).padding(end = 12.dp)) {
                            Text(
                                text = when (appLang) {
                                    "am" -> "አፑን ለሌሎች አጋራ"
                                    "ar" -> "مشاركة التطبيق"
                                    else -> "Share App (APK)"
                                },
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF0F5A44)
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = when (appLang) {
                                    "am" -> "በቴሌግራም፣ ዋትስአፕ ወይም ብሉቱዝ APK ፋይሉን በቀጥታ ይላኩ"
                                    "ar" -> "أرسل ملف APK مباشرة عبر تيليجرام أو واتساب أو البلوتوث"
                                    else -> "Send the installable APK via Telegram, WhatsApp, or Bluetooth"
                                },
                                fontSize = 11.sp,
                                color = Color(0xFF2E5947)
                            )
                        }
                        Button(
                            onClick = {
                                if (!isSharingApk) {
                                    isSharingApk = true
                                    coroutineScope.launch {
                                        AppSharer.shareAppApk(context, appLang)
                                        isSharingApk = false
                                    }
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F5A44)),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("share_app_settings_button")
                        ) {
                            if (isSharingApk) {
                                CircularProgressIndicator(
                                    color = Color(0xFFFFCC00),
                                    strokeWidth = 2.dp,
                                    modifier = Modifier.size(18.dp)
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Default.Share,
                                    contentDescription = "Share App",
                                    tint = Color(0xFFFFCC00),
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when (appLang) {
                                    "am" -> "አጋራ"
                                    "ar" -> "مشاركة"
                                    else -> "Share"
                                },
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }

    // DIALOG: CHOOSE CITY PRESET
    if (showPresetDialog) {
        AlertDialog(
            onDismissRequest = { showPresetDialog = false },
            title = { Text(IslamicTranslations.get("select_city", appLang), fontWeight = FontWeight.Bold) },
            text = {
                LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) {
                    items(viewModel.locationPresets) { p ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    viewModel.setLocation(p.name, p.lat, p.lng)
                                    showPresetDialog = false
                                }
                                .padding(vertical = 12.dp, horizontal = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(p.name, fontWeight = FontWeight.Medium, color = Color.Black)
                            Text(
                                "(${String.format("%.2f", p.lat)}, ${String.format("%.2f", p.lng)})",
                                color = Color.Gray,
                                fontSize = 12.sp,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                        Divider(color = Color.LightGray.copy(alpha = 0.3f))
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showPresetDialog = false }) {
                    Text("Close", color = Color(0xFF0F5A44), fontWeight = FontWeight.Bold)
                }
            }
        )
    }

    // DIALOG: CUSTOM COORDINATES ENTRY
    if (showCustomDialog) {
        var label by remember { mutableStateOf(locationName) }
        var latitudeInput by remember { mutableStateOf(lat.toString()) }
        var longitudeInput by remember { mutableStateOf(lng.toString()) }

        AlertDialog(
            onDismissRequest = { showCustomDialog = false },
            title = { Text(IslamicTranslations.get("custom_location", appLang), fontWeight = FontWeight.Bold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = label,
                        onValueChange = { label = it },
                        label = { Text("City/Location Name") },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color(0xFF1E88E5))
                    )
                    OutlinedTextField(
                        value = latitudeInput,
                        onValueChange = { latitudeInput = it },
                        label = { Text("Latitude") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color(0xFF1E88E5))
                    )
                    OutlinedTextField(
                        value = longitudeInput,
                        onValueChange = { longitudeInput = it },
                        label = { Text("Longitude") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color(0xFF1E88E5))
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
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5))
                ) {
                    Text("Save", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showCustomDialog = false }) {
                    Text("Cancel", color = Color.Gray)
                }
            }
        )
    }

    // DIALOG: CHOOSE CALCULATION METHOD
    if (showMethodDialog) {
        val methods = PrayerTimesCalculator.CalculationMethod.values().toList()
        AlertDialog(
            onDismissRequest = { showMethodDialog = false },
            title = { Text(IslamicTranslations.get("calc_method", appLang), fontWeight = FontWeight.Bold) },
            text = {
                LazyColumn {
                    items(methods) { m ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    viewModel.setCalculationMethod(m)
                                    showMethodDialog = false
                                }
                                .padding(vertical = 12.dp, horizontal = 8.dp)
                        ) {
                            Text(m.name, fontWeight = FontWeight.Bold, color = Color.Black)
                        }
                        Divider(color = Color.LightGray.copy(alpha = 0.3f))
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showMethodDialog = false }) {
                    Text("Close", color = Color(0xFF673AB7), fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}

// Subcomponent: Custom beautiful accordion-based container for settings categories
@Composable
fun ExpandableSettingsCard(
    title: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconColor: Color,
    cardBg: Color,
    borderStroke: BorderStroke,
    isExpanded: Boolean,
    onToggleExpand: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onToggleExpand() },
            shape = if (isExpanded) RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp) else RoundedCornerShape(14.dp),
            colors = CardDefaults.cardColors(containerColor = cardBg),
            border = borderStroke,
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(30.dp)
                            .background(iconColor.copy(alpha = 0.15f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = iconColor,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = title,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = iconColor
                    )
                }
                
                // Chevron icon pointing up/down
                Icon(
                    imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (isExpanded) "Collapse" else "Expand",
                    tint = iconColor,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
        
        // Animated expansion content
        AnimatedVisibility(
            visible = isExpanded,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(bottomStart = 14.dp, bottomEnd = 14.dp),
                colors = CardDefaults.cardColors(containerColor = cardBg),
                border = BorderStroke(borderStroke.width, borderStroke.brush),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 4.dp, end = 4.dp, bottom = 12.dp)
                ) {
                    content()
                }
            }
        }
    }
}

// Subcomponent: Custom unified container for a single prayer settings (with custom coloring to represent dawn, noon, sunset, etc.)
@Composable
fun PrayerUnifiedControlCard(
    prayerKey: String,
    displayName: String,
    amharicSub: String,
    offsetValue: Int,
    iqamahValue: Int,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    themeColor: Color,
    cardBg: Color,
    appLang: String,
    onOffsetChange: (Int) -> Unit,
    onIqamahChange: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.2.dp, themeColor.copy(alpha = 0.35f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.5.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            
            // Header banner with custom sunset/dawn/noon theme background
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(cardBg)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(26.dp)
                            .background(themeColor.copy(alpha = 0.2f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = themeColor,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = displayName,
                            fontWeight = FontWeight.Bold,
                            color = themeColor,
                            fontSize = 14.sp
                        )
                        Text(
                            text = amharicSub,
                            fontSize = 10.sp,
                            color = Color.DarkGray
                        )
                    }
                }
                
                // Badges summarizing current state side-by-side
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Box(
                        modifier = Modifier
                            .background(themeColor.copy(alpha = 0.15f), RoundedCornerShape(4.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "Offset: ${if (offsetValue >= 0) "+" else ""}${offsetValue}m",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = themeColor
                        )
                    }
                    Box(
                        modifier = Modifier
                            .background(Color(0xFFE0F2F1), RoundedCornerShape(4.dp))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "Iqamah: ${iqamahValue}m",
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF00796B)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Two distinct control areas side-by-side inside the card
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // 1. Time Offset (Adhan Time Adjustment)
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = cardBg.copy(alpha = 0.4f)),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(0.8.dp, themeColor.copy(alpha = 0.2f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp, horizontal = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = if (appLang == "am") "የሰዓት ማስተካከያ" else "Adhan Offset",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = themeColor
                        )
                        Text(
                            text = if (appLang == "am") "(አዛን ሰዓት)" else "(Shift clock)",
                            fontSize = 8.sp,
                            color = Color.Gray
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            IconButton(
                                onClick = { onOffsetChange(offsetValue - 1) },
                                modifier = Modifier
                                    .size(26.dp)
                                    .background(themeColor.copy(alpha = 0.2f), CircleShape)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Remove,
                                    contentDescription = "Decrease",
                                    tint = themeColor,
                                    modifier = Modifier.size(12.dp)
                                )
                            }
                            Text(
                                text = "${if (offsetValue >= 0) "+" else ""}$offsetValue",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 13.sp,
                                color = Color.Black,
                                modifier = Modifier.padding(horizontal = 8.dp)
                            )
                            IconButton(
                                onClick = { onOffsetChange(offsetValue + 1) },
                                modifier = Modifier
                                    .size(26.dp)
                                    .background(themeColor.copy(alpha = 0.2f), CircleShape)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Increase",
                                    tint = themeColor,
                                    modifier = Modifier.size(12.dp)
                                )
                            }
                        }
                    }
                }

                // 2. Iqamah Wait Delay
                Card(
                    modifier = Modifier.weight(1f),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2F1).copy(alpha = 0.4f)),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(0.8.dp, Color(0xFF80CBC4))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp, horizontal = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = if (appLang == "am") "የኢቃማ መጠባበቂያ" else "Iqamah Delay",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF00796B)
                        )
                        Text(
                            text = if (appLang == "am") "(ከአዛን በኋላ)" else "(Minutes after)",
                            fontSize = 8.sp,
                            color = Color.Gray
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            IconButton(
                                onClick = { onIqamahChange(iqamahValue - 1) },
                                modifier = Modifier
                                    .size(26.dp)
                                    .background(Color(0xFFB2DFDB), CircleShape)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Remove,
                                    contentDescription = "Decrease",
                                    tint = Color(0xFF004D40),
                                    modifier = Modifier.size(12.dp)
                                )
                            }
                            Text(
                                text = "$iqamahValue",
                                fontWeight = FontWeight.ExtraBold,
                                fontSize = 13.sp,
                                color = Color.Black,
                                modifier = Modifier.padding(horizontal = 8.dp)
                            )
                            IconButton(
                                onClick = { onIqamahChange(iqamahValue + 1) },
                                modifier = Modifier
                                    .size(26.dp)
                                    .background(Color(0xFFB2DFDB), CircleShape)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Increase",
                                    tint = Color(0xFF004D40),
                                    modifier = Modifier.size(12.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

// Subcomponent: Status chip for header
@Composable
fun StatusChip(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconColor: Color,
    bgColor: Color,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .background(bgColor, RoundedCornerShape(20.dp))
            .border(1.dp, iconColor.copy(alpha = 0.3f), RoundedCornerShape(20.dp))
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(13.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = label,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = iconColor
        )
    }
}

// Subcomponent: Option row for language selection
@Composable
fun LanguageOption(
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    accentColor: Color
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            color = if (isSelected) accentColor else Color.Black
        )
        RadioButton(
            selected = isSelected,
            onClick = { onClick() },
            colors = RadioButtonDefaults.colors(selectedColor = accentColor)
        )
    }
}
