package com.example.ui.screens

import android.graphics.Canvas as AndroidCanvas
import android.graphics.Paint
import android.graphics.Path as AndroidPath
import android.graphics.Typeface
import android.graphics.text.LineBreaker
import android.os.Build
import android.text.Layout
import android.text.Spannable
import android.text.SpannableStringBuilder
import android.text.StaticLayout
import android.text.TextDirectionHeuristics
import android.text.TextPaint
import android.text.style.AbsoluteSizeSpan
import android.text.style.ForegroundColorSpan
import android.text.style.ReplacementSpan
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.widget.TextView
import androidx.core.content.res.ResourcesCompat
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import kotlin.math.sqrt
import com.example.R
import com.example.data.MushafAyah
import com.example.data.OfflineQuranStore
import com.example.data.OnlineTranslationService
import com.example.data.QuranVerse
import com.example.data.SurahMetadata
import com.example.data.SurahMetadataList
import com.example.data.WorldLanguage
import com.example.data.WorldLanguages
import com.example.ui.IslamicViewModel
import com.example.ui.theme.AppSansFontFamily
import com.example.ui.theme.QuranArabicFontFamily
import com.example.ui.theme.QuranMushafFontFamily
import com.example.ui.theme.SanctuaryBackdrop
import com.example.ui.theme.SanctuaryPalette
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

// Crisp pure-white Read Quran palette with crimson divine words & antique-bronze accents (no green, no gold)
private object MushafColors {
    val PageWhite = Color(0xFFFFFFFF)
    val HeaderInk = Color(0xFF141414)
    val SubInk = Color(0xFF666666)
    val AmberPrimary = Color(0xFFE67617)
    val AmberSoft = Color(0xFFFDF0E4)
    val Divider = Color(0xFFE6E6E6)
    val DivineRed = Color(0xFFD32F2F)     // Allah / Rabb / Huwa crimson highlight
    val AyahMarkerInk = Color(0xFF2D2217) // Deep espresso outer scalloped rosette
    val AyahMarkerFill = Color(0xFF8C714E) // Warm antique-bronze inner medallion fill
    val BannerBrown = Color(0xFF4A3826)   // Classic dark bronze Surah header border
    val BannerFill = Color(0xFFFFFFFF)
    val ArabicInk = Color(0xFF111111)
}

private val surahStartPages = listOf(
    1 to 1, 2 to 2, 3 to 50, 4 to 77, 5 to 106, 6 to 128, 7 to 151, 8 to 177, 9 to 187, 10 to 208,
    11 to 221, 12 to 235, 13 to 249, 14 to 255, 15 to 262, 16 to 267, 17 to 282, 18 to 293, 19 to 305, 20 to 312,
    21 to 322, 22 to 332, 23 to 342, 24 to 350, 25 to 359, 26 to 367, 27 to 377, 28 to 385, 29 to 396, 30 to 404,
    31 to 411, 32 to 415, 33 to 418, 34 to 428, 35 to 434, 36 to 440, 37 to 446, 38 to 453, 39 to 458, 40 to 467,
    41 to 477, 42 to 483, 43 to 489, 44 to 496, 45 to 499, 46 to 502, 47 to 507, 48 to 511, 49 to 515, 50 to 518,
    51 to 520, 52 to 523, 53 to 526, 54 to 528, 55 to 531, 56 to 534, 57 to 537, 58 to 542, 59 to 545, 60 to 549,
    61 to 551, 62 to 553, 63 to 554, 64 to 556, 65 to 558, 66 to 560, 67 to 562, 68 to 564, 69 to 566, 70 to 568,
    71 to 570, 72 to 572, 73 to 574, 74 to 575, 75 to 577, 76 to 578, 77 to 580, 78 to 582, 79 to 583, 80 to 585,
    81 to 586, 82 to 587, 83 to 587, 84 to 589, 85 to 590, 86 to 591, 87 to 591, 88 to 592, 89 to 593, 90 to 594,
    91 to 595, 92 to 595, 93 to 596, 94 to 596, 95 to 597, 96 to 597, 97 to 598, 98 to 598, 99 to 599, 100 to 599,
    101 to 600, 102 to 600, 103 to 601, 104 to 601, 105 to 601, 106 to 602, 107 to 602, 108 to 602, 109 to 603, 110 to 603,
    111 to 603, 112 to 604, 113 to 604, 114 to 604
)

private val juzStartPages = listOf(
    1 to 1, 2 to 22, 3 to 42, 4 to 62, 5 to 82, 6 to 102, 7 to 121, 8 to 142, 9 to 162, 10 to 182,
    11 to 201, 12 to 222, 13 to 242, 14 to 262, 15 to 282, 16 to 302, 17 to 322, 18 to 342, 19 to 362, 20 to 382,
    21 to 402, 22 to 422, 23 to 442, 24 to 462, 25 to 482, 26 to 502, 27 to 522, 28 to 542, 29 to 562, 30 to 582
)

private fun getSurahForPage(page: Int): SurahMetadata {
    val surahNum = surahStartPages.lastOrNull { it.second <= page }?.first ?: 1
    return SurahMetadataList.surahs.find { it.number == surahNum } ?: SurahMetadataList.surahs.first()
}

private fun getJuzForPage(page: Int): Int {
    return juzStartPages.lastOrNull { it.second <= page }?.first ?: 1
}

private enum class MushafStage { COVER, INDEX, READER }

@Composable
fun QuranScreen(
    viewModel: IslamicViewModel,
    onBack: () -> Unit,
    isTranslationMode: Boolean = false,
    modifier: Modifier = Modifier
) {
    if (isTranslationMode) {
        QuranTranslationFlow(viewModel = viewModel, onBack = onBack, modifier = modifier)
    } else {
        MushafFlow(viewModel = viewModel, onBack = onBack, modifier = modifier)
    }
}

// =====================================================================
// MUSHAF FLOW: Real Cover Photo -> Read Quran Index -> Crisp White Page
// =====================================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MushafFlow(
    viewModel: IslamicViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val appLang by viewModel.appLanguage.collectAsState()
    val mushafPage by viewModel.mushafPage.collectAsState()
    val pageBookmarks by viewModel.bookmarkedPages.collectAsState()

    var stage by remember { mutableStateOf(MushafStage.COVER) }
    var showPageJumpDialog by remember { mutableStateOf(false) }

    BackHandler(enabled = stage != MushafStage.COVER) {
        stage = when (stage) {
            MushafStage.READER -> MushafStage.INDEX
            MushafStage.INDEX -> MushafStage.COVER
            MushafStage.COVER -> MushafStage.COVER
        }
    }

    when (stage) {
        MushafStage.COVER -> {
            // Stage 1: Real Holy Quran Cover Photograph
            val previewPainter = if (LocalInspectionMode.current) {
                painterResource(R.drawable.img_quran_cover_1798100913397)
            } else null

            Box(
                modifier = modifier
                    .fillMaxSize()
                    .background(Color(0xFF0A261B))
                    .clickable { stage = MushafStage.INDEX }
            ) {
                AsyncImage(
                    model = R.drawable.img_quran_cover_1798100913397,
                    contentDescription = "Holy Quran Medina Mushaf Cover",
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                // Subtle top scrim for Back button
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                        .background(
                            Brush.verticalGradient(listOf(Color.Black.copy(alpha = 0.55f), Color.Transparent))
                        )
                        .align(Alignment.TopCenter)
                )

                // Back button
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .statusBarsPadding()
                        .padding(8.dp)
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Color.Black.copy(alpha = 0.35f))
                        .align(Alignment.TopStart)
                        .testTag("quran_cover_back_btn")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.White
                    )
                }

                // Bottom gradient scrim + Open Quran button
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color.Black.copy(alpha = 0.72f))
                            )
                        )
                        .navigationBarsPadding()
                        .padding(horizontal = 24.dp, vertical = 28.dp)
                        .align(Alignment.BottomCenter),
                    contentAlignment = Alignment.Center
                ) {
                    Button(
                        onClick = { stage = MushafStage.INDEX },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFD9B454),
                            contentColor = Color(0xFF072419)
                        ),
                        shape = RoundedCornerShape(28.dp),
                        contentPadding = PaddingValues(horizontal = 32.dp, vertical = 14.dp),
                        modifier = Modifier
                            .heightIn(min = 52.dp)
                            .testTag("open_mushaf_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoStories,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = when (appLang) {
                                "am" -> "ቁርኣን አንብብ (ክፈት)"
                                "ar" -> "افتح المصحف"
                                else -> "Read Quran"
                            },
                            fontFamily = AppSansFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }
                }
            }
        }

        MushafStage.INDEX -> {
            // Stage 2: Clean White "Read Quran" Index (Surah | Juz | Bookmark)
            var selectedTab by remember { mutableStateOf(0) } // 0=Surah, 1=Juz, 2=Bookmark
            var searchOpen by remember { mutableStateOf(false) }
            var searchQuery by remember { mutableStateOf("") }

            val surahs = remember { SurahMetadataList.surahs }
            val filteredSurahs = remember(searchQuery) {
                if (searchQuery.isBlank()) surahs
                else {
                    val q = searchQuery.trim()
                    surahs.filter {
                        it.nameEnglish.contains(q, ignoreCase = true) ||
                            it.nameAmharic.contains(q, ignoreCase = true) ||
                            it.nameArabic.contains(q, ignoreCase = true) ||
                            it.number.toString() == q
                    }
                }
            }

            Scaffold(
                containerColor = MushafColors.PageWhite,
                topBar = {
                    TopAppBar(
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MushafColors.PageWhite,
                            titleContentColor = MushafColors.HeaderInk
                        ),
                        navigationIcon = {
                            IconButton(onClick = { stage = MushafStage.COVER }) {
                                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = MushafColors.HeaderInk)
                            }
                        },
                        title = {
                            Text(
                                text = if (appLang == "am") "ቁርኣን አንብብ" else if (appLang == "ar") "اقرأ القرآن" else "Read Quran",
                                fontFamily = AppSansFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 20.sp,
                                color = MushafColors.HeaderInk
                            )
                        },
                        actions = {
                            IconButton(onClick = {
                                searchOpen = !searchOpen
                                if (!searchOpen) searchQuery = ""
                            }) {
                                Icon(
                                    imageVector = if (searchOpen) Icons.Default.Close else Icons.Default.Search,
                                    contentDescription = "Search",
                                    tint = MushafColors.HeaderInk
                                )
                            }
                        }
                    )
                }
            ) { innerPadding ->
                Column(
                    modifier = modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .background(MushafColors.PageWhite)
                ) {
                    HorizontalDivider(color = MushafColors.Divider)

                    if (searchOpen) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = {
                                Text(
                                    text = if (appLang == "am") "ሱራ ፈልግ..." else "Search Surah...",
                                    fontFamily = AppSansFontFamily,
                                    color = MushafColors.SubInk
                                )
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MushafColors.AmberPrimary,
                                unfocusedBorderColor = MushafColors.Divider,
                                focusedTextColor = MushafColors.HeaderInk,
                                unfocusedTextColor = MushafColors.HeaderInk,
                                cursorColor = MushafColors.AmberPrimary
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 10.dp)
                        )
                    }

                    // 3 Pill Tabs: Surah | Juz | Bookmark
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        val tabTitles = listOf(
                            if (appLang == "am") "ሱራ" else if (appLang == "ar") "سورة" else "Surah",
                            if (appLang == "am") "ጁዝ" else if (appLang == "ar") "جزء" else "Juz",
                            if (appLang == "am") "ዕልባት" else if (appLang == "ar") "إشارة" else "Bookmark"
                        )
                        tabTitles.forEachIndexed { idx, label ->
                            val selected = selectedTab == idx
                            Surface(
                                onClick = { selectedTab = idx },
                                shape = RoundedCornerShape(22.dp),
                                color = if (selected) MushafColors.AmberPrimary else MushafColors.AmberSoft,
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 42.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = label,
                                        fontFamily = AppSansFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = if (selected) Color.White else MushafColors.HeaderInk
                                    )
                                }
                            }
                        }
                    }

                    // Tab List Content
                    when (selectedTab) {
                        0 -> {
                            LazyColumn(modifier = Modifier.fillMaxSize()) {
                                items(filteredSurahs, key = { it.number }) { surah ->
                                    val startPage = surahStartPages.find { it.first == surah.number }?.second ?: 1
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                viewModel.setMushafPage(startPage)
                                                stage = MushafStage.READER
                                            }
                                            .padding(horizontal = 18.dp, vertical = 14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        OrnamentalNumberBadge(number = surah.number)
                                        Spacer(modifier = Modifier.width(16.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = if (appLang == "am") surah.nameAmharic else surah.nameEnglish,
                                                fontFamily = AppSansFontFamily,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 16.sp,
                                                color = MushafColors.HeaderInk
                                            )
                                            Spacer(modifier = Modifier.height(2.dp))
                                            Text(
                                                text = if (appLang == "am") "(${surah.verseCount} አያቶች)" else "(${surah.verseCount} Ayahs)",
                                                fontFamily = AppSansFontFamily,
                                                fontSize = 12.sp,
                                                color = MushafColors.SubInk
                                            )
                                        }
                                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                            Text(
                                                text = surah.nameArabic,
                                                fontFamily = QuranArabicFontFamily,
                                                fontSize = 21.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = MushafColors.HeaderInk
                                            )
                                        }
                                    }
                                    HorizontalDivider(
                                        color = MushafColors.Divider,
                                        modifier = Modifier.padding(horizontal = 18.dp)
                                    )
                                }
                            }
                        }

                        1 -> {
                            LazyColumn(modifier = Modifier.fillMaxSize()) {
                                items((1..30).toList(), key = { it }) { juzNum ->
                                    val startPage = juzStartPages.find { it.first == juzNum }?.second ?: 1
                                    val startSurah = getSurahForPage(startPage)
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                viewModel.setMushafPage(startPage)
                                                stage = MushafStage.READER
                                            }
                                            .padding(horizontal = 18.dp, vertical = 14.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        OrnamentalNumberBadge(number = juzNum)
                                        Spacer(modifier = Modifier.width(16.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = if (appLang == "am") "ጁዝ $juzNum" else "Juz $juzNum",
                                                fontFamily = AppSansFontFamily,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 16.sp,
                                                color = MushafColors.HeaderInk
                                            )
                                            Text(
                                                text = "${startSurah.nameEnglish} • Page $startPage",
                                                fontFamily = AppSansFontFamily,
                                                fontSize = 12.sp,
                                                color = MushafColors.SubInk
                                            )
                                        }
                                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                            Text(
                                                text = "الجزء ${toArabicDigits(juzNum)}",
                                                fontFamily = QuranArabicFontFamily,
                                                fontSize = 19.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = MushafColors.HeaderInk
                                            )
                                        }
                                    }
                                    HorizontalDivider(
                                        color = MushafColors.Divider,
                                        modifier = Modifier.padding(horizontal = 18.dp)
                                    )
                                }
                            }
                        }

                        2 -> {
                            if (pageBookmarks.isEmpty()) {
                                Box(
                                    modifier = Modifier.fillMaxSize(),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Icon(
                                            imageVector = Icons.Outlined.BookmarkBorder,
                                            contentDescription = null,
                                            tint = MushafColors.AmberPrimary.copy(alpha = 0.55f),
                                            modifier = Modifier.size(48.dp)
                                        )
                                        Spacer(modifier = Modifier.height(10.dp))
                                        Text(
                                            text = if (appLang == "am") "ምንም የተቀመጠ ገጽ የለም" else "No bookmarked pages yet",
                                            fontFamily = AppSansFontFamily,
                                            fontSize = 14.sp,
                                            color = MushafColors.SubInk
                                        )
                                    }
                                }
                            } else {
                                val sorted = pageBookmarks.toList().sorted()
                                LazyColumn(modifier = Modifier.fillMaxSize()) {
                                    items(sorted, key = { it }) { page ->
                                        val surah = getSurahForPage(page)
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable {
                                                    viewModel.setMushafPage(page)
                                                    stage = MushafStage.READER
                                                }
                                                .padding(horizontal = 18.dp, vertical = 14.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            OrnamentalNumberBadge(number = page)
                                            Spacer(modifier = Modifier.width(16.dp))
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = if (appLang == "am") "ገጽ $page" else "Page $page",
                                                    fontFamily = AppSansFontFamily,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 16.sp,
                                                    color = MushafColors.HeaderInk
                                                )
                                                Text(
                                                    text = "${surah.nameEnglish} • Juz ${getJuzForPage(page)}",
                                                    fontFamily = AppSansFontFamily,
                                                    fontSize = 12.sp,
                                                    color = MushafColors.SubInk
                                                )
                                            }
                                            IconButton(onClick = { viewModel.togglePageBookmark(page) }) {
                                                Icon(
                                                    imageVector = Icons.Default.DeleteOutline,
                                                    contentDescription = "Remove",
                                                    tint = MushafColors.SubInk
                                                )
                                            }
                                        }
                                        HorizontalDivider(
                                            color = MushafColors.Divider,
                                            modifier = Modifier.padding(horizontal = 18.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        MushafStage.READER -> {
            // Stage 3: Crisp White Read Quran Mushaf Page (RTL 604-page swipe, 100% offline, NO green/gold)
            val context = LocalContext.current
            val pagerState = rememberPagerState(
                initialPage = (mushafPage - 1).coerceIn(0, 603),
                pageCount = { 604 }
            )

            // Sync pager swipes -> ViewModel page state
            LaunchedEffect(pagerState.currentPage) {
                val target = pagerState.currentPage + 1
                if (target != mushafPage) {
                    viewModel.setMushafPage(target)
                }
            }
            // Sync ViewModel jumps (prev/next buttons, jump dialog, index) -> pager
            LaunchedEffect(mushafPage) {
                val desired = (mushafPage - 1).coerceIn(0, 603)
                if (pagerState.currentPage != desired) {
                    pagerState.scrollToPage(desired)
                }
            }

            val isBookmarked = pageBookmarks.contains(mushafPage)

            Scaffold(
                containerColor = MushafColors.PageWhite,
                topBar = {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MushafColors.PageWhite)
                    ) {
                        TopAppBar(
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MushafColors.PageWhite,
                                titleContentColor = MushafColors.HeaderInk
                            ),
                            navigationIcon = {
                                IconButton(
                                    onClick = { stage = MushafStage.INDEX },
                                    modifier = Modifier.testTag("mushaf_reader_back")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = "Back",
                                        tint = MushafColors.HeaderInk
                                    )
                                }
                            },
                            title = {
                                Text(
                                    text = if (appLang == "am") "ቁርኣን አንብብ" else if (appLang == "ar") "اقرأ القرآن" else "Read Quran",
                                    fontFamily = AppSansFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 19.sp,
                                    color = MushafColors.HeaderInk
                                )
                            },
                            actions = {
                                IconButton(
                                    onClick = { viewModel.togglePageBookmark(mushafPage) },
                                    modifier = Modifier.testTag("mushaf_reader_bookmark")
                                ) {
                                    Icon(
                                        imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Outlined.BookmarkBorder,
                                        contentDescription = "Bookmark page",
                                        tint = MushafColors.AmberPrimary
                                    )
                                }
                                IconButton(
                                    onClick = { stage = MushafStage.INDEX },
                                    modifier = Modifier.testTag("mushaf_reader_pages")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.CollectionsBookmark,
                                        contentDescription = "Index",
                                        tint = MushafColors.AmberPrimary
                                    )
                                }
                            }
                        )
                        HorizontalDivider(color = MushafColors.Divider, thickness = 1.dp)
                    }
                },
                bottomBar = {
                    // Clean bottom nav bar matching screenshot: <  [128]  >
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MushafColors.PageWhite)
                            .navigationBarsPadding()
                    ) {
                        HorizontalDivider(color = MushafColors.Divider, thickness = 1.dp)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 32.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = { if (mushafPage > 1) viewModel.setMushafPage(mushafPage - 1) },
                                enabled = mushafPage > 1,
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ChevronLeft,
                                    contentDescription = "Previous page",
                                    tint = if (mushafPage > 1) MushafColors.AmberPrimary else Color(0xFFD5C7BA),
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            Surface(
                                onClick = { showPageJumpDialog = true },
                                shape = RoundedCornerShape(26.dp),
                                color = MushafColors.AmberSoft,
                                border = BorderStroke(1.dp, MushafColors.AmberPrimary.copy(alpha = 0.25f)),
                                modifier = Modifier
                                    .widthIn(min = 80.dp)
                                    .heightIn(min = 48.dp)
                                    .testTag("mushaf_page_pill")
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.padding(horizontal = 22.dp, vertical = 8.dp)
                                ) {
                                    // Crisp hollow/outlined page number matching reference Mushaf style
                                    val pageText = mushafPage.toString()
                                    BasicText(
                                        text = pageText,
                                        style = TextStyle(
                                            fontFamily = AppSansFontFamily,
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 18.sp,
                                            color = MushafColors.HeaderInk,
                                            drawStyle = Stroke(width = 3.0f, join = StrokeJoin.Round)
                                        )
                                    )
                                    BasicText(
                                        text = pageText,
                                        style = TextStyle(
                                            fontFamily = AppSansFontFamily,
                                            fontWeight = FontWeight.ExtraBold,
                                            fontSize = 18.sp,
                                            color = Color.White
                                        )
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(16.dp))
                            IconButton(
                                onClick = { if (mushafPage < 604) viewModel.setMushafPage(mushafPage + 1) },
                                enabled = mushafPage < 604,
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ChevronRight,
                                    contentDescription = "Next page",
                                    tint = if (mushafPage < 604) MushafColors.AmberPrimary else Color(0xFFD5C7BA),
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                // Right-to-left HorizontalPager across all 604 offline Madinah Mushaf pages
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    HorizontalPager(
                        state = pagerState,
                        beyondViewportPageCount = 1,
                        modifier = modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .background(MushafColors.PageWhite)
                            .testTag("mushaf_rtl_pager")
                    ) { pageIdx ->
                        val pageNum = pageIdx + 1
                        var pageAyahs by remember(pageNum) { mutableStateOf<List<MushafAyah>?>(null) }
                        LaunchedEffect(pageNum) {
                            pageAyahs = OfflineQuranStore.getPageAyahs(context, pageNum)
                        }

                        var scale by remember(pageNum) { mutableFloatStateOf(1f) }
                        var offset by remember(pageNum) { mutableStateOf(Offset.Zero) }
                        val transformState = rememberTransformableState { zoomChange, offsetChange, _ ->
                            val newScale = (scale * zoomChange).coerceIn(1f, 3.0f)
                            scale = newScale
                            offset = if (newScale > 1f) offset + offsetChange else Offset.Zero
                        }

                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(MushafColors.PageWhite)
                                    .pointerInput(pageNum) {
                                        detectTapGestures(onDoubleTap = {
                                            if (scale > 1.05f) {
                                                scale = 1f
                                                offset = Offset.Zero
                                            } else {
                                                scale = 1.65f
                                            }
                                        })
                                    }
                                    .then(
                                        if (scale > 1.02f) Modifier.transformable(state = transformState) else Modifier
                                    )
                            ) {
                                val loaded = pageAyahs
                                if (loaded == null) {
                                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                        CircularProgressIndicator(color = MushafColors.AmberPrimary)
                                    }
                                } else {
                                    val scrollState = rememberScrollState(0)
                                    val blocks = remember(loaded) {
                                        val list = mutableListOf<Pair<Int, MutableList<MushafAyah>>>()
                                        for (a in loaded) {
                                            if (list.isEmpty() || list.last().first != a.surahNumber) {
                                                list.add(a.surahNumber to mutableListOf(a))
                                            } else {
                                                list.last().second.add(a)
                                            }
                                        }
                                        list
                                    }

                                    val density = LocalDensity.current
                                    BoxWithConstraints(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .graphicsLayer(
                                                scaleX = scale,
                                                scaleY = scale,
                                                translationX = offset.x,
                                                translationY = offset.y
                                            )
                                    ) {
                                        val viewportWidthDp = maxWidth
                                        val viewportHeightDp = maxHeight
                                        val viewportHeightPx = with(density) { viewportHeightDp.toPx() }
                                        val pagePadH = 2.dp
                                        val pagePadV = if (pageNum == 1) 10.dp else 3.dp
                                        val contentWidthDp = (viewportWidthDp - pagePadH * 2).coerceAtLeast(180.dp)
                                        val bannerHeightDp = contentWidthDp / (1324f / 220f)
                                        val mushafTypeface = remember(context) {
                                            ResourcesCompat.getFont(context, R.font.scheherazade_medium) ?: Typeface.DEFAULT
                                        }
                                        val boldArabicTypeface = remember(context) {
                                            ResourcesCompat.getFont(context, R.font.amiri_bold) ?: Typeface.DEFAULT_BOLD
                                        }

                                        val bannerCount = blocks.count { (sNum, ayahs) ->
                                            ayahs.firstOrNull()?.ayahNumber == 1 &&
                                                SurahMetadataList.surahs.any { it.number == sNum }
                                        }
                                        val bismillahCount = blocks.count { (sNum, ayahs) ->
                                            ayahs.firstOrNull()?.ayahNumber == 1 && sNum != 1 && sNum != 9
                                        }
                                        val baseCharCount = remember(loaded) {
                                            loaded.sumOf { a -> stripDiacritics(a.textArabic).length }
                                        }
                                        val totalAyahCount = loaded.size

                                        val initialFontSp = remember(pageNum, viewportWidthDp, viewportHeightDp, baseCharCount, totalAyahCount, bannerCount, bismillahCount) {
                                            val availH = (viewportHeightDp - pagePadV * 2 -
                                                (bannerHeightDp + 3.dp) * bannerCount -
                                                38.dp * bismillahCount -
                                                ((blocks.size - 1).coerceAtLeast(0) * 4).dp
                                                ).value.coerceAtLeast(120f)
                                            val effectiveChars = (baseCharCount + totalAyahCount * 4.2f).coerceAtLeast(120f)
                                            val rawEstimate = sqrt(availH * contentWidthDp.value / (0.58f * effectiveChars)) * 0.96f
                                            rawEstimate.coerceIn(16.0f, 25.5f)
                                        }

                                        var autoFitScale by remember(pageNum, initialFontSp) { mutableFloatStateOf(1f) }
                                        val bodyFontSp = (initialFontSp * autoFitScale).coerceIn(14.5f, 25.5f)
                                        val bismillahFontSp = (bodyFontSp * 1.14f).coerceIn(20f, 29f)
                                        val scrollState = rememberScrollState(0)

                                        Column(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .verticalScroll(scrollState),
                                            verticalArrangement = Arrangement.Top
                                        ) {
                                            Column(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(horizontal = pagePadH, vertical = pagePadV)
                                                    .onSizeChanged { size ->
                                                        val totalRenderedPx = size.height.toFloat() + with(density) { (pagePadV * 2).toPx() }
                                                        if (totalRenderedPx > viewportHeightPx + 4f && autoFitScale > 0.72f) {
                                                            val ratio = (viewportHeightPx / totalRenderedPx).coerceIn(0.82f, 0.96f)
                                                            autoFitScale = (autoFitScale * ratio).coerceAtLeast(0.72f)
                                                        }
                                                    },
                                                verticalArrangement = Arrangement.spacedBy(if (pageNum == 1) 10.dp else 4.dp)
                                            ) {
                                                blocks.forEach { (sNum, ayahs) ->
                                                    val sMeta = SurahMetadataList.surahs.find { it.number == sNum }
                                                    val startsSurah = ayahs.firstOrNull()?.ayahNumber == 1
                                                    val centerAlignSurah = sNum == 1 || (sNum == 2 && pageNum == 2)

                                                    if (startsSurah && sMeta != null) {
                                                        ClassicalSurahBanner(surah = sMeta)
                                                        if (sNum != 1 && sNum != 9) {
                                                            // Classic stretched calligraphic Bismillah with guaranteed crimson Allah highlight
                                                            val calligraphicBismillah = remember {
                                                                buildAnnotatedString {
                                                                    withStyle(SpanStyle(color = MushafColors.ArabicInk)) {
                                                                        append("بِسْـــمِ ")
                                                                    }
                                                                    withStyle(SpanStyle(color = MushafColors.DivineRed)) {
                                                                        append("ٱللَّهِ")
                                                                    }
                                                                    withStyle(SpanStyle(color = MushafColors.ArabicInk)) {
                                                                        append(" ٱلرَّحْمَٰنِ ٱلرَّحِـــيمِ")
                                                                    }
                                                                }
                                                            }
                                                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                                                BasicText(
                                                                    text = calligraphicBismillah,
                                                                    style = TextStyle(
                                                                        fontFamily = QuranArabicFontFamily,
                                                                        fontSize = bismillahFontSp.sp,
                                                                        lineHeight = (bismillahFontSp * 1.38f).sp,
                                                                        letterSpacing = 0.sp,
                                                                        fontWeight = FontWeight.Bold,
                                                                        textAlign = TextAlign.Center
                                                                    ),
                                                                    modifier = Modifier
                                                                        .fillMaxWidth()
                                                                        .padding(top = 1.dp, bottom = 1.dp)
                                                                )
                                                            }
                                                        }
                                                    }

                                                    // True native Android edge-to-edge RTL inter-word justification
                                                    // with tight printed-Mushaf density and StaticLayout optimization
                                                    // so EVERY line (including the last line) fills edge-to-edge.
                                                    val densityPx = density.density
                                                    val scaledDensityPx = density.fontScale * densityPx
                                                    val blockCharShare = remember(sNum, ayahs, baseCharCount) {
                                                        val c = ayahs.sumOf { stripDiacritics(it.textArabic).length }.coerceAtLeast(1)
                                                        c.toFloat() / baseCharCount.coerceAtLeast(1).toFloat()
                                                    }
                                                    val tvPadHPx = (3f * densityPx).toInt()
                                                    val widthPx = (with(density) { contentWidthDp.roundToPx() } - tvPadHPx * 2).coerceAtLeast(120)
                                                    val totalAvailBodyPx = with(density) {
                                                        (viewportHeightDp - pagePadV * 2 -
                                                            (bannerHeightDp + 3.dp) * bannerCount -
                                                            38.dp * bismillahCount -
                                                            ((blocks.size - 1).coerceAtLeast(0) * 4).dp
                                                            ).coerceAtLeast(120.dp).toPx()
                                                    }
                                                    val blockMaxHeightPx = (totalAvailBodyPx * blockCharShare).coerceAtLeast(80f)
                                                    val targetLineCount = when {
                                                        blocks.size == 1 && bannerCount == 0 -> 15
                                                        blocks.size == 1 && bannerCount == 1 && bismillahCount == 1 -> 13
                                                        else -> null
                                                    }
                                                    val lineSpacingMult = if (pageNum == 1) 1.00f else 0.85f

                                                    val fitResult = remember(
                                                        sNum, ayahs, widthPx, blockMaxHeightPx, bodyFontSp, densityPx, scaledDensityPx, centerAlignSurah
                                                    ) {
                                                        if (centerAlignSurah) {
                                                            MushafFitResult(
                                                                fontSp = bodyFontSp,
                                                                spannable = buildMushafSpannable(
                                                                    surahNumber = sNum,
                                                                    ayahs = ayahs,
                                                                    bodyFontPx = bodyFontSp * scaledDensityPx,
                                                                    density = densityPx,
                                                                    numeralTypeface = boldArabicTypeface,
                                                                    forceJustifyLastLine = false
                                                                )
                                                            )
                                                        } else {
                                                            optimizeMushafBlockFit(
                                                                surahNumber = sNum,
                                                                ayahs = ayahs,
                                                                widthPx = widthPx,
                                                                maxHeightPx = blockMaxHeightPx,
                                                                baseFontSp = bodyFontSp,
                                                                targetLines = targetLineCount,
                                                                lineSpacingMult = lineSpacingMult,
                                                                density = densityPx,
                                                                scaledDensity = scaledDensityPx,
                                                                mushafTypeface = mushafTypeface,
                                                                numeralTypeface = boldArabicTypeface
                                                            )
                                                        }
                                                    }

                                                    AndroidView(
                                                        factory = { ctx ->
                                                            TextView(ctx).apply {
                                                                layoutDirection = View.LAYOUT_DIRECTION_RTL
                                                                textDirection = View.TEXT_DIRECTION_RTL
                                                                setTextColor(android.graphics.Color.parseColor("#111111"))
                                                                typeface = mushafTypeface
                                                                includeFontPadding = true
                                                                isClickable = false
                                                                isFocusable = false
                                                                setTextIsSelectable(false)
                                                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                                                                    hyphenationFrequency = Layout.HYPHENATION_FREQUENCY_NONE
                                                                    breakStrategy = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                                                                        LineBreaker.BREAK_STRATEGY_HIGH_QUALITY
                                                                    } else {
                                                                        Layout.BREAK_STRATEGY_HIGH_QUALITY
                                                                    }
                                                                }
                                                            }
                                                        },
                                                        update = { tv ->
                                                            tv.setPadding(tvPadHPx, 0, tvPadHPx, 0)
                                                            tv.typeface = mushafTypeface
                                                            tv.setTextColor(android.graphics.Color.parseColor("#111111"))
                                                            tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, fitResult.fontSp)
                                                            tv.setLineSpacing(0f, if (pageNum == 1) 1.04f else lineSpacingMult)
                                                            tv.letterSpacing = -0.01f
                                                            if (centerAlignSurah) {
                                                                tv.gravity = Gravity.CENTER_HORIZONTAL
                                                                tv.textAlignment = View.TEXT_ALIGNMENT_CENTER
                                                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                                                                    tv.justificationMode = LineBreaker.JUSTIFICATION_MODE_NONE
                                                                } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                                                    tv.justificationMode = Layout.JUSTIFICATION_MODE_NONE
                                                                }
                                                            } else {
                                                                tv.gravity = Gravity.RIGHT
                                                                tv.textAlignment = View.TEXT_ALIGNMENT_VIEW_START
                                                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                                                                    tv.justificationMode = LineBreaker.JUSTIFICATION_MODE_INTER_WORD
                                                                } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                                                    tv.justificationMode = Layout.JUSTIFICATION_MODE_INTER_WORD
                                                                }
                                                            }
                                                            tv.setText(fitResult.spannable, TextView.BufferType.SPANNABLE)
                                                            tv.invalidate()
                                                        },
                                                        modifier = Modifier
                                                            .fillMaxWidth()
                                                            .padding(top = if (sNum == 1) 8.dp else 0.dp)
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
    }

    // Page Jump Slider Dialog
    if (showPageJumpDialog) {
        var sliderValue by remember { mutableStateOf(mushafPage.toFloat()) }
        Dialog(onDismissRequest = { showPageJumpDialog = false }) {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = MushafColors.PageWhite,
                border = BorderStroke(1.dp, MushafColors.Divider)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (appLang == "am") "ወደ ገጽ ሂድ" else "Jump to Page",
                        fontFamily = AppSansFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        color = MushafColors.HeaderInk
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = sliderValue.toInt().toString(),
                        fontFamily = AppSansFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 28.sp,
                        color = MushafColors.AmberPrimary
                    )
                    Slider(
                        value = sliderValue,
                        onValueChange = { sliderValue = it },
                        valueRange = 1f..604f,
                        colors = SliderDefaults.colors(
                            thumbColor = MushafColors.AmberPrimary,
                            activeTrackColor = MushafColors.AmberPrimary,
                            inactiveTrackColor = MushafColors.AmberSoft
                        )
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        TextButton(onClick = { showPageJumpDialog = false }) {
                            Text(if (appLang == "am") "ተው" else "Cancel", color = MushafColors.SubInk)
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(
                            onClick = {
                                viewModel.setMushafPage(sliderValue.toInt())
                                showPageJumpDialog = false
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MushafColors.AmberPrimary,
                                contentColor = Color.White
                            )
                        ) {
                            Text(if (appLang == "am") "ሂድ" else "Go", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

// =====================================================================
// TRANSLATION FLOW: ALL 114 Surahs Offline + 65+ World Languages Online
// =====================================================================
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun QuranTranslationFlow(
    viewModel: IslamicViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val appLang by viewModel.appLanguage.collectAsState()
    val transLangCode by viewModel.quranTranslationLang.collectAsState()
    val onlineEnabled by viewModel.onlineAutoTranslateEnabled.collectAsState()
    val allBookmarks by viewModel.allBookmarks.collectAsState(emptyList())

    val activeTransLang = remember(transLangCode) { WorldLanguages.findByCode(transLangCode) }

    var searchQuery by remember { mutableStateOf("") }
    var selectedSurahNumber by remember { mutableStateOf<Int?>(null) }
    var scrollTargetVerse by remember { mutableStateOf<Int?>(null) }
    var indexTab by remember { mutableStateOf(0) } // 0 = Surahs, 1 = Bookmarks
    var showLanguagePicker by remember { mutableStateOf(false) }

    val surahs = remember { SurahMetadataList.surahs }
    val filteredSurahs = remember(searchQuery) {
        if (searchQuery.isBlank()) surahs
        else {
            val q = searchQuery.trim()
            surahs.filter {
                it.nameEnglish.contains(q, ignoreCase = true) ||
                    it.nameAmharic.contains(q, ignoreCase = true) ||
                    it.nameArabic.contains(q, ignoreCase = true) ||
                    it.number.toString() == q
            }
        }
    }

    BackHandler(enabled = selectedSurahNumber != null) {
        selectedSurahNumber = null
        scrollTargetVerse = null
    }

    Scaffold(
        containerColor = SanctuaryPalette.DeepNight,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SanctuaryPalette.DeepNight,
                    titleContentColor = SanctuaryPalette.GoldBright
                ),
                navigationIcon = {
                    IconButton(onClick = {
                        if (selectedSurahNumber != null) {
                            selectedSurahNumber = null
                            scrollTargetVerse = null
                        } else {
                            onBack()
                        }
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = SanctuaryPalette.GoldBright
                        )
                    }
                },
                title = {
                    val title = if (selectedSurahNumber == null) {
                        if (appLang == "am") "የቁርኣን ትርጉም" else "Quran Translation"
                    } else {
                        val s = surahs.find { it.number == selectedSurahNumber }
                        s?.let { "${it.number}. ${if (appLang == "am") it.nameAmharic else it.nameEnglish}" } ?: ""
                    }
                    Text(
                        text = title,
                        fontFamily = AppSansFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                actions = {
                    // World Language Switcher Chip
                    Surface(
                        onClick = { showLanguagePicker = true },
                        shape = RoundedCornerShape(12.dp),
                        color = SanctuaryPalette.GoldSubtleBg,
                        border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong),
                        modifier = Modifier
                            .padding(end = 10.dp)
                            .heightIn(min = 40.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Translate,
                                contentDescription = "Language",
                                tint = SanctuaryPalette.GoldBright,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(5.dp))
                            Text(
                                text = activeTransLang.code.uppercase(),
                                fontFamily = AppSansFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = SanctuaryPalette.GoldBright
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        SanctuaryBackdrop(modifier = modifier.padding(innerPadding)) {
            if (selectedSurahNumber == null) {
                Column(modifier = Modifier.fillMaxSize()) {
                    // Surah / Saved Ayah Bookmarks Tabs
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        val surahTabLabel = when (appLang) {
                            "am" -> "ሱራዎች (114)"
                            "ar" -> "السور (١١٤)"
                            else -> "Surahs (114)"
                        }
                        val bookmarkTabLabel = when (appLang) {
                            "am" -> "ዕልባቶች (${allBookmarks.size})"
                            "ar" -> "المحفوظات (${allBookmarks.size})"
                            else -> "Bookmarks (${allBookmarks.size})"
                        }
                        listOf(
                            surahTabLabel to "translation_tab_surahs",
                            bookmarkTabLabel to "translation_tab_bookmarks"
                        ).forEachIndexed { idx, (label, tag) ->
                            val selected = indexTab == idx
                            Surface(
                                onClick = { indexTab = idx },
                                shape = RoundedCornerShape(22.dp),
                                color = if (selected) SanctuaryPalette.Gold else SanctuaryPalette.Surface,
                                border = BorderStroke(
                                    1.dp,
                                    if (selected) SanctuaryPalette.GoldBright else SanctuaryPalette.GoldBorder
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag(tag)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = label,
                                        fontFamily = AppSansFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.5.sp,
                                        color = if (selected) SanctuaryPalette.TextOnGold else SanctuaryPalette.TextPrimary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }

                    if (indexTab == 0) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = {
                                Text(
                                    text = if (appLang == "am") "ሱራ ፈልግ (ስም ወይም ቁጥር)..." else "Search Surah (name or number)...",
                                    color = SanctuaryPalette.TextSecondary
                                )
                            },
                            leadingIcon = {
                                Icon(Icons.Default.Search, contentDescription = null, tint = SanctuaryPalette.GoldBright)
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = SanctuaryPalette.TextPrimary,
                                unfocusedTextColor = SanctuaryPalette.TextPrimary,
                                focusedBorderColor = SanctuaryPalette.Gold,
                                unfocusedBorderColor = SanctuaryPalette.GoldBorder,
                                focusedContainerColor = SanctuaryPalette.Surface,
                                unfocusedContainerColor = SanctuaryPalette.Surface
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 16.dp, end = 16.dp, bottom = 10.dp)
                        )

                        LazyColumn(
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(filteredSurahs, key = { it.number }) { surah ->
                                Surface(
                                    onClick = {
                                        scrollTargetVerse = null
                                        selectedSurahNumber = surah.number
                                    },
                                    shape = RoundedCornerShape(16.dp),
                                    color = SanctuaryPalette.Surface,
                                    border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 14.dp, vertical = 13.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(40.dp)
                                                .clip(CircleShape)
                                                .background(SanctuaryPalette.GoldSubtleBg)
                                                .border(1.dp, SanctuaryPalette.Gold.copy(alpha = 0.5f), CircleShape),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = surah.number.toString(),
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 13.sp,
                                                color = SanctuaryPalette.GoldBright
                                            )
                                        }
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = if (appLang == "am") surah.nameAmharic else surah.nameEnglish,
                                                fontWeight = FontWeight.SemiBold,
                                                fontSize = 15.sp,
                                                color = SanctuaryPalette.TextPrimary
                                            )
                                            Text(
                                                text = if (appLang == "am") "${surah.nameEnglish} • ${surah.verseCount} አያቶች" else "${surah.nameAmharic} • ${surah.verseCount} ayahs",
                                                fontSize = 12.sp,
                                                color = SanctuaryPalette.TextSecondary
                                            )
                                        }
                                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                            Text(
                                                text = surah.nameArabic,
                                                fontFamily = QuranArabicFontFamily,
                                                fontSize = 20.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = SanctuaryPalette.GoldBright
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        if (allBookmarks.isEmpty()) {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxWidth(),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    modifier = Modifier.padding(24.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.BookmarkBorder,
                                        contentDescription = null,
                                        tint = SanctuaryPalette.Gold.copy(alpha = 0.6f),
                                        modifier = Modifier.size(48.dp)
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = when (appLang) {
                                            "am" -> "ምንም የተቀመጠ አያት የለም። በንባብ ላይ ዕልባት ምልክቱን ይንኩ።"
                                            "ar" -> "لا توجد آيات محفوظة بعد. اضغط على أيقونة الإشارة أثناء القراءة."
                                            else -> "No saved Ayah bookmarks yet. Tap the bookmark icon on any verse."
                                        },
                                        fontSize = 14.sp,
                                        color = SanctuaryPalette.TextSecondary,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        } else {
                            LazyColumn(
                                modifier = Modifier.weight(1f),
                                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                items(allBookmarks, key = { "${it.surahNumber}:${it.verseNumber}" }) { bm ->
                                    val sMeta = surahs.find { it.number == bm.surahNumber }
                                    Surface(
                                        onClick = {
                                            scrollTargetVerse = bm.verseNumber
                                            selectedSurahNumber = bm.surahNumber
                                        },
                                        shape = RoundedCornerShape(16.dp),
                                        color = SanctuaryPalette.Surface,
                                        border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("saved_ayah_bookmark_${bm.surahNumber}_${bm.verseNumber}")
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(start = 14.dp, end = 6.dp, top = 12.dp, bottom = 12.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            OrnamentalNumberBadge(
                                                number = bm.surahNumber,
                                                ringColor = SanctuaryPalette.GoldBright,
                                                textColor = SanctuaryPalette.GoldSoft
                                            )
                                            Spacer(modifier = Modifier.width(12.dp))
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = sMeta?.let {
                                                        if (appLang == "am") it.nameAmharic else it.nameEnglish
                                                    } ?: "Surah ${bm.surahNumber}",
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 15.sp,
                                                    color = SanctuaryPalette.TextPrimary
                                                )
                                                Text(
                                                    text = when (appLang) {
                                                        "am" -> "አያ ${bm.verseNumber}"
                                                        "ar" -> "الآية ${toArabicDigits(bm.verseNumber)}"
                                                        else -> "Ayah ${bm.verseNumber}"
                                                    },
                                                    fontSize = 12.5.sp,
                                                    color = SanctuaryPalette.GoldBright
                                                )
                                            }
                                            if (sMeta != null) {
                                                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                                    Text(
                                                        text = sMeta.nameArabic,
                                                        fontFamily = QuranArabicFontFamily,
                                                        fontSize = 18.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        color = SanctuaryPalette.GoldSoft
                                                    )
                                                }
                                            }
                                            IconButton(
                                                onClick = {
                                                    viewModel.toggleBookmark(bm.surahNumber, bm.verseNumber, true)
                                                },
                                                modifier = Modifier.testTag("remove_ayah_bookmark_${bm.surahNumber}_${bm.verseNumber}")
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.DeleteOutline,
                                                    contentDescription = "Remove bookmark",
                                                    tint = SanctuaryPalette.TextSecondary
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                val surahNum = selectedSurahNumber!!
                var verses by remember(surahNum) { mutableStateOf<List<QuranVerse>?>(null) }
                var extraTranslation by remember(surahNum, transLangCode) { mutableStateOf<List<String>?>(null) }
                var isTranslatingOnline by remember(surahNum, transLangCode) { mutableStateOf(false) }
                var onlineError by remember(surahNum, transLangCode) { mutableStateOf<String?>(null) }

                LaunchedEffect(surahNum) {
                    verses = OfflineQuranStore.getSurahVerses(context, surahNum)
                }

                LaunchedEffect(surahNum, transLangCode, onlineEnabled, verses) {
                    val loaded = verses ?: return@LaunchedEffect
                    onlineError = null
                    extraTranslation = null
                    if (!activeTransLang.isOfflineBundled) {
                        val cached = OnlineTranslationService.getCachedTranslation(context, activeTransLang.code, surahNum)
                        if (cached != null && cached.size == loaded.size) {
                            extraTranslation = cached
                        } else if (onlineEnabled) {
                            isTranslatingOnline = true
                            val result = OnlineTranslationService.fetchAndCacheSurahTranslation(
                                context = context,
                                lang = activeTransLang,
                                surahNumber = surahNum,
                                englishFallbackVerses = loaded.map { it.textEnglish }
                            )
                            isTranslatingOnline = false
                            result.onSuccess { extraTranslation = it }
                                .onFailure { onlineError = "No internet — showing offline Amharic & English." }
                        } else {
                            onlineError = "Offline mode active — enable Online Auto-Translate in Settings for ${activeTransLang.nameEnglish}."
                        }
                    }
                }

                val loadedVerses = verses
                if (loadedVerses == null) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = SanctuaryPalette.GoldBright)
                    }
                } else {
                    val listState = rememberLazyListState()
                    val showBismillahBanner = surahNum != 1 && surahNum != 9
                    LaunchedEffect(surahNum, scrollTargetVerse, loadedVerses) {
                        val target = scrollTargetVerse ?: return@LaunchedEffect
                        val verseIdx = loadedVerses.indexOfFirst { it.verseNumber == target }
                        if (verseIdx >= 0) {
                            val headerOffset = (if (isTranslatingOnline || onlineError != null) 1 else 0) +
                                (if (showBismillahBanner) 1 else 0)
                            listState.scrollToItem(verseIdx + headerOffset)
                            scrollTargetVerse = null
                        }
                    }
                    LazyColumn(
                        state = listState,
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (isTranslatingOnline || onlineError != null) {
                            item {
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = SanctuaryPalette.SurfaceActive,
                                    border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        if (isTranslatingOnline) {
                                            CircularProgressIndicator(
                                                color = SanctuaryPalette.GoldBright,
                                                modifier = Modifier.size(18.dp),
                                                strokeWidth = 2.dp
                                            )
                                            Spacer(modifier = Modifier.width(10.dp))
                                            Text(
                                                text = "Translating to ${activeTransLang.nameNative} (saved for offline use)...",
                                                fontSize = 12.sp,
                                                color = SanctuaryPalette.GoldSoft
                                            )
                                        } else {
                                            Icon(
                                                imageVector = Icons.Default.WifiOff,
                                                contentDescription = null,
                                                tint = SanctuaryPalette.Warning,
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Spacer(modifier = Modifier.width(10.dp))
                                            Text(
                                                text = onlineError ?: "",
                                                fontSize = 12.sp,
                                                color = SanctuaryPalette.TextSecondary
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        if (showBismillahBanner) {
                            item {
                                Surface(
                                    shape = RoundedCornerShape(18.dp),
                                    color = SanctuaryPalette.SurfaceActive,
                                    border = BorderStroke(1.2.dp, SanctuaryPalette.GoldBorderStrong),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(
                                        modifier = Modifier.padding(16.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                            BasicText(
                                                text = formatColoredQuranText("بِسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ", isDarkBg = true),
                                                style = TextStyle(
                                                    fontFamily = QuranArabicFontFamily,
                                                    fontSize = 26.sp,
                                                    color = SanctuaryPalette.GoldSoft,
                                                    textAlign = TextAlign.Center
                                                )
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        items(loadedVerses.indices.toList()) { idx ->
                            val verse = loadedVerses[idx]
                            val isBookmarked = allBookmarks.any {
                                it.surahNumber == verse.surahNumber && it.verseNumber == verse.verseNumber
                            }
                            Surface(
                                shape = RoundedCornerShape(18.dp),
                                color = SanctuaryPalette.Surface,
                                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        OrnamentalNumberBadge(
                                            number = verse.verseNumber,
                                            ringColor = SanctuaryPalette.GoldBright,
                                            textColor = SanctuaryPalette.GoldSoft
                                        )
                                        IconButton(
                                            onClick = {
                                                viewModel.toggleBookmark(verse.surahNumber, verse.verseNumber, isBookmarked)
                                            }
                                        ) {
                                            Icon(
                                                imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Outlined.BookmarkBorder,
                                                contentDescription = "Bookmark",
                                                tint = if (isBookmarked) SanctuaryPalette.GoldBright else SanctuaryPalette.TextSecondary
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                        BasicText(
                                            text = formatColoredQuranText(verse.cleanTextArabic, isDarkBg = true),
                                            style = TextStyle(
                                                fontFamily = QuranMushafFontFamily,
                                                fontSize = 28.sp,
                                                lineHeight = 52.sp,
                                                letterSpacing = 0.sp,
                                                fontWeight = FontWeight.Normal,
                                                color = SanctuaryPalette.GoldSoft,
                                                textAlign = TextAlign.Right
                                            ),
                                            modifier = Modifier.fillMaxWidth()
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(12.dp))
                                    HorizontalDivider(color = SanctuaryPalette.Hairline)
                                    Spacer(modifier = Modifier.height(10.dp))

                                    // Show selected world language translation first if loaded
                                    val customLine = extraTranslation?.getOrNull(idx)
                                    if (!customLine.isNullOrBlank()) {
                                        Text(
                                            text = "${activeTransLang.nameNative} (${activeTransLang.nameEnglish})",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = SanctuaryPalette.GoldBright
                                        )
                                        Spacer(modifier = Modifier.height(3.dp))
                                        Text(
                                            text = customLine,
                                            fontSize = 15.sp,
                                            lineHeight = 23.sp,
                                            color = SanctuaryPalette.TextPrimary
                                        )
                                        Spacer(modifier = Modifier.height(10.dp))
                                    }

                                    // Always show bundled offline Amharic & English
                                    Text(
                                        text = "አማርኛ (Offline)",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SanctuaryPalette.GoldBright
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = verse.textAmharic,
                                        fontSize = 14.5.sp,
                                        lineHeight = 22.sp,
                                        color = SanctuaryPalette.TextPrimary
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "English (Offline)",
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = SanctuaryPalette.TextSecondary
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = verse.textEnglish,
                                        fontSize = 14.sp,
                                        lineHeight = 21.sp,
                                        color = SanctuaryPalette.TextSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showLanguagePicker) {
        WorldLanguagePickerDialog(
            selectedCode = transLangCode,
            onlineEnabled = onlineEnabled,
            onToggleOnline = { viewModel.setOnlineAutoTranslateEnabled(it) },
            onSelect = { lang ->
                viewModel.setQuranTranslationLang(lang.code)
                showLanguagePicker = false
            },
            onDismiss = { showLanguagePicker = false }
        )
    }
}

@Composable
fun WorldLanguagePickerDialog(
    selectedCode: String,
    onlineEnabled: Boolean,
    onToggleOnline: (Boolean) -> Unit,
    onSelect: (WorldLanguage) -> Unit,
    onDismiss: () -> Unit
) {
    var query by remember { mutableStateOf("") }
    val filtered = remember(query) {
        if (query.isBlank()) WorldLanguages.all
        else {
            val q = query.trim()
            WorldLanguages.all.filter {
                it.nameEnglish.contains(q, ignoreCase = true) ||
                    it.nameNative.contains(q, ignoreCase = true) ||
                    it.code.contains(q, ignoreCase = true)
            }
        }
    }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 560.dp),
            shape = RoundedCornerShape(20.dp),
            color = SanctuaryPalette.Surface,
            border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "World Languages (65+)",
                    fontFamily = AppSansFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = SanctuaryPalette.GoldBright
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Online Auto-Translate & Cache",
                        fontSize = 12.sp,
                        color = SanctuaryPalette.TextSecondary
                    )
                    Switch(
                        checked = onlineEnabled,
                        onCheckedChange = onToggleOnline,
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = SanctuaryPalette.TextOnGold,
                            checkedTrackColor = SanctuaryPalette.Gold
                        )
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("Search language (Oromo, French, Urdu...)", fontSize = 13.sp, color = SanctuaryPalette.TextSecondary) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = SanctuaryPalette.GoldBright) },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = SanctuaryPalette.TextPrimary,
                        unfocusedTextColor = SanctuaryPalette.TextPrimary,
                        focusedBorderColor = SanctuaryPalette.Gold,
                        unfocusedBorderColor = SanctuaryPalette.GoldBorder
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(10.dp))
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    items(filtered, key = { it.code }) { lang ->
                        val isSelected = lang.code.equals(selectedCode, ignoreCase = true)
                        Surface(
                            onClick = { onSelect(lang) },
                            shape = RoundedCornerShape(12.dp),
                            color = if (isSelected) SanctuaryPalette.SurfaceActive else SanctuaryPalette.DeepNight.copy(alpha = 0.45f),
                            border = BorderStroke(1.dp, if (isSelected) SanctuaryPalette.GoldBright else SanctuaryPalette.GoldBorder),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = lang.nameNative,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 14.sp,
                                        color = SanctuaryPalette.TextPrimary
                                    )
                                    Text(
                                        text = "${lang.nameEnglish} (${lang.code})",
                                        fontSize = 11.sp,
                                        color = SanctuaryPalette.TextSecondary
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (lang.isOfflineBundled) SanctuaryPalette.SuccessBg else SanctuaryPalette.GoldSubtleBg
                                ) {
                                    Text(
                                        text = if (lang.isOfflineBundled) "OFFLINE" else "ONLINE",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (lang.isOfflineBundled) SanctuaryPalette.Success else SanctuaryPalette.GoldBright,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Close", color = SanctuaryPalette.GoldBright, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

// =====================================================================
// ORNAMENTAL MUSHAF COMPONENTS & RED DIVINE-WORD HIGHLIGHTING
// =====================================================================

@Composable
private fun OrnamentalNumberBadge(
    number: Int,
    modifier: Modifier = Modifier,
    ringColor: Color = MushafColors.AmberPrimary,
    textColor: Color = MushafColors.HeaderInk
) {
    Box(
        modifier = modifier.size(44.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = size.width / 2f
            val cy = size.height / 2f
            val outer = size.minDimension * 0.48f
            val inner = size.minDimension * 0.36f
            val points = 16
            val path = Path().apply {
                for (i in 0 until points) {
                    val r = if (i % 2 == 0) outer else inner
                    val a = (i * (360.0 / points) - 90.0) * PI / 180.0
                    val x = cx + (r * cos(a)).toFloat()
                    val y = cy + (r * sin(a)).toFloat()
                    if (i == 0) moveTo(x, y) else lineTo(x, y)
                }
                close()
            }
            drawPath(path, color = ringColor, style = Stroke(width = 1.6.dp.toPx()))
            drawCircle(color = ringColor.copy(alpha = 0.6f), radius = inner * 0.85f, style = Stroke(width = 1.dp.toPx()))
        }
        Text(
            text = number.toString(),
            fontFamily = AppSansFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 13.sp,
            color = textColor
        )
    }
}

private data class MushafFitResult(
    val fontSp: Float,
    val spannable: SpannableStringBuilder
)

/**
 * Strips the opening Bismillah prefix from Ayah 1 on all non-Fatihah, non-Tawbah surahs,
 * including the shadda-on-Ba variant (بِّسْمِ) found in Surahs 95 and 97.
 */
private fun stripOpeningBismillah(surahNumber: Int, ayahNumber: Int, rawText: String): String {
    var body = rawText.trimStart('\uFEFF').trim()
    if (surahNumber != 1 && surahNumber != 9 && ayahNumber == 1) {
        val prefixes = listOf(
            "بِسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ",
            "بِّسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ"
        )
        for (p in prefixes) {
            if (body.startsWith(p)) {
                body = body.removePrefix(p).trim()
                break
            }
        }
    }
    return body
}

/**
 * Picks the ideal font size around baseFontSp so the Surah block fits inside maxHeightPx
 * AND its very last line fills nearly the entire width (no half-empty orphan line),
 * gently justifying the final visible line edge-to-edge when fill >= 72%.
 */
private fun optimizeMushafBlockFit(
    surahNumber: Int,
    ayahs: List<MushafAyah>,
    widthPx: Int,
    maxHeightPx: Float,
    baseFontSp: Float,
    targetLines: Int?,
    lineSpacingMult: Float,
    density: Float,
    scaledDensity: Float,
    mushafTypeface: Typeface,
    numeralTypeface: Typeface
): MushafFitResult {
    val paint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = mushafTypeface
    }
    val minSp = (baseFontSp - 3.6f).coerceAtLeast(14.5f)
    val maxSp = (baseFontSp + 3.6f).coerceAtMost(27.0f)

    var bestSp = baseFontSp
    var bestFill = 0f
    var bestLines = 0
    var bestScore = Float.NEGATIVE_INFINITY

    var candidateSp = maxSp
    while (candidateSp >= minSp - 0.01f) {
        val fontPx = candidateSp * scaledDensity
        paint.textSize = fontPx
        val testSsb = buildMushafSpannable(
            surahNumber = surahNumber,
            ayahs = ayahs,
            bodyFontPx = fontPx,
            density = density,
            numeralTypeface = numeralTypeface,
            forceJustifyLastLine = false
        )
        val layout = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            StaticLayout.Builder.obtain(testSsb, 0, testSsb.length, paint, widthPx)
                .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                .setTextDirection(TextDirectionHeuristics.RTL)
                .setLineSpacing(0f, lineSpacingMult)
                .setIncludePad(true)
                .setHyphenationFrequency(Layout.HYPHENATION_FREQUENCY_NONE)
                .setBreakStrategy(
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) LineBreaker.BREAK_STRATEGY_HIGH_QUALITY
                    else Layout.BREAK_STRATEGY_HIGH_QUALITY
                )
                .build()
        } else {
            @Suppress("DEPRECATION")
            StaticLayout(testSsb, paint, widthPx, Layout.Alignment.ALIGN_NORMAL, lineSpacingMult, 0f, true)
        }

        val lines = layout.lineCount
        val fitsHeight = layout.height <= maxHeightPx * 1.04f
        val lastLineFill = if (lines > 0) (layout.getLineWidth(lines - 1) / widthPx.toFloat()).coerceIn(0f, 1.05f) else 0f

        if (fitsHeight || candidateSp <= minSp + 0.05f) {
            var score = 0f
            // Strongly reward full last lines and heavily penalize short 1-3 word orphan lines
            score += when {
                lines <= 1 -> 0f
                lastLineFill >= 0.82f -> 180f - kotlin.math.abs(0.95f - lastLineFill) * 50f
                lastLineFill >= 0.62f -> 110f + (lastLineFill - 0.62f) * 280f
                lastLineFill < 0.45f -> -120f + lastLineFill * 100f
                else -> lastLineFill * 50f
            }
            // Prefer exact printed Mushaf line count (15 full lines or 13 + banner + Bismillah)
            if (targetLines != null && lines == targetLines) {
                score += 24f
            }
            // Gentle preference for fuller page height usage and natural baseFontSp
            score += (layout.height / maxHeightPx.coerceAtLeast(1f)).coerceAtMost(1.0f) * 18f
            score -= kotlin.math.abs(candidateSp - baseFontSp) * 4.5f

            if (score > bestScore) {
                bestScore = score
                bestSp = candidateSp
                bestFill = lastLineFill
                bestLines = lines
            }
        }
        candidateSp -= 0.2f
    }

    val forceJustifyLast = bestLines > 1 && bestFill >= 0.62f
    val finalSsb = buildMushafSpannable(
        surahNumber = surahNumber,
        ayahs = ayahs,
        bodyFontPx = bestSp * scaledDensity,
        density = density,
        numeralTypeface = numeralTypeface,
        forceJustifyLastLine = forceJustifyLast
    )
    return MushafFitResult(fontSp = bestSp, spannable = finalSsb)
}

private fun isDivineRedWord(rawWord: String): Boolean {
    val clean = stripDiacritics(rawWord)
    return clean.isNotEmpty() && clean in divineRedExactWords
}

private fun buildMushafSpannable(
    surahNumber: Int,
    ayahs: List<MushafAyah>,
    bodyFontPx: Float,
    density: Float,
    numeralTypeface: Typeface,
    forceJustifyLastLine: Boolean = false
): SpannableStringBuilder {
    val redColorInt = android.graphics.Color.parseColor("#D32F2F")
    val inkColorInt = android.graphics.Color.parseColor("#111111")
    val ssb = SpannableStringBuilder()

    ayahs.forEachIndexed { idx, a ->
        val body = stripOpeningBismillah(surahNumber, a.ayahNumber, a.textArabic)
        val words = body.split(" ")
        words.forEachIndexed { wIdx, word ->
            val start = ssb.length
            ssb.append(word)
            val end = ssb.length
            if (end > start) {
                val color = if (isDivineRedWord(word)) redColorInt else inkColorInt
                ssb.setSpan(ForegroundColorSpan(color), start, end, Spannable.SPAN_INCLUSIVE_EXCLUSIVE)
            }
            if (wIdx < words.lastIndex) {
                ssb.append(" ")
            }
        }

        // Rigid non-overlapping non-breaking rosette placeholder inside StaticLayout
        ssb.append("\u00A0")
        val markerStart = ssb.length
        ssb.append("\uFFFC")
        ssb.setSpan(
            AyahRosetteSpan(
                number = a.ayahNumber,
                bodyFontPx = bodyFontPx,
                density = density,
                numeralTypeface = numeralTypeface
            ),
            markerStart,
            markerStart + 1,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        if (idx < ayahs.lastIndex) {
            ssb.append(" ")
        }
    }

    // Invisible 1dp trailing line lets Android's INTER_WORD justification flush the final
    // visible Quran line completely edge-to-edge once it already fills >= 62% of width.
    if (forceJustifyLastLine) {
        val tailStart = ssb.length
        ssb.append("\n\u200B")
        ssb.setSpan(AbsoluteSizeSpan(1, true), tailStart, ssb.length, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE)
    }
    return ssb
}

/**
 * Draws a crisp dark-espresso 8-point scalloped Ayah rosette with antique-bronze fill,
 * bright white inner medallion, and centered bold Arabic numeral directly inside
 * Android StaticLayout so inter-word edge-to-edge RTL justification never overlaps glyphs.
 */
private class AyahRosetteSpan(
    private val number: Int,
    private val bodyFontPx: Float,
    private val density: Float,
    private val numeralTypeface: Typeface
) : ReplacementSpan() {
    private val sidePadPx = (3.0f * density)
    private val diameterPx = (bodyFontPx * if (number >= 100) 1.26f else 1.14f)
    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.parseColor("#8C714E")
        style = Paint.Style.FILL
    }
    private val strokePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.parseColor("#2D2217")
        style = Paint.Style.STROKE
        strokeWidth = 1.3f * density
    }
    private val whitePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.WHITE
        style = Paint.Style.FILL
    }
    private val innerRingPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.parseColor("#2D2217")
        style = Paint.Style.STROKE
        strokeWidth = 0.8f * density
    }
    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = android.graphics.Color.BLACK
        textAlign = Paint.Align.CENTER
        typeface = numeralTypeface
        isFakeBoldText = true
        textSize = bodyFontPx * if (number >= 100) 0.45f else 0.56f
    }

    override fun getSize(
        paint: Paint,
        text: CharSequence,
        start: Int,
        end: Int,
        fm: Paint.FontMetricsInt?
    ): Int {
        return (diameterPx + sidePadPx * 2f).toInt()
    }

    override fun draw(
        canvas: AndroidCanvas,
        text: CharSequence,
        start: Int,
        end: Int,
        x: Float,
        top: Int,
        y: Int,
        bottom: Int,
        paint: Paint
    ) {
        val totalW = diameterPx + sidePadPx * 2f
        val outerR = diameterPx * 0.48f
        val innerR = diameterPx * 0.37f
        val cx = (x + totalW / 2f).coerceIn(outerR + 2f, (canvas.width - outerR - 2f).coerceAtLeast(outerR + 2f))
        val fm = paint.fontMetrics
        // Center badge cleanly against the Arabic letter body midline
        val cy = y + (fm.ascent + fm.descent) * 0.42f

        val path = AndroidPath()
        val points = 8
        for (i in 0 until points * 2) {
            val angle = (i * PI / points) - PI / 2.0
            val r = if (i % 2 == 0) outerR else innerR
            val px = cx + (r * cos(angle)).toFloat()
            val py = cy + (r * sin(angle)).toFloat()
            if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
        }
        path.close()

        canvas.drawCircle(cx, cy, outerR * 1.03f, whitePaint)
        canvas.drawPath(path, fillPaint)
        canvas.drawPath(path, strokePaint)
        canvas.drawCircle(cx, cy, innerR * 0.82f, whitePaint)
        canvas.drawCircle(cx, cy, innerR * 0.82f, innerRingPaint)

        val numStr = toArabicDigits(number)
        val nfm = textPaint.fontMetrics
        val baseline = cy - (nfm.ascent + nfm.descent) / 2f
        canvas.drawText(numStr, cx, baseline, textPaint)
    }
}

@Composable
private fun ClassicalSurahBanner(surah: SurahMetadata) {
    // Ultra-slim ornate arabesque Surah header (1324x220 ≈ 6.02:1) matching Al-Quran 30 Juz:
    // left medallion "آياتها", wide scalloped center "سُورَةُ ...", right medallion "ترتيبها"
    val surahTitle = "سُورَةُ ${surah.nameArabic}"

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1324f / 220f)
        ) {
            val bannerW = maxWidth
            val titleSp = when {
                surah.nameArabic.length >= 13 -> (bannerW.value * 0.050f).coerceIn(16f, 22f)
                surah.nameArabic.length >= 10 -> (bannerW.value * 0.056f).coerceIn(18f, 25f)
                else -> (bannerW.value * 0.066f).coerceIn(20f, 29f)
            }
            val medLabelSp = (bannerW.value * 0.025f).coerceIn(8.0f, 11.0f)
            val medNumSp = (bannerW.value * 0.032f).coerceIn(10.5f, 14.0f)

            AsyncImage(
                model = R.drawable.img_surah_banner_slim,
                contentDescription = "Surah ${surah.nameEnglish} banner",
                placeholder = if (LocalInspectionMode.current) painterResource(R.drawable.img_surah_banner_slim) else null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )

            // Left circular medallion: verse count (آياتها) — pixel-centered at x=0.165
            Box(
                modifier = Modifier
                    .offset(x = bannerW * 0.117f)
                    .width(bannerW * 0.096f)
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "آياتها",
                        fontFamily = QuranArabicFontFamily,
                        fontSize = medLabelSp.sp,
                        lineHeight = (medLabelSp + 1f).sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1F160E),
                        maxLines = 1,
                        style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
                    )
                    Text(
                        text = toArabicDigits(surah.verseCount),
                        fontFamily = QuranArabicFontFamily,
                        fontSize = medNumSp.sp,
                        lineHeight = (medNumSp + 1f).sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF0E0E0E),
                        maxLines = 1,
                        style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
                    )
                }
            }

            // Center wide scalloped cartouche: Surah calligraphy — pixel-centered at x=0.500
            Box(
                modifier = Modifier
                    .width(bannerW * 0.43f)
                    .fillMaxHeight()
                    .align(Alignment.Center),
                contentAlignment = Alignment.Center
            ) {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Text(
                        text = surahTitle,
                        fontFamily = QuranArabicFontFamily,
                        fontSize = titleSp.sp,
                        lineHeight = (titleSp + 4f).sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF141414),
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis,
                        style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
                    )
                }
            }

            // Right circular medallion: Surah number / order (ترتيبها) — pixel-centered at x=0.835
            Box(
                modifier = Modifier
                    .offset(x = bannerW * 0.787f)
                    .width(bannerW * 0.096f)
                    .fillMaxHeight(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "ترتيبها",
                        fontFamily = QuranArabicFontFamily,
                        fontSize = medLabelSp.sp,
                        lineHeight = (medLabelSp + 1f).sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1F160E),
                        maxLines = 1,
                        style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
                    )
                    Text(
                        text = toArabicDigits(surah.number),
                        fontFamily = QuranArabicFontFamily,
                        fontSize = medNumSp.sp,
                        lineHeight = (medNumSp + 1f).sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFF0E0E0E),
                        maxLines = 1,
                        style = TextStyle(platformStyle = PlatformTextStyle(includeFontPadding = false))
                    )
                }
            }
        }
    }
}

private val divineRedExactWords = setOf(
    // Allah forms (including normalized bare-alif & hamza-on-line Uthmani variants)
    "الله", "اللهم", "لله", "ولله", "فلله", "بالله", "وبالله", "فبالله", "ابالله", "أبالله", "تالله", "وتالله", "والله", "فالله", "آلله", "أالله", "ءالله",
    // Rabb (Lord) forms
    "رب", "ربك", "ربكم", "ربكما", "ربكن", "ربي", "ربه", "ربها", "ربهم", "ربهما", "ربهن", "ربنا", "ربنآ",
    "برب", "بربك", "بربكم", "بربي", "بربه", "بربهم", "بربنا", "بربها",
    "لرب", "لربك", "لربكم", "لربي", "لربه", "لربهم", "لربنا", "لربها",
    "ورب", "وربك", "وربكم", "وربي", "وربه", "وربهم", "وربنا", "فربك", "فرب", "ارب", "أرب",
    "الرب", "للرب", "وبرب", "ولرب",
    // Divine pronoun Huwa forms
    "هو", "وهو", "فهو", "اهو", "أهو"
)

/**
 * Highlights Allah, Rabb/Rabbika/Rabbukum/Rabbina, and Huwa/Wahuwa in crimson red,
 * faithfully matching the user's colored Mushaf reference screenshots.
 */
fun formatColoredQuranText(text: String, isDarkBg: Boolean = false): AnnotatedString {
    val redColor = if (isDarkBg) Color(0xFFFF6B6B) else MushafColors.DivineRed
    val baseColor = if (isDarkBg) SanctuaryPalette.GoldSoft else MushafColors.ArabicInk
    return buildAnnotatedString {
        val words = text.split(" ")
        words.forEachIndexed { index, word ->
            val stripped = stripDiacritics(word.trim())
            val wordColor = if (stripped in divineRedExactWords) redColor else baseColor
            withStyle(SpanStyle(color = wordColor)) {
                append(word)
            }
            if (index < words.lastIndex) {
                withStyle(SpanStyle(color = baseColor)) {
                    append(" ")
                }
            }
        }
    }
}

private fun toArabicDigits(num: Int): String {
    val digits = arrayOf('٠', '١', '٢', '٣', '٤', '٥', '٦', '٧', '٨', '٩')
    return num.toString().map { if (it in '0'..'9') digits[it - '0'] else it }.joinToString("")
}

fun stripDiacritics(text: String): String {
    val diacritics = listOf(
        "\u064B", "\u064C", "\u064D", "\u064E", "\u064F", "\u0650", "\u0651", "\u0652",
        "\u0653", "\u0654", "\u0655", "\u0656", "\u0657", "\u0658", "\u0670", "\u0640",
        "\u06D6", "\u06D7", "\u06D8", "\u06D9", "\u06DA", "\u06DB", "\u06DC",
        "\u06DF", "\u06E0", "\u06E1", "\u06E2", "\u06E3", "\u06E4", "\u06E5", "\u06E6",
        "\u06E7", "\u06E8", "\u06EA", "\u06EB", "\u06EC", "\u06ED", "\uFEFF"
    )
    var r = text
        .replace("\u0671", "\u0627") // alef wasla -> alef
        .replace("\u0622", "\u0627") // alef madda -> alef
        .replace("\u0623", "\u0627") // alef hamza above -> alef
        .replace("\u0625", "\u0627") // alef hamza below -> alef
        .replace("\u0649", "\u064A") // dotless ya (alef maksura) -> ya
    for (d in diacritics) {
        r = r.replace(d, "")
    }
    return r.trim()
}
