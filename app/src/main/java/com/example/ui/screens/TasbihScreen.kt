package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.content.Context
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import com.example.data.Tasbih
import com.example.ui.IslamicViewModel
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

    val context = LocalContext.current
    val sharedPrefs = remember(context) { context.getSharedPreferences("islamic_settings", Context.MODE_PRIVATE) }

    var activeTasbih by remember { mutableStateOf<Tasbih?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }

    // If activeTasbih is not selected or was deleted, set default to first available
    LaunchedEffect(tasbihsList) {
        val savedId = sharedPrefs.getInt("last_active_tasbih_id", -1)
        if (activeTasbih == null && tasbihsList.isNotEmpty()) {
            activeTasbih = tasbihsList.find { it.id == savedId } ?: tasbihsList.first()
        } else if (activeTasbih != null) {
            val updated = tasbihsList.find { it.id == activeTasbih!!.id }
            if (updated != null) {
                activeTasbih = updated
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(IslamicTranslations.get("tasbih", appLang)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { showAddDialog = true }) {
                        Icon(Icons.Default.Add, contentDescription = "Add Custom Dhikr", tint = Color.White)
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
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Dropdown selector of dhikr
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = if (appLang == "am") "ዚክር ይምረጡ" else "Select Dhikr",
                    fontSize = 13.sp,
                    color = Color.Gray,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))

                // Scrollable row of available Tasbihs
                Box(modifier = Modifier.fillMaxWidth().height(48.dp)) {
                    if (tasbihsList.isEmpty()) {
                        Text(
                            text = "No dhikr added yet",
                            color = Color.LightGray,
                            modifier = Modifier.align(Alignment.Center)
                        )
                    } else {
                        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                            ScrollableTabRow(
                                selectedTabIndex = tasbihsList.indexOf(activeTasbih).coerceAtLeast(0),
                                containerColor = Color.Transparent,
                                edgePadding = 8.dp,
                                divider = {}
                            ) {
                                tasbihsList.forEach { t ->
                                    Tab(
                                        selected = activeTasbih?.id == t.id,
                                        onClick = { 
                                            activeTasbih = t
                                            sharedPrefs.edit().putInt("last_active_tasbih_id", t.id).apply()
                                        },
                                        text = { Text(t.name, fontWeight = FontWeight.Bold) },
                                        selectedContentColor = Color(0xFF0F5A44),
                                        unselectedContentColor = Color.Gray
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Central Bead Counter representation
            activeTasbih?.let { t ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    // Beautiful high-contrast plaque showing Dhikr details
                    val details = getDhikrDetails(t.name)
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(2.dp, Color(0xFFFFCC00), RoundedCornerShape(16.dp)),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // Arabic Text (huge, clear, bold green)
                            Text(
                                text = details.arabic,
                                color = Color(0xFF0F5A44),
                                fontSize = 34.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                fontFamily = FontFamily.Serif
                            )
                            
                            // Amharic Transliteration and Translation (very bold black/dark-green)
                            Text(
                                text = if (details.amharicMeaning.isNotEmpty()) {
                                    "${details.amharicTranslit} (${details.amharicMeaning})"
                                } else {
                                    details.amharicTranslit
                                },
                                color = Color(0xFF111111),
                                fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(horizontal = 4.dp)
                            )

                            // English Translation (clear dark grey)
                            if (details.english.isNotEmpty()) {
                                Text(
                                    text = details.english,
                                    color = Color(0xFF444444),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    // Progress Indicator toward target
                    val progress = if (t.target > 0) (t.count.toFloat() / t.target).coerceIn(0f, 1f) else 0f
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = if (appLang == "am") "ደረጃ:" else "Progress:",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0F5A44)
                        )
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .weight(1f)
                                .height(12.dp)
                                .clip(RoundedCornerShape(6.dp)),
                            color = Color(0xFFFFCC00),
                            trackColor = Color(0xFF0F5A44).copy(alpha = 0.15f)
                        )
                        Text(
                            text = "${(progress * 100).toInt()}%",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0F5A44)
                        )
                    }

                    // Row showing: Digital Count Display + Target Info
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.padding(vertical = 4.dp)
                    ) {
                        // Digital count display panel
                        Box(
                            modifier = Modifier
                                .background(Color.Black, RoundedCornerShape(8.dp))
                                .border(2.dp, Color(0xFF7F5F3F), RoundedCornerShape(8.dp))
                                .padding(horizontal = 20.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = String.format("%04d", t.count),
                                color = Color(0xFFFFCC00), // Glowing LED amber
                                fontSize = 38.sp,
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Bold,
                                letterSpacing = 2.sp
                            )
                        }

                        // Target Info Label
                        Column {
                            Text(
                                text = if (appLang == "am") "ግብ" else "Target",
                                fontSize = 12.sp,
                                color = Color.Gray,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${t.target}",
                                fontSize = 22.sp,
                                color = Color(0xFF0F5A44),
                                fontWeight = FontWeight.Black
                            )
                        }
                    }

                    val haptic = LocalHapticFeedback.current
                    // Huge round bead tap counter button
                    Box(
                        modifier = Modifier
                            .size(160.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF0F5A44))
                            .border(6.dp, Color(0xFFFFCC00), CircleShape)
                            .clickable { 
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                viewModel.incrementTasbih(t) 
                                sharedPrefs.edit().putInt("tasbih_count_${t.id}", t.count + 1).apply()
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Default.TouchApp,
                                contentDescription = "Tap",
                                tint = Color(0xFFFFCC00),
                                modifier = Modifier.size(44.dp)
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (appLang == "am") "ንካ (TAP)" else "TAP",
                                color = Color.White,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace,
                                letterSpacing = 1.sp
                            )
                        }
                    }
                }
            }

            // Bottom action buttons (Reset and Custom Dhikr)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Reset active counter
                activeTasbih?.let { t ->
                    OutlinedButton(
                        onClick = { 
                            viewModel.resetTasbih(t) 
                            sharedPrefs.edit().putInt("tasbih_count_${t.id}", 0).apply()
                        },
                        border = BorderStroke(1.dp, Color.Red),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = "Reset")
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(IslamicTranslations.get("reset", appLang))
                    }
                }

                // Delete custom dhikr (only if not default)
                activeTasbih?.let { t ->
                    if (t.id > 2) { // Allow deleting custom ones
                        OutlinedButton(
                            onClick = {
                                viewModel.removeTasbih(t.id)
                                activeTasbih = null
                            },
                            border = BorderStroke(1.dp, Color.Gray),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Gray),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Icon(Icons.Default.Delete, contentDescription = "Delete")
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Delete")
                        }
                    }
                }
            }
        }
    }

    // DIALOG: ADD CUSTOM DHIKR
    if (showAddDialog) {
        var dhikrName by remember { mutableStateOf("") }
        var targetCountStr by remember { mutableStateOf("33") }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text(IslamicTranslations.get("add_tasbih", appLang)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = dhikrName,
                        onValueChange = { dhikrName = it },
                        label = { Text(IslamicTranslations.get("tasbih_name", appLang)) },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color(0xFF0F5A44))
                    )
                    OutlinedTextField(
                        value = targetCountStr,
                        onValueChange = { targetCountStr = it },
                        label = { Text(IslamicTranslations.get("tasbih_target", appLang)) },
                        keyboardOptions = KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number),
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = Color(0xFF0F5A44))
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val target = targetCountStr.toIntOrNull() ?: 33
                        if (dhikrName.isNotBlank()) {
                            viewModel.addCustomTasbih(dhikrName, target)
                        }
                        showAddDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F5A44))
                ) {
                    Text(IslamicTranslations.get("save", appLang))
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text("Cancel", color = Color.Gray)
                }
            }
        )
    }
}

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
    return dhikrDetailsMap[name] ?: DhikrDetails(
        arabic = "✨",
        amharicTranslit = name,
        amharicMeaning = "",
        english = ""
    )
}
