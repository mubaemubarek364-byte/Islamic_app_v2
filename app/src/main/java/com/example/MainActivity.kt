package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.IslamicViewModel
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.translation.IslamicTranslations
import com.example.util.AppSharer
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState);
        enableEdgeToEdge();
        setContent {
            MyApplicationTheme {
                val viewModel: IslamicViewModel = viewModel()
                val appLang by viewModel.appLanguage.collectAsState()

                var currentScreen by remember { mutableStateOf("home") }
                var showMenuSheet by remember { mutableStateOf(false) }
                val context = LocalContext.current
                val coroutineScope = rememberCoroutineScope()
                var isSharingApk by remember { mutableStateOf(false) }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Box(modifier = Modifier.fillMaxSize()) {
                        // Root Screen Switcher
                        when (currentScreen) {
                            "home" -> HomeScreen(
                                viewModel = viewModel,
                                onMenuClick = { showMenuSheet = true },
                                onNavigateToSettings = { currentScreen = "settings" }
                            )
                            "quran" -> QuranScreen(
                                viewModel = viewModel,
                                onBack = {
                                    currentScreen = "home"
                                    showMenuSheet = true
                                },
                                isTranslationMode = false
                            )
                            "quran_translation" -> QuranScreen(
                                viewModel = viewModel,
                                onBack = {
                                    currentScreen = "home"
                                    showMenuSheet = true
                                },
                                isTranslationMode = true
                            )
                            "quran_audio" -> QuranAudioScreen(
                                viewModel = viewModel,
                                onBack = {
                                    currentScreen = "home"
                                    showMenuSheet = true
                                }
                            )
                            "duas" -> DuasScreen(
                                viewModel = viewModel,
                                onBack = {
                                    currentScreen = "home"
                                    showMenuSheet = true
                                }
                            )
                            "qibla" -> QiblaScreen(
                                viewModel = viewModel,
                                onBack = {
                                    currentScreen = "home"
                                    showMenuSheet = true
                                }
                            )
                            "tasbih" -> TasbihScreen(
                                viewModel = viewModel,
                                onBack = {
                                    currentScreen = "home"
                                    showMenuSheet = true
                                }
                            )
                            "prayers" -> PrayersScreen(
                                viewModel = viewModel,
                                onBack = {
                                    currentScreen = "home"
                                    showMenuSheet = true
                                }
                            )
                            "settings" -> SettingsScreen(
                                viewModel = viewModel,
                                onBack = {
                                    currentScreen = "home"
                                    showMenuSheet = true
                                }
                            )
                        }

                        // Sliding Bottom Sheet System Menu Overlay
                        if (showMenuSheet) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color.Black.copy(alpha = 0.5f))
                                    .clickable { showMenuSheet = false },
                                contentAlignment = Alignment.BottomCenter
                            ) {
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable(enabled = false) {} // prevent tap propagation
                                        .border(2.dp, Color(0xFFFFCC00), RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                                        .testTag("menu_sheet"),
                                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                                    colors = CardDefaults.cardColors(containerColor = Color(0xFF0A2219)) // Beautiful deep dark teal
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(24.dp)
                                            .navigationBarsPadding(),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        // Menu Header
                                        Text(
                                            text = if (appLang == "am") "ቢላል ዲጂታል ሲስተም ምናሌ" else "BILAL DIGITAL CLOCK MENU",
                                            color = Color(0xFFFFCC00),
                                            fontSize = 18.sp,
                                            fontWeight = FontWeight.Bold,
                                            fontFamily = FontFamily.Monospace,
                                            modifier = Modifier.padding(bottom = 20.dp)
                                        )

                                        // Grid of Menu Items
                                        val menuItems = listOf(
                                            MenuItem(
                                                "quran",
                                                IslamicTranslations.get("quran", appLang),
                                                Icons.Default.Book,
                                                "quran_menu_item"
                                            ),
                                            MenuItem(
                                                "quran_translation",
                                                IslamicTranslations.get("quran_read", appLang),
                                                Icons.Default.Translate,
                                                "quran_translation_menu_item"
                                            ),
                                            MenuItem(
                                                "quran_audio",
                                                IslamicTranslations.get("quran_audio", appLang),
                                                Icons.Default.Audiotrack,
                                                "quran_audio_menu_item"
                                            ),
                                            MenuItem(
                                                "duas",
                                                IslamicTranslations.get("duas", appLang),
                                                Icons.Default.MenuBook,
                                                "duas_menu_item"
                                            ),
                                            MenuItem(
                                                "qibla",
                                                IslamicTranslations.get("qibla", appLang),
                                                Icons.Default.CompassCalibration,
                                                "qibla_menu_item"
                                            ),
                                            MenuItem(
                                                "tasbih",
                                                IslamicTranslations.get("tasbih", appLang),
                                                Icons.Default.FiberManualRecord,
                                                "tasbih_menu_item"
                                            ),
                                            MenuItem(
                                                "prayers",
                                                IslamicTranslations.get("prayer_tracker", appLang),
                                                Icons.Default.DoneAll,
                                                "prayers_menu_item"
                                            ),
                                            MenuItem(
                                                "settings",
                                                IslamicTranslations.get("settings", appLang),
                                                Icons.Default.Settings,
                                                "settings_menu_item"
                                            )
                                        )

                                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                                            for (row in 0 until 4) {
                                                Row(
                                                    modifier = Modifier.fillMaxWidth(),
                                                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                                                ) {
                                                    for (col in 0 until 2) {
                                                        val itemIndex = row * 2 + col
                                                        if (itemIndex < menuItems.size) {
                                                            val item = menuItems[itemIndex]
                                                            Card(
                                                                modifier = Modifier
                                                                    .weight(1f)
                                                                    .height(85.dp)
                                                                    .clickable {
                                                                        currentScreen = item.id
                                                                        showMenuSheet = false
                                                                    }
                                                                    .testTag(item.testTag),
                                                                shape = RoundedCornerShape(12.dp),
                                                                colors = CardDefaults.cardColors(
                                                                    containerColor = Color(0xFF143B2B) // Slightly lighter dark teal
                                                                ),
                                                                border = BorderStroke(1.dp, Color(0xFF2E6B52))
                                                            ) {
                                                                Column(
                                                                    modifier = Modifier.fillMaxSize(),
                                                                    horizontalAlignment = Alignment.CenterHorizontally,
                                                                    verticalArrangement = Arrangement.Center
                                                                ) {
                                                                    Icon(
                                                                        imageVector = item.icon,
                                                                        contentDescription = item.label,
                                                                        tint = Color(0xFFFFCC00),
                                                                        modifier = Modifier.size(28.dp)
                                                                    )
                                                                    Spacer(modifier = Modifier.height(6.dp))
                                                                    Text(
                                                                        text = item.label,
                                                                        color = Color.White,
                                                                        fontSize = 12.sp,
                                                                        fontWeight = FontWeight.Bold,
                                                                        textAlign = TextAlign.Center
                                                                    )
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                        Spacer(modifier = Modifier.height(18.dp))

                                        // Share App APK Button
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
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .heightIn(min = 48.dp)
                                                .testTag("share_app_menu_button"),
                                            shape = RoundedCornerShape(12.dp),
                                            border = BorderStroke(1.5.dp, Color(0xFFFFCC00)),
                                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F5A44))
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
                                                    contentDescription = null,
                                                    tint = Color(0xFFFFCC00),
                                                    modifier = Modifier.size(20.dp)
                                                )
                                            }
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = when (appLang) {
                                                    "am" -> "አፑን አጋራ (Share APK)"
                                                    "ar" -> "مشاركة التطبيق (APK)"
                                                    else -> "Share App (APK)"
                                                },
                                                color = Color.White,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 14.sp
                                            )
                                        }

                                        Spacer(modifier = Modifier.height(12.dp))

                                        // Close Menu Sheet Button
                                        Button(
                                            onClick = { showMenuSheet = false },
                                            modifier = Modifier
                                                .fillMaxWidth(0.5f)
                                                .heightIn(min = 48.dp),
                                            shape = RoundedCornerShape(8.dp),
                                            border = BorderStroke(1.5.dp, Color(0xFFFFCC00)),
                                            colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                                        ) {
                                            Text(
                                                text = when (appLang) {
                                                    "am" -> "ዝጋ"
                                                    "ar" -> "إغلاق"
                                                    else -> "Close"
                                                },
                                                color = Color(0xFFFFCC00),
                                                fontWeight = FontWeight.Bold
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
    }

    data class MenuItem(
        val id: String,
        val label: String,
        val icon: ImageVector,
        val testTag: String
    )
}
