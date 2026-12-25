package com.example

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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

                val backStack = remember { mutableStateListOf(NavEntry("home")) }
                val currentScreen = backStack.last().screen
                var showMenuSheet by remember { mutableStateOf(false) }
                val context = LocalContext.current
                val coroutineScope = rememberCoroutineScope()
                var isSharingApk by remember { mutableStateOf(false) }

                fun navigateTo(screenId: String, fromMenu: Boolean = false) {
                    showMenuSheet = false
                    if (screenId == "home") {
                        backStack.clear()
                        backStack.add(NavEntry("home"))
                        return
                    }
                    if (backStack.lastOrNull()?.screen == screenId) {
                        return
                    }
                    // Keep a clean history without endless A -> B -> A -> B loops
                    backStack.removeAll { it.screen == screenId }
                    backStack.add(NavEntry(screen = screenId, reopenMenuOnBack = fromMenu))
                }

                fun navigateBack() {
                    if (showMenuSheet) {
                        showMenuSheet = false
                        return
                    }
                    if (backStack.size > 1) {
                        val popped = backStack.removeAt(backStack.lastIndex)
                        if (popped.reopenMenuOnBack) {
                            showMenuSheet = true
                        }
                    }
                }

                // Request POST_NOTIFICATIONS runtime permission on Android 13+
                val notificationPermissionLauncher = rememberLauncherForActivityResult(
                    contract = ActivityResultContracts.RequestPermission()
                ) { _ ->
                    com.example.alarm.AdhanAlarmScheduler.scheduleAll(context)
                }

                LaunchedEffect(Unit) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        val granted = ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.POST_NOTIFICATIONS
                        ) == PackageManager.PERMISSION_GRANTED
                        if (!granted) {
                            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        }
                    }
                }

                // Root fallback Back handler: pops step-by-step to the previously opened screen
                BackHandler(enabled = !showMenuSheet && backStack.size > 1) {
                    navigateBack()
                }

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
                                onAzkarClick = { navigateTo("azkar", fromMenu = false) },
                                onNavigateToSettings = { navigateTo("settings", fromMenu = false) }
                            )
                            "azkar" -> AzkarScreen(
                                viewModel = viewModel,
                                onBack = { navigateBack() }
                            )
                            "mushaf_images" -> MushafImageReaderScreen(
                                onBack = { navigateBack() }
                            )
                            "quran" -> QuranScreen(
                                viewModel = viewModel,
                                onBack = { navigateBack() },
                                isTranslationMode = false
                            )
                            "quran_translation" -> QuranScreen(
                                viewModel = viewModel,
                                onBack = { navigateBack() },
                                isTranslationMode = true
                            )
                            "quran_audio" -> QuranAudioScreen(
                                viewModel = viewModel,
                                onBack = { navigateBack() }
                            )
                            "duas" -> DuasScreen(
                                viewModel = viewModel,
                                onBack = { navigateBack() }
                            )
                            "qibla" -> QiblaScreen(
                                viewModel = viewModel,
                                onBack = { navigateBack() }
                            )
                            "tasbih" -> TasbihScreen(
                                viewModel = viewModel,
                                onBack = { navigateBack() }
                            )
                            "prayers" -> PrayersScreen(
                                viewModel = viewModel,
                                onBack = { navigateBack() }
                            )
                            "settings" -> SettingsScreen(
                                viewModel = viewModel,
                                onBack = { navigateBack() }
                            )
                        }

                        // Luxury Royal Emerald & Gold Bottom Sheet Menu Overlay
                        if (showMenuSheet) {
                            // Placed inside overlay so system Back ALWAYS closes the menu first (LIFO)
                            BackHandler(enabled = true) {
                                showMenuSheet = false
                            }
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color.Black.copy(alpha = 0.62f))
                                    .clickable { showMenuSheet = false },
                                contentAlignment = Alignment.BottomCenter
                            ) {
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .widthIn(max = 560.dp)
                                        .clickable(enabled = false) {}
                                        .testTag("menu_sheet"),
                                    shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
                                    color = com.example.ui.theme.SanctuaryPalette.DeepNight,
                                    border = BorderStroke(1.2.dp, com.example.ui.theme.SanctuaryPalette.GoldBorderStrong),
                                    tonalElevation = 0.dp
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(
                                                androidx.compose.ui.graphics.Brush.verticalGradient(
                                                    colors = listOf(
                                                        com.example.ui.theme.SanctuaryPalette.EmeraldMid,
                                                        com.example.ui.theme.SanctuaryPalette.DeepNight
                                                    )
                                                )
                                            )
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .verticalScroll(rememberScrollState())
                                                .padding(horizontal = 20.dp, vertical = 14.dp)
                                                .navigationBarsPadding(),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            // Burnished gold drag handle
                                            Box(
                                                modifier = Modifier
                                                    .width(46.dp)
                                                    .height(4.dp)
                                                    .clip(RoundedCornerShape(2.dp))
                                                    .background(com.example.ui.theme.SanctuaryPalette.Gold.copy(alpha = 0.65f))
                                            )

                                            Spacer(modifier = Modifier.height(14.dp))

                                            // Header
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Column {
                                                    Text(
                                                        text = when (appLang) {
                                                            "am" -> "ምናሌ"
                                                            "ar" -> "القائمة"
                                                            else -> "Menu"
                                                        },
                                                        color = com.example.ui.theme.SanctuaryPalette.GoldBright,
                                                        fontSize = 21.sp,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                    Text(
                                                        text = when (appLang) {
                                                            "am" -> "ቁርኣን • ዱዓ • ቂብላ • ቅንብሮች"
                                                            "ar" -> "القرآن • الأذكار • القبلة • الإعدادات"
                                                            else -> "Quran • Duas • Qibla • Settings"
                                                        },
                                                        color = com.example.ui.theme.SanctuaryPalette.TextSecondary,
                                                        fontSize = 12.sp
                                                    )
                                                }
                                                IconButton(onClick = { showMenuSheet = false }) {
                                                    Box(
                                                        modifier = Modifier
                                                            .size(34.dp)
                                                            .clip(androidx.compose.foundation.shape.CircleShape)
                                                            .background(com.example.ui.theme.SanctuaryPalette.GoldSubtleBg),
                                                        contentAlignment = Alignment.Center
                                                    ) {
                                                        Icon(
                                                            imageVector = Icons.Default.Close,
                                                            contentDescription = "Close Menu",
                                                            tint = com.example.ui.theme.SanctuaryPalette.GoldBright,
                                                            modifier = Modifier.size(18.dp)
                                                        )
                                                    }
                                                }
                                            }

                                            Spacer(modifier = Modifier.height(14.dp))
                                            HorizontalDivider(color = com.example.ui.theme.SanctuaryPalette.Hairline)
                                            Spacer(modifier = Modifier.height(16.dp))

                                            // Grid of Menu Items
                                            val menuItems = listOf(
                                                MenuItem(
                                                    "mushaf_images",
                                                    when (appLang) {
                                                        "am" -> "ምስላዊ ሙስሐፍ (604)"
                                                        "ar" -> "مصحف المدينة (604)"
                                                        else -> "Madinah Mushaf"
                                                    },
                                                    Icons.Default.AutoStories,
                                                    "mushaf_images_menu_item"
                                                ),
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

                                            Column(verticalArrangement = Arrangement.spacedBy(11.dp)) {
                                                menuItems.chunked(2).forEach { rowItems ->
                                                    Row(
                                                        modifier = Modifier.fillMaxWidth(),
                                                        horizontalArrangement = Arrangement.spacedBy(11.dp)
                                                    ) {
                                                        rowItems.forEach { item ->
                                                            Surface(
                                                                modifier = Modifier
                                                                    .weight(1f)
                                                                    .heightIn(min = 90.dp)
                                                                    .clickable {
                                                                        navigateTo(item.id, fromMenu = true)
                                                                    }
                                                                    .testTag(item.testTag),
                                                                shape = RoundedCornerShape(18.dp),
                                                                color = com.example.ui.theme.SanctuaryPalette.Surface,
                                                                border = BorderStroke(1.dp, com.example.ui.theme.SanctuaryPalette.GoldBorder)
                                                            ) {
                                                                Column(
                                                                    modifier = Modifier
                                                                        .fillMaxWidth()
                                                                        .padding(horizontal = 10.dp, vertical = 14.dp),
                                                                    horizontalAlignment = Alignment.CenterHorizontally,
                                                                    verticalArrangement = Arrangement.Center
                                                                ) {
                                                                    Box(
                                                                        modifier = Modifier
                                                                            .size(44.dp)
                                                                            .clip(androidx.compose.foundation.shape.CircleShape)
                                                                            .background(com.example.ui.theme.SanctuaryPalette.GoldSubtleBg)
                                                                            .border(
                                                                                1.dp,
                                                                                com.example.ui.theme.SanctuaryPalette.Gold.copy(alpha = 0.45f),
                                                                                androidx.compose.foundation.shape.CircleShape
                                                                            ),
                                                                        contentAlignment = Alignment.Center
                                                                    ) {
                                                                        Icon(
                                                                            imageVector = item.icon,
                                                                            contentDescription = item.label,
                                                                            tint = com.example.ui.theme.SanctuaryPalette.GoldBright,
                                                                            modifier = Modifier.size(22.dp)
                                                                        )
                                                                    }
                                                                    Spacer(modifier = Modifier.height(9.dp))
                                                                    Text(
                                                                        text = item.label,
                                                                        color = com.example.ui.theme.SanctuaryPalette.TextPrimary,
                                                                        fontSize = 13.sp,
                                                                        fontWeight = FontWeight.SemiBold,
                                                                        textAlign = TextAlign.Center,
                                                                        maxLines = 2
                                                                    )
                                                                }
                                                            }
                                                        }
                                                        if (rowItems.size == 1) {
                                                            Spacer(modifier = Modifier.weight(1f))
                                                        }
                                                    }
                                                }
                                            }

                                            Spacer(modifier = Modifier.height(18.dp))

                                            // Solid Burnished Gold Share App APK Button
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
                                                    .heightIn(min = 52.dp)
                                                    .testTag("share_app_menu_button"),
                                                shape = RoundedCornerShape(16.dp),
                                                colors = ButtonDefaults.buttonColors(
                                                    containerColor = com.example.ui.theme.SanctuaryPalette.Gold,
                                                    contentColor = com.example.ui.theme.SanctuaryPalette.TextOnGold
                                                )
                                            ) {
                                                if (isSharingApk) {
                                                    CircularProgressIndicator(
                                                        color = com.example.ui.theme.SanctuaryPalette.TextOnGold,
                                                        strokeWidth = 2.dp,
                                                        modifier = Modifier.size(18.dp)
                                                    )
                                                } else {
                                                    Icon(
                                                        imageVector = Icons.Default.Share,
                                                        contentDescription = null,
                                                        tint = com.example.ui.theme.SanctuaryPalette.TextOnGold,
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
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 14.5.sp
                                                )
                                            }

                                            Spacer(modifier = Modifier.height(10.dp))

                                            // Close Menu Sheet Button
                                            OutlinedButton(
                                                onClick = { showMenuSheet = false },
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .heightIn(min = 48.dp),
                                                shape = RoundedCornerShape(14.dp),
                                                border = BorderStroke(1.dp, com.example.ui.theme.SanctuaryPalette.GoldBorder),
                                                colors = ButtonDefaults.outlinedButtonColors(
                                                    containerColor = Color.Transparent,
                                                    contentColor = com.example.ui.theme.SanctuaryPalette.TextSecondary
                                                )
                                            ) {
                                                Text(
                                                    text = when (appLang) {
                                                        "am" -> "ዝጋ"
                                                        "ar" -> "إغلاق"
                                                        else -> "Close"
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
                }
            }
        }
    }

    data class NavEntry(
        val screen: String,
        val reopenMenuOnBack: Boolean = false
    )

    data class MenuItem(
        val id: String,
        val label: String,
        val icon: ImageVector,
        val testTag: String
    )
}
