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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.IslamicViewModel
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.translation.IslamicTranslations
import com.example.util.AppSharer
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onResume() {
        super.onResume()
        com.example.alarm.AdhanAlarmScheduler.ensureScheduled(this)
        com.example.alarm.DhikrReminderScheduler.ensureScheduled(this)
    }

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

                                            // Colorful 3D Islamic Menu Grid (no dot or Wi-Fi icons!)
                                            val menuItems = listOf(
                                                MenuItem(
                                                    id = "quran",
                                                    label = IslamicTranslations.get("quran", appLang),
                                                    iconRes = R.drawable.ic_menu_quran,
                                                    accentColor = Color(0xFF15A07C),
                                                    testTag = "quran_menu_item"
                                                ),
                                                MenuItem(
                                                    id = "quran_translation",
                                                    label = IslamicTranslations.get("quran_read", appLang),
                                                    iconRes = R.drawable.ic_menu_translation,
                                                    accentColor = Color(0xFF2D85F0),
                                                    testTag = "quran_translation_menu_item"
                                                ),
                                                MenuItem(
                                                    id = "quran_audio",
                                                    label = IslamicTranslations.get("quran_audio", appLang),
                                                    iconRes = R.drawable.ic_menu_quran_audio,
                                                    accentColor = Color(0xFF19B5A8),
                                                    testTag = "quran_audio_menu_item"
                                                ),
                                                MenuItem(
                                                    id = "duas",
                                                    label = IslamicTranslations.get("duas", appLang),
                                                    iconRes = R.drawable.ic_menu_duas,
                                                    accentColor = Color(0xFFE07A5F),
                                                    testTag = "duas_menu_item"
                                                ),
                                                MenuItem(
                                                    id = "qibla",
                                                    label = IslamicTranslations.get("qibla", appLang),
                                                    iconRes = R.drawable.ic_menu_qibla,
                                                    accentColor = Color(0xFFD94A56),
                                                    testTag = "qibla_menu_item"
                                                ),
                                                MenuItem(
                                                    id = "tasbih",
                                                    label = IslamicTranslations.get("tasbih", appLang),
                                                    iconRes = R.drawable.ic_menu_tasbih,
                                                    accentColor = Color(0xFFE09132),
                                                    testTag = "tasbih_menu_item"
                                                ),
                                                MenuItem(
                                                    id = "prayers",
                                                    label = IslamicTranslations.get("prayer_tracker", appLang),
                                                    iconRes = R.drawable.ic_menu_prayers,
                                                    accentColor = Color(0xFF1DA8B8),
                                                    testTag = "prayers_menu_item"
                                                ),
                                                MenuItem(
                                                    id = "settings",
                                                    label = IslamicTranslations.get("settings", appLang),
                                                    iconRes = R.drawable.ic_menu_settings,
                                                    accentColor = Color(0xFF9C7A3C),
                                                    testTag = "settings_menu_item"
                                                )
                                            )

                                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                                menuItems.chunked(2).forEach { rowItems ->
                                                    Row(
                                                        modifier = Modifier.fillMaxWidth(),
                                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                                    ) {
                                                        rowItems.forEach { item ->
                                                            Surface(
                                                                modifier = Modifier
                                                                    .weight(1f)
                                                                    .heightIn(min = 112.dp)
                                                                    .clickable {
                                                                        navigateTo(item.id, fromMenu = true)
                                                                    }
                                                                    .testTag(item.testTag),
                                                                shape = RoundedCornerShape(20.dp),
                                                                color = item.accentColor.copy(alpha = 0.14f),
                                                                border = BorderStroke(
                                                                    width = 1.2.dp,
                                                                    brush = Brush.verticalGradient(
                                                                        listOf(
                                                                            item.accentColor.copy(alpha = 0.85f),
                                                                            com.example.ui.theme.SanctuaryPalette.Gold.copy(alpha = 0.55f)
                                                                        )
                                                                    )
                                                                )
                                                            ) {
                                                                Column(
                                                                    modifier = Modifier
                                                                        .fillMaxWidth()
                                                                        .padding(horizontal = 10.dp, vertical = 12.dp),
                                                                    horizontalAlignment = Alignment.CenterHorizontally,
                                                                    verticalArrangement = Arrangement.Center
                                                                ) {
                                                                    Box(
                                                                        modifier = Modifier
                                                                            .size(64.dp)
                                                                            .clip(RoundedCornerShape(16.dp))
                                                                            .border(
                                                                                width = 1.5.dp,
                                                                                color = com.example.ui.theme.SanctuaryPalette.GoldBright.copy(alpha = 0.7f),
                                                                                shape = RoundedCornerShape(16.dp)
                                                                            ),
                                                                        contentAlignment = Alignment.Center
                                                                    ) {
                                                                        AsyncImage(
                                                                            model = item.iconRes,
                                                                            contentDescription = item.label,
                                                                            placeholder = if (LocalInspectionMode.current) painterResource(item.iconRes) else null,
                                                                            contentScale = ContentScale.Crop,
                                                                            modifier = Modifier
                                                                                .fillMaxSize()
                                                                                .clip(RoundedCornerShape(16.dp))
                                                                        )
                                                                    }
                                                                    Spacer(modifier = Modifier.height(8.dp))
                                                                    Surface(
                                                                        shape = RoundedCornerShape(20.dp),
                                                                        color = Color(0xFFFFF4DC).copy(alpha = 0.96f),
                                                                        border = BorderStroke(1.dp, item.accentColor.copy(alpha = 0.75f))
                                                                    ) {
                                                                        Text(
                                                                            text = item.label,
                                                                            color = Color(0xFF1F160C),
                                                                            fontSize = 12.sp,
                                                                            fontWeight = FontWeight.Bold,
                                                                            textAlign = TextAlign.Center,
                                                                            maxLines = 1,
                                                                            overflow = TextOverflow.Ellipsis,
                                                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                                                        )
                                                                    }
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
        val iconRes: Int,
        val accentColor: Color,
        val testTag: String
    )
}
