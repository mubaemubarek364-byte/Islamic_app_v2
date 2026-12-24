package com.example.ui.screens

import androidx.activity.compose.BackHandler

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.gestures.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.data.MushafAyah
import com.example.data.OfflineQuranStore
import com.example.data.QuranBookmark
import com.example.data.QuranVerse
import com.example.data.SurahMetadata
import com.example.data.SurahMetadataList
import com.example.ui.IslamicViewModel
import com.example.ui.theme.QuranArabicFontFamily
import com.example.ui.theme.SanctuaryBackdrop
import com.example.ui.theme.SanctuaryPalette
import com.example.ui.translation.IslamicTranslations
import androidx.compose.ui.text.withStyle

// 15-line Medina Mushaf Surah starting pages mapping
private val surahStartPages = listOf(
    1 to 1, 2 to 2, 3 to 50, 4 to 77, 5 to 106, 6 to 128, 7 to 151, 8 to 177, 9 to 187, 10 to 208,
    11 to 221, 12 to 235, 13 to 249, 14 to 255, 15 to 262, 16 to 267, 17 to 282, 18 to 293, 19 to 305, 20 to 312,
    21 to 322, 22 to 332, 23 to 342, 24 to 350, 25 to 359, 26 to 367, 27 to 377, 28 to 385, 29 to 396, 30 to 404,
    31 to 411, 32 to 415, 33 to 418, 34 to 428, 35 to 434, 36 to 440, 37 to 446, 38 to 453, 39 to 458, 40 to 467,
    41 to 477, 42 to 483, 43 to 489, 44 to 496, 45 to 499, 46 to 502, 47 to 507, 48 to 511, 49 to 515, 50 to 518,
    51 to 520, 52 to 523, 53 to 526, 54 to 528, 55 to 531, 56 to 534, 57 to 537, 58 to 542, 59 to 545, 60 to 549,
    61 to 551, 62 to 553, 63 to 554, 64 to 556, 65 to 558, 66 to 560, 67 to 562, 68 to 564, 69 to 566, 70 to 568,
    71 to 570, 72 to 572, 73 to 574, 74 to 575, 75 to 577, 76 to 578, 77 to 580, 78 to 582, 79 to 585, 80 to 587,
    81 to 589, 82 to 590, 83 to 591, 84 to 593, 85 to 594, 86 to 595, 87 to 596, 88 to 597, 89 to 598, 90 to 599,
    91 to 601, 92 to 601, 93 to 602, 94 to 603, 95 to 603, 96 to 603, 97 to 604, 98 to 604, 99 to 604, 100 to 604,
    101 to 604, 102 to 604, 103 to 604, 104 to 604, 105 to 604, 106 to 604, 107 to 604, 108 to 604, 109 to 604, 110 to 604,
    111 to 604, 112 to 604, 113 to 604, 114 to 604
)

// 15-line Medina Mushaf Juz starting pages mapping
private val juzStartPages = listOf(
    1 to 1, 2 to 22, 3 to 42, 4 to 62, 5 to 82, 6 to 102, 7 to 121, 8 to 142, 9 to 162, 10 to 182,
    11 to 201, 12 to 221, 13 to 242, 14 to 262, 15 to 282, 16 to 302, 17 to 322, 18 to 342, 19 to 362, 20 to 382,
    21 to 402, 22 to 422, 23 to 442, 24 to 462, 25 to 482, 26 to 502, 27 to 522, 28 to 542, 29 to 562, 30 to 582
)

private fun getSurahForPage(page: Int): SurahMetadata {
    val surahNum = surahStartPages.lastOrNull { it.second <= page }?.first ?: 1
    return SurahMetadataList.surahs.find { it.number == surahNum } ?: SurahMetadataList.surahs.first()
}

private fun getJuzForPage(page: Int): Int {
    return juzStartPages.lastOrNull { it.second <= page }?.first ?: 1
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuranScreen(
    viewModel: IslamicViewModel,
    onBack: () -> Unit,
    isTranslationMode: Boolean = false,
    modifier: Modifier = Modifier
) {
    val appLang by viewModel.appLanguage.collectAsState()
    val allBookmarks by viewModel.allBookmarks.collectAsState(emptyList())
    val mushafPage by viewModel.mushafPage.collectAsState()
    val pageBookmarks by viewModel.bookmarkedPages.collectAsState()

    val activeTab = if (isTranslationMode) 1 else 0
    var showCoverPage by remember { mutableStateOf(mushafPage == 1) }

    // Dialog trigger states
    var showSurahJumpDialog by remember { mutableStateOf(false) }
    var showJuzJumpDialog by remember { mutableStateOf(false) }
    var showPageJumpDialog by remember { mutableStateOf(false) }
    var showBookmarksDialog by remember { mutableStateOf(false) }

    // Text List Reader States
    var searchQuery by remember { mutableStateOf("") }
    var selectedSurahNumber by remember { mutableStateOf<Int?>(null) }
    val surahsList = remember { SurahMetadataList.surahs }
    val filteredSurahs = remember(searchQuery) {
        if (searchQuery.trim().isEmpty()) {
            surahsList
        } else {
            val q = searchQuery.trim()
            surahsList.filter {
                it.nameEnglish.contains(q, ignoreCase = true) ||
                it.nameAmharic.contains(q, ignoreCase = true) ||
                it.nameArabic.contains(q, ignoreCase = true) ||
                it.number.toString() == q
            }
        }
    }

    BackHandler(enabled = (activeTab == 0 && !showCoverPage) || (activeTab == 1 && selectedSurahNumber != null)) {
        if (activeTab == 0 && !showCoverPage) {
            showCoverPage = true
        } else if (activeTab == 1 && selectedSurahNumber != null) {
            selectedSurahNumber = null
        }
    }

    Scaffold(
        containerColor = SanctuaryPalette.DeepNight,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (activeTab == 0) {
                            if (showCoverPage) {
                                IslamicTranslations.get("mushaf_cover", appLang)
                            } else {
                                val currentSurah = getSurahForPage(mushafPage)
                                "${IslamicTranslations.get("page", appLang)} $mushafPage • ${currentSurah.nameArabic}"
                            }
                        } else {
                            if (selectedSurahNumber == null) {
                                IslamicTranslations.get("quran_read", appLang)
                            } else {
                                val surah = surahsList.find { it.number == selectedSurahNumber }
                                surah?.let {
                                    when (appLang) {
                                        "am" -> "${it.number}. ${it.nameAmharic}"
                                        "ar" -> "${it.number}. ${it.nameArabic}"
                                        else -> "${it.number}. ${it.nameEnglish}"
                                    }
                                } ?: ""
                            }
                        },
                        color = SanctuaryPalette.GoldBright,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp,
                        maxLines = 1
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            if (activeTab == 0 && !showCoverPage) {
                                showCoverPage = true
                            } else if (activeTab == 1 && selectedSurahNumber != null) {
                                selectedSurahNumber = null
                            } else {
                                onBack()
                            }
                        },
                        modifier = Modifier.testTag("quran_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = SanctuaryPalette.GoldBright
                        )
                    }
                },
                actions = {
                    if (activeTab == 0 && !showCoverPage) {
                        IconButton(onClick = { showBookmarksDialog = true }) {
                            Icon(
                                imageVector = Icons.Default.Bookmarks,
                                contentDescription = "Page Bookmarks",
                                tint = SanctuaryPalette.GoldBright
                            )
                        }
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
            modifier = Modifier.fillMaxSize()
        ) {
            // Screen Content based on selected mode
            if (activeTab == 0) {
                // MUSHAF PAGE READER TAB
                if (showCoverPage) {
                    // Beautiful Golden/Green Embossed Front Cover ("Shifanu")
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color(0xFF0C4634), Color(0xFF042118))
                                )
                            )
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .border(3.dp, Color(0xFFD4AF37), RoundedCornerShape(16.dp))
                                .padding(12.dp)
                                .border(1.dp, Color(0xFFD4AF37).copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(
                                    imageVector = Icons.Default.MenuBook,
                                    contentDescription = null,
                                    tint = Color(0xFFD4AF37),
                                    modifier = Modifier.size(64.dp)
                                )
                                Spacer(modifier = Modifier.height(20.dp))
                                Text(
                                    text = "القرآن الكريم",
                                    fontSize = 38.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFD4AF37),
                                    fontFamily = QuranArabicFontFamily,
                                    textAlign = TextAlign.Center
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "ቅዱስ ቁርኣን",
                                    fontSize = 26.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.White,
                                    textAlign = TextAlign.Center
                                )
                                Text(
                                    text = "Uthmanic Medina Mushaf • 30 Juz",
                                    fontSize = 14.sp,
                                    color = Color(0xFFD4AF37).copy(alpha = 0.8f),
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                                Spacer(modifier = Modifier.height(36.dp))
                                Box(
                                    modifier = Modifier
                                        .size(130.dp)
                                        .border(2.dp, Color(0xFFD4AF37), CircleShape)
                                        .padding(8.dp)
                                        .background(Color(0xFF0E5A44).copy(alpha = 0.4f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Text(
                                            text = "۳۰",
                                            fontSize = 30.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFFD4AF37)
                                        )
                                        Text(
                                            text = "ጁዝ / JUZ",
                                            fontSize = 11.sp,
                                            color = Color.White.copy(alpha = 0.9f),
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(48.dp))
                                Button(
                                    onClick = { showCoverPage = false },
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD4AF37)),
                                    shape = RoundedCornerShape(30.dp),
                                    contentPadding = PaddingValues(horizontal = 32.dp, vertical = 12.dp),
                                    modifier = Modifier
                                        .shadow(6.dp, RoundedCornerShape(30.dp))
                                        .testTag("open_mushaf_btn")
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.AutoStories,
                                            contentDescription = null,
                                            tint = Color(0xFF0C4634),
                                            modifier = Modifier.size(22.dp)
                                        )
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Text(
                                            text = if (appLang == "am") "ቁርኣን አንብብ (ክፈት)" else "Open Mushaf Reader",
                                            color = Color(0xFF0C4634),
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 15.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else {
                    // Active Medina Mushaf Page Viewer
                    val activeSurah = getSurahForPage(mushafPage)
                    val activeJuz = getJuzForPage(mushafPage)

                    // Quick Jump & Header Bar
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        shape = RoundedCornerShape(16.dp),
                        color = SanctuaryPalette.Surface,
                        border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Surah Button
                            Row(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(SanctuaryPalette.GoldSubtleBg)
                                    .border(1.dp, SanctuaryPalette.GoldBorderStrong, RoundedCornerShape(12.dp))
                                    .clickable { showSurahJumpDialog = true }
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                                    .testTag("surah_jump_btn"),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.Search, contentDescription = null, tint = SanctuaryPalette.GoldBright, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = when (appLang) {
                                        "am" -> activeSurah.nameAmharic
                                        "ar" -> activeSurah.nameArabic
                                        else -> activeSurah.nameEnglish
                                    },
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = SanctuaryPalette.GoldBright
                                )
                            }

                            // Juz Button
                            Row(
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(SanctuaryPalette.GoldSubtleBg)
                                    .border(1.dp, SanctuaryPalette.GoldBorderStrong, RoundedCornerShape(12.dp))
                                    .clickable { showJuzJumpDialog = true }
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                                    .testTag("juz_jump_btn"),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.GridOn, contentDescription = null, tint = SanctuaryPalette.GoldBright, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "${IslamicTranslations.get("juz", appLang)} $activeJuz",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = SanctuaryPalette.GoldBright
                                )
                            }
                        }
                    }

                    // ZOOMABLE & DRAGGABLE PAGE RENDERING BOX
                    var scale by remember(mushafPage) { mutableStateOf(1f) }
                    var offset by remember(mushafPage) { mutableStateOf(Offset.Zero) }
                    val transformState = rememberTransformableState { zoomChange, offsetChange, _ ->
                        scale = (scale * zoomChange).coerceIn(1f, 4f)
                        if (scale > 1f) {
                            offset += offsetChange
                        } else {
                            offset = Offset.Zero
                        }
                    }

                    // 100% OFFLINE ILLUMINATED MEDINA MUSHAF PAGE
                    val context = LocalContext.current
                    var pageAyahs by remember(mushafPage) { mutableStateOf<List<MushafAyah>?>(null) }
                    LaunchedEffect(mushafPage) {
                        pageAyahs = OfflineQuranStore.getPageAyahs(context, mushafPage)
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(horizontal = 12.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .border(2.dp, SanctuaryPalette.GoldBorderStrong, RoundedCornerShape(16.dp))
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color(0xFFFCF7EB),
                                        Color(0xFFF6EEDB),
                                        Color(0xFFFCF7EB)
                                    )
                                )
                            )
                            .transformable(state = transformState)
                            .pointerInput(mushafPage) {
                                detectTapGestures(
                                    onDoubleTap = {
                                        if (scale > 1f) {
                                            scale = 1f
                                            offset = Offset.Zero
                                        } else {
                                            scale = 1.6f
                                        }
                                    }
                                )
                            }
                    ) {
                        // Delicate inner gold manuscript frame
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(7.dp)
                                .border(1.dp, Color(0xFFC6A454).copy(alpha = 0.65f), RoundedCornerShape(12.dp))
                        )

                        val loadedAyahs = pageAyahs
                        if (loadedAyahs == null) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    CircularProgressIndicator(color = Color(0xFF0B4F3A))
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = if (appLang == "am") "ገጹ እየተዘጋጀ ነው..." else "Opening page...",
                                        fontSize = 12.sp,
                                        color = Color(0xFF5C5447)
                                    )
                                }
                            }
                        } else {
                            val pageScrollState = rememberScrollState(initial = 0)
                            LaunchedEffect(mushafPage) { pageScrollState.scrollTo(0) }
                            val firstAyah = loadedAyahs.firstOrNull()
                            val juzNum = firstAyah?.juz ?: activeJuz
                            val grouped = remember(loadedAyahs) {
                                // Preserve order of surah blocks appearing on this page
                                val blocks = mutableListOf<Pair<Int, MutableList<MushafAyah>>>()
                                for (a in loadedAyahs) {
                                    if (blocks.isEmpty() || blocks.last().first != a.surahNumber) {
                                        blocks.add(a.surahNumber to mutableListOf(a))
                                    } else {
                                        blocks.last().second.add(a)
                                    }
                                }
                                blocks
                            }

                            Column(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .graphicsLayer(
                                        scaleX = scale,
                                        scaleY = scale,
                                        translationX = offset.x,
                                        translationY = offset.y
                                    )
                                    .padding(horizontal = 18.dp, vertical = 14.dp)
                            ) {
                                // Manuscript running header (Juz | Surah Name)
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(bottom = 6.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "الجزء ${toArabicDigits(juzNum)}",
                                        fontFamily = QuranArabicFontFamily,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF0B4F3A)
                                    )
                                    Text(
                                        text = activeSurah.nameArabic,
                                        fontFamily = QuranArabicFontFamily,
                                        fontSize = 15.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF0B4F3A)
                                    )
                                }
                                HorizontalDivider(color = Color(0xFFC6A454).copy(alpha = 0.6f), thickness = 1.dp)

                                // Flowing RTL Arabic verses
                                Column(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxWidth()
                                        .verticalScroll(pageScrollState)
                                        .padding(vertical = 10.dp),
                                    verticalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    grouped.forEach { (sNum, ayahs) ->
                                        val sMeta = surahsList.find { it.number == sNum }
                                        val startsSurah = ayahs.firstOrNull()?.ayahNumber == 1

                                        if (startsSurah && sMeta != null) {
                                            // Ornate Surah Header Cartouche
                                            Box(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clip(RoundedCornerShape(10.dp))
                                                    .background(Color(0xFF0B4F3A))
                                                    .border(1.5.dp, Color(0xFFD9B454), RoundedCornerShape(10.dp))
                                                    .padding(vertical = 8.dp, horizontal = 12.dp),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(
                                                    text = "سُورَةُ ${sMeta.nameArabic}",
                                                    fontFamily = QuranArabicFontFamily,
                                                    fontSize = 20.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Color(0xFFF7E7B8),
                                                    textAlign = TextAlign.Center
                                                )
                                            }
                                            if (sNum != 1 && sNum != 9) {
                                                Text(
                                                    text = "بِسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ",
                                                    fontFamily = QuranArabicFontFamily,
                                                    fontSize = 21.sp,
                                                    color = Color(0xFF0B4F3A),
                                                    textAlign = TextAlign.Center,
                                                    modifier = Modifier
                                                        .fillMaxWidth()
                                                        .padding(top = 2.dp, bottom = 2.dp)
                                                )
                                            }
                                        }

                                        val pageBlockText = remember(sNum, ayahs) {
                                            buildAnnotatedString {
                                                ayahs.forEachIndexed { idx, a ->
                                                    var body = a.textArabic.trimStart('\uFEFF').trim()
                                                    if (sNum != 1 && sNum != 9 && a.ayahNumber == 1) {
                                                        val prefix = "بِسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ"
                                                        if (body.startsWith(prefix)) {
                                                            body = body.removePrefix(prefix).trim()
                                                        }
                                                    }
                                                    append(body)
                                                    append(" ")
                                                    withStyle(
                                                        SpanStyle(
                                                            color = Color(0xFF9E7722),
                                                            fontSize = 18.sp,
                                                            fontWeight = FontWeight.Bold
                                                        )
                                                    ) {
                                                        append("﴿${toArabicDigits(a.ayahNumber)}﴾")
                                                    }
                                                    if (idx < ayahs.lastIndex) append(" ")
                                                }
                                            }
                                        }

                                        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                            Text(
                                                text = pageBlockText,
                                                fontFamily = QuranArabicFontFamily,
                                                fontSize = 24.sp,
                                                lineHeight = 46.sp,
                                                color = Color(0xFF1A1610),
                                                textAlign = TextAlign.Justify,
                                                modifier = Modifier.fillMaxWidth()
                                            )
                                        }
                                    }
                                }

                                // Page number footer
                                HorizontalDivider(color = Color(0xFFC6A454).copy(alpha = 0.5f), thickness = 1.dp)
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 6.dp),
                                    horizontalArrangement = Arrangement.Center,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "— ${toArabicDigits(mushafPage)} —",
                                        fontFamily = QuranArabicFontFamily,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF0B4F3A)
                                    )
                                }
                            }
                        }
                    }

                    // BOTTOM NAVIGATION BAR
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp)
                            .navigationBarsPadding(),
                        shape = RoundedCornerShape(18.dp),
                        color = SanctuaryPalette.Surface,
                        border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = {
                                    if (mushafPage > 1) viewModel.setMushafPage(mushafPage - 1)
                                },
                                enabled = mushafPage > 1,
                                modifier = Modifier.testTag("prev_page_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ChevronLeft,
                                    contentDescription = "Previous Page",
                                    tint = if (mushafPage > 1) SanctuaryPalette.GoldBright else SanctuaryPalette.TextSecondary.copy(alpha = 0.35f),
                                    modifier = Modifier.size(32.dp)
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .background(SanctuaryPalette.Gold)
                                    .clickable { showPageJumpDialog = true }
                                    .testTag("page_circle_badge"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = mushafPage.toString(),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = SanctuaryPalette.TextOnGold
                                )
                            }

                            val isPageBookmarked = pageBookmarks.contains(mushafPage)
                            IconButton(
                                onClick = { viewModel.togglePageBookmark(mushafPage) },
                                modifier = Modifier.testTag("bookmark_page_btn")
                            ) {
                                Icon(
                                    imageVector = if (isPageBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                    contentDescription = "Bookmark Page",
                                    tint = if (isPageBookmarked) SanctuaryPalette.GoldBright else SanctuaryPalette.TextSecondary,
                                    modifier = Modifier.size(26.dp)
                                )
                            }

                            IconButton(
                                onClick = {
                                    if (mushafPage < 604) viewModel.setMushafPage(mushafPage + 1)
                                },
                                enabled = mushafPage < 604,
                                modifier = Modifier.testTag("next_page_btn")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ChevronRight,
                                    contentDescription = "Next Page",
                                    tint = if (mushafPage < 604) SanctuaryPalette.GoldBright else SanctuaryPalette.TextSecondary.copy(alpha = 0.35f),
                                    modifier = Modifier.size(32.dp)
                                )
                            }
                        }
                    }
                }
            } else {
                // TEXT-BASED SURAH LIST TAB
                if (selectedSurahNumber == null) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            placeholder = {
                                Text(
                                    text = IslamicTranslations.get("search_surah", appLang),
                                    color = SanctuaryPalette.TextSecondary
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    Icons.Default.Search,
                                    contentDescription = null,
                                    tint = SanctuaryPalette.Gold
                                )
                            },
                            trailingIcon = {
                                if (searchQuery.isNotEmpty()) {
                                    IconButton(onClick = { searchQuery = "" }) {
                                        Icon(
                                            Icons.Default.Clear,
                                            contentDescription = "Clear",
                                            tint = SanctuaryPalette.GoldBright
                                        )
                                    }
                                }
                            },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedTextColor = SanctuaryPalette.TextPrimary,
                                unfocusedTextColor = SanctuaryPalette.TextPrimary,
                                focusedBorderColor = SanctuaryPalette.Gold,
                                unfocusedBorderColor = SanctuaryPalette.GoldBorder,
                                focusedContainerColor = SanctuaryPalette.Surface,
                                unfocusedContainerColor = SanctuaryPalette.Surface
                            ),
                            singleLine = true,
                            shape = RoundedCornerShape(16.dp)
                        )

                        LazyColumn(
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(filteredSurahs) { surah ->
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { selectedSurahNumber = surah.number },
                                    shape = RoundedCornerShape(16.dp),
                                    color = SanctuaryPalette.Surface,
                                    border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 14.dp, vertical = 13.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(40.dp)
                                                    .clip(CircleShape)
                                                    .background(SanctuaryPalette.GoldSubtleBg)
                                                    .border(1.dp, SanctuaryPalette.Gold.copy(alpha = 0.45f), CircleShape),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(
                                                    text = surah.number.toString(),
                                                    color = SanctuaryPalette.GoldBright,
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 13.sp
                                                )
                                            }

                                            Spacer(modifier = Modifier.width(12.dp))

                                            Column {
                                                Text(
                                                    text = when (appLang) {
                                                        "am" -> surah.nameAmharic
                                                        else -> surah.nameEnglish
                                                    },
                                                    style = MaterialTheme.typography.titleSmall,
                                                    fontWeight = FontWeight.SemiBold,
                                                    color = SanctuaryPalette.TextPrimary
                                                )
                                                Spacer(modifier = Modifier.height(2.dp))
                                                val verseLabel = when (appLang) {
                                                    "am" -> "${surah.nameEnglish} • ${surah.verseCount} አያ"
                                                    "ar" -> "${surah.verseCount} آية"
                                                    else -> "${surah.nameAmharic} • ${surah.verseCount} verses"
                                                }
                                                Text(
                                                    text = verseLabel,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = SanctuaryPalette.TextSecondary
                                                )
                                            }
                                        }

                                        Text(
                                            text = surah.nameArabic,
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = SanctuaryPalette.GoldBright,
                                            fontFamily = QuranArabicFontFamily
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else {
                    // Surah Details View — ALL 114 Surahs 100% OFFLINE!
                    val surahNum = selectedSurahNumber!!
                    val context = LocalContext.current
                    var versesList by remember(surahNum) { mutableStateOf<List<QuranVerse>?>(null) }
                    LaunchedEffect(surahNum) {
                        versesList = OfflineQuranStore.getSurahVerses(context, surahNum)
                    }

                    val loadedVerses = versesList
                    if (loadedVerses == null) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                CircularProgressIndicator(color = SanctuaryPalette.GoldBright)
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = if (appLang == "am") "ሱራው እየተከፈተ ነው..." else "Opening Surah...",
                                    color = SanctuaryPalette.TextSecondary,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            if (surahNum != 9) {
                                item {
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(18.dp),
                                        color = SanctuaryPalette.SurfaceActive,
                                        border = BorderStroke(1.2.dp, SanctuaryPalette.GoldBorderStrong)
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(18.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(
                                                text = "بِسْمِ ٱللَّهِ ٱلرَّحْمَٰنِ ٱلرَّحِيمِ",
                                                fontSize = 26.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = SanctuaryPalette.GoldSoft,
                                                textAlign = TextAlign.Center,
                                                fontFamily = QuranArabicFontFamily
                                            )
                                            Spacer(modifier = Modifier.height(6.dp))
                                            Text(
                                                text = when (appLang) {
                                                    "am" -> "በአላህ ስም እጅግ በጣም ሩኅሩኅ በጣም አዛኝ በሆነው።"
                                                    "ar" -> "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ"
                                                    else -> "In the name of Allah, the Entirely Merciful, the Especially Merciful."
                                                },
                                                fontSize = 12.sp,
                                                color = SanctuaryPalette.TextSecondary,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    }
                                }
                            }

                            items(loadedVerses) { verse ->
                                val isBookmarked = allBookmarks.any {
                                    it.surahNumber == verse.surahNumber && it.verseNumber == verse.verseNumber
                                }

                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(18.dp),
                                    color = SanctuaryPalette.Surface,
                                    border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder)
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(18.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            GoldVerseMarker(number = verse.verseNumber)

                                            IconButton(
                                                onClick = {
                                                    viewModel.toggleBookmark(
                                                        verse.surahNumber,
                                                        verse.verseNumber,
                                                        isBookmarked
                                                    )
                                                }
                                            ) {
                                                Icon(
                                                    imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                                    contentDescription = "Bookmark",
                                                    tint = if (isBookmarked) SanctuaryPalette.GoldBright else SanctuaryPalette.TextSecondary
                                                )
                                            }
                                        }

                                        Spacer(modifier = Modifier.height(12.dp))

                                        Text(
                                            text = formatQuranText(verse.cleanTextArabic),
                                            fontSize = 28.sp,
                                            fontWeight = FontWeight.Normal,
                                            color = SanctuaryPalette.GoldSoft,
                                            fontFamily = QuranArabicFontFamily,
                                            textAlign = TextAlign.Center,
                                            lineHeight = 50.sp,
                                            modifier = Modifier.fillMaxWidth()
                                        )

                                        Spacer(modifier = Modifier.height(14.dp))

                                        HorizontalDivider(color = SanctuaryPalette.Hairline)
                                        Spacer(modifier = Modifier.height(12.dp))

                                        Text(
                                            text = "አማርኛ",
                                            fontSize = 11.sp,
                                            color = SanctuaryPalette.GoldBright,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(3.dp))
                                        Text(
                                            text = verse.textAmharic,
                                            fontSize = 15.sp,
                                            lineHeight = 23.sp,
                                            color = SanctuaryPalette.TextPrimary
                                        )

                                        Spacer(modifier = Modifier.height(10.dp))

                                        Text(
                                            text = "English",
                                            fontSize = 11.sp,
                                            color = SanctuaryPalette.TextSecondary,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(3.dp))
                                        Text(
                                            text = verse.textEnglish,
                                            fontSize = 14.5.sp,
                                            lineHeight = 22.sp,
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
        }
    }

    // ==========================================
    // DIALOGS & SHEET HELPERS
    // ==========================================

    // 1. SURAH JUMP DIALOG
    if (showSurahJumpDialog) {
        var dialogSearchQuery by remember { mutableStateOf("") }
        val dialogFilteredSurahs = remember(dialogSearchQuery) {
            if (dialogSearchQuery.trim().isEmpty()) {
                surahsList
            } else {
                val q = dialogSearchQuery.trim()
                surahsList.filter {
                    it.nameEnglish.contains(q, ignoreCase = true) ||
                    it.nameAmharic.contains(q, ignoreCase = true) ||
                    it.nameArabic.contains(q, ignoreCase = true) ||
                    it.number.toString() == q
                }
            }
        }

        Dialog(onDismissRequest = { showSurahJumpDialog = false }) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 520.dp),
                shape = RoundedCornerShape(20.dp),
                color = SanctuaryPalette.Surface,
                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = when (appLang) {
                            "am" -> "ወደ ሱራ ሂድ"
                            "ar" -> "الانتقال إلى سورة"
                            else -> "Jump to Surah"
                        },
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = SanctuaryPalette.GoldBright
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(
                        value = dialogSearchQuery,
                        onValueChange = { dialogSearchQuery = it },
                        placeholder = {
                            Text(
                                text = IslamicTranslations.get("search_surah", appLang),
                                color = SanctuaryPalette.TextSecondary
                            )
                        },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = SanctuaryPalette.GoldBright) },
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedTextColor = SanctuaryPalette.TextPrimary,
                            unfocusedTextColor = SanctuaryPalette.TextPrimary,
                            cursorColor = SanctuaryPalette.GoldBright,
                            focusedBorderColor = SanctuaryPalette.Gold,
                            unfocusedBorderColor = SanctuaryPalette.GoldBorder,
                            focusedContainerColor = SanctuaryPalette.DeepNight.copy(alpha = 0.55f),
                            unfocusedContainerColor = SanctuaryPalette.DeepNight.copy(alpha = 0.35f)
                        )
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(dialogFilteredSurahs) { surah ->
                            val startPage = surahStartPages.find { it.first == surah.number }?.second ?: 1
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(SanctuaryPalette.SurfaceElevated)
                                    .border(1.dp, SanctuaryPalette.GoldBorder, RoundedCornerShape(12.dp))
                                    .clickable {
                                        viewModel.setMushafPage(startPage)
                                        showSurahJumpDialog = false
                                    }
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${surah.number}.",
                                        fontWeight = FontWeight.Bold,
                                        color = SanctuaryPalette.GoldBright,
                                        modifier = Modifier.width(30.dp)
                                    )
                                    Column {
                                        Text(
                                            text = if (appLang == "am") surah.nameAmharic else surah.nameEnglish,
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 14.sp,
                                            color = SanctuaryPalette.TextPrimary
                                        )
                                        Text(
                                            text = "${surah.nameEnglish} • ${IslamicTranslations.get("page", appLang)} $startPage",
                                            fontSize = 11.sp,
                                            color = SanctuaryPalette.TextSecondary
                                        )
                                    }
                                }
                                Text(
                                    text = surah.nameArabic,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = SanctuaryPalette.GoldSoft
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    TextButton(
                        onClick = { showSurahJumpDialog = false },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text(
                            text = when (appLang) {
                                "am" -> "ዝጋ"
                                "ar" -> "إغلاق"
                                else -> "Close"
                            },
                            color = SanctuaryPalette.GoldBright
                        )
                    }
                }
            }
        }
    }

    // 2. JUZ JUMP DIALOG
    if (showJuzJumpDialog) {
        Dialog(onDismissRequest = { showJuzJumpDialog = false }) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                shape = RoundedCornerShape(20.dp),
                color = SanctuaryPalette.Surface,
                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = when (appLang) {
                            "am" -> "ወደ ጁዝ ሂድ"
                            "ar" -> "الانتقال إلى جزء"
                            else -> "Jump to Juz"
                        },
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = SanctuaryPalette.GoldBright
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(4),
                        modifier = Modifier.height(300.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items((1..30).toList()) { juzNum ->
                            val startPage = juzStartPages.find { it.first == juzNum }?.second ?: 1
                            val isCurrent = getJuzForPage(mushafPage) == juzNum
                            Box(
                                modifier = Modifier
                                    .aspectRatio(1f)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(
                                        if (isCurrent) SanctuaryPalette.Gold else SanctuaryPalette.SurfaceElevated
                                    )
                                    .border(
                                        width = 1.dp,
                                        color = if (isCurrent) SanctuaryPalette.GoldBright else SanctuaryPalette.GoldBorder,
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .clickable {
                                        viewModel.setMushafPage(startPage)
                                        showJuzJumpDialog = false
                                    },
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = juzNum.toString(),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp,
                                        color = if (isCurrent) SanctuaryPalette.TextOnGold else SanctuaryPalette.GoldBright
                                    )
                                    Text(
                                        text = "${IslamicTranslations.get("page", appLang)} $startPage",
                                        fontSize = 9.sp,
                                        color = if (isCurrent) SanctuaryPalette.TextOnGold.copy(alpha = 0.85f) else SanctuaryPalette.TextSecondary
                                    )
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    TextButton(
                        onClick = { showJuzJumpDialog = false },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text(
                            text = when (appLang) {
                                "am" -> "ዝጋ"
                                "ar" -> "إغلاق"
                                else -> "Close"
                            },
                            color = SanctuaryPalette.GoldBright
                        )
                    }
                }
            }
        }
    }

    // 3. PAGE JUMP DIALOG (SLIDER)
    if (showPageJumpDialog) {
        var sliderValue by remember { mutableStateOf(mushafPage.toFloat()) }
        Dialog(onDismissRequest = { showPageJumpDialog = false }) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                shape = RoundedCornerShape(20.dp),
                color = SanctuaryPalette.Surface,
                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong)
            ) {
                Column(modifier = Modifier.padding(18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = when (appLang) {
                            "am" -> "ወደ ገጽ ሂድ"
                            "ar" -> "الانتقال إلى صفحة"
                            else -> "Jump to Page"
                        },
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = SanctuaryPalette.GoldBright
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(SanctuaryPalette.GoldSubtleBg)
                            .border(1.dp, SanctuaryPalette.GoldBorderStrong, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = sliderValue.toInt().toString(),
                            fontWeight = FontWeight.Bold,
                            fontSize = 26.sp,
                            color = SanctuaryPalette.GoldBright
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Slider(
                        value = sliderValue,
                        onValueChange = { sliderValue = it },
                        valueRange = 1f..604f,
                        colors = SliderDefaults.colors(
                            thumbColor = SanctuaryPalette.GoldBright,
                            activeTrackColor = SanctuaryPalette.Gold,
                            inactiveTrackColor = SanctuaryPalette.DeepNight
                        ),
                        modifier = Modifier.padding(horizontal = 12.dp)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("${IslamicTranslations.get("page", appLang)} 1", fontSize = 11.sp, color = SanctuaryPalette.TextSecondary)
                        Text("${IslamicTranslations.get("page", appLang)} 604", fontSize = 11.sp, color = SanctuaryPalette.TextSecondary)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        TextButton(onClick = { showPageJumpDialog = false }) {
                            Text(
                                text = when (appLang) {
                                    "am" -> "ተው"
                                    "ar" -> "إلغاء"
                                    else -> "Cancel"
                                },
                                color = SanctuaryPalette.TextSecondary
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Button(
                            onClick = {
                                viewModel.setMushafPage(sliderValue.toInt())
                                showPageJumpDialog = false
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SanctuaryPalette.Gold,
                                contentColor = SanctuaryPalette.TextOnGold
                            ),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = when (appLang) {
                                    "am" -> "ሂድ"
                                    "ar" -> "انتقال"
                                    else -> "Jump"
                                },
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }

    // 4. MUSHAF BOOKMARKS DIALOG
    if (showBookmarksDialog) {
        Dialog(onDismissRequest = { showBookmarksDialog = false }) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 260.dp, max = 460.dp),
                shape = RoundedCornerShape(20.dp),
                color = SanctuaryPalette.Surface,
                border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = when (appLang) {
                                "am" -> "የተቀመጡ ገጾች"
                                "ar" -> "الصفحات المحفوظة"
                                else -> "Bookmarked Pages"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = SanctuaryPalette.GoldBright
                        )
                        IconButton(onClick = { showBookmarksDialog = false }) {
                            Icon(Icons.Default.Close, contentDescription = "Close", tint = SanctuaryPalette.TextSecondary)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))

                    if (pageBookmarks.isEmpty()) {
                        Box(
                            modifier = Modifier.weight(1f).fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    Icons.Default.BookmarkBorder,
                                    contentDescription = null,
                                    modifier = Modifier.size(44.dp),
                                    tint = SanctuaryPalette.GoldBorderStrong
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = when (appLang) {
                                        "am" -> "እስካሁን ምንም የተቀመጠ ገጽ የለም።"
                                        "ar" -> "لا توجد صفحات محفوظة بعد."
                                        else -> "No bookmarked pages yet."
                                    },
                                    color = SanctuaryPalette.TextSecondary,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(pageBookmarks.toList().sorted()) { page ->
                                val surah = getSurahForPage(page)
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(SanctuaryPalette.SubtleTint)
                                        .clickable {
                                            viewModel.setMushafPage(page)
                                            showBookmarksDialog = false
                                        }
                                        .padding(12.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.Bookmark,
                                            contentDescription = null,
                                            tint = SanctuaryPalette.GoldBright,
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column {
                                            Text(
                                                text = "${IslamicTranslations.get("page", appLang)} $page",
                                                fontWeight = FontWeight.SemiBold,
                                                fontSize = 14.sp,
                                                color = SanctuaryPalette.GoldBright
                                            )
                                            Text(
                                                text = "${if (appLang == "am") surah.nameAmharic else if (appLang == "ar") surah.nameArabic else surah.nameEnglish} • ${IslamicTranslations.get("juz", appLang)} ${getJuzForPage(page)}",
                                                fontSize = 11.sp,
                                                color = SanctuaryPalette.TextSecondary
                                            )
                                        }
                                    }
                                    Icon(
                                        imageVector = Icons.Default.ChevronRight,
                                        contentDescription = "Go",
                                        tint = SanctuaryPalette.GoldBright,
                                        modifier = Modifier.size(20.dp)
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
fun GoldVerseMarker(number: Int, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(40.dp)
            .padding(2.dp),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
            val radius = size.minDimension / 2f
            val center = Offset(size.width / 2, size.height / 2)

            drawCircle(
                color = Color(0xFFD9B454),
                radius = radius,
                style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1.5.dp.toPx())
            )

            drawCircle(
                color = Color(0xFFF0D483),
                radius = radius - 3.dp.toPx(),
                style = androidx.compose.ui.graphics.drawscope.Stroke(
                    width = 1.2.dp.toPx(),
                    pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(5f, 5f), 0f)
                )
            )

            val numSpokes = 8
            for (i in 0 until numSpokes) {
                val angle = (i * 360f / numSpokes) * (Math.PI / 180f)
                val spokeRadius = radius - 1.5.dp.toPx()
                val nodeX = center.x + Math.cos(angle).toFloat() * spokeRadius
                val nodeY = center.y + Math.sin(angle).toFloat() * spokeRadius
                drawCircle(
                    color = Color(0xFFF7E7B8),
                    radius = 1.5.dp.toPx(),
                    center = Offset(nodeX, nodeY)
                )
            }
        }
        val arabicDigits = toArabicDigits(number)
        Text(
            text = arabicDigits,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = SanctuaryPalette.GoldSoft,
            fontFamily = QuranArabicFontFamily
        )
    }
}

private fun toArabicDigits(num: Int): String {
    val arabicNumerals = arrayOf('٠', '١', '٢', '٣', '٤', '٥', '٦', '٧', '٨', '٩')
    return num.toString().map { char ->
        if (char in '0'..'9') arabicNumerals[char - '0'] else char
    }.joinToString("")
}

fun formatQuranText(text: String): androidx.compose.ui.text.AnnotatedString {
    return androidx.compose.ui.text.buildAnnotatedString {
        val words = text.split(" ")
        words.forEachIndexed { index, word ->
            val cleanWord = word.trim()
            val stripped = stripDiacritics(cleanWord)
            val isAllahWord = stripped == "الله" || stripped == "لله" || stripped == "بالله" || stripped == "فلله" || stripped == "تالله" || stripped == "والله" || stripped == "ولله"

            if (isAllahWord) {
                withStyle(style = androidx.compose.ui.text.SpanStyle(color = SanctuaryPalette.AllahHighlight, fontWeight = FontWeight.Bold)) {
                    append(word)
                }
            } else {
                append(word)
            }
            if (index < words.size - 1) {
                append(" ")
            }
        }
    }
}

fun stripDiacritics(text: String): String {
    val diacritics = listOf(
        "\u064B", // Fathatayn
        "\u064C", // Dammatayn
        "\u064D", // Kasratayn
        "\u064E", // Fatha
        "\u064F", // Damma
        "\u0650", // Kasra
        "\u0651", // Shaddah
        "\u0652", // Sukun
        "\u0670", // Alif Khanjariyah
        "\u06DF", // Small high rounded zero
        "\u06E0", // Small high upright rectangular zero
        "\u06E1", // Small high dotless head of khah
        "\u06E2", // Small high meem isolated
        "\u06E3", // Small low seen
        "\u06E4", // Small high madda
        "\u06E5", // Small waw
        "\u06E6", // Small yeh
        "\u06EA", // Empty centre low stop
        "\u06EB", // Empty centre high stop
        "\u06EC", // Rounded high stop
        "\u06ED"  // Small low meem
    )
    var result = text.replace("\u0671", "\u0627") // normalize alef wasla -> alef
    for (d in diacritics) {
        result = result.replace(d, "")
    }
    return result
}
