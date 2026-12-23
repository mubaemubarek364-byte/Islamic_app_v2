package com.example.ui.screens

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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.SubcomposeAsyncImage
import com.example.data.IslamicData
import com.example.data.QuranBookmark
import com.example.data.QuranVerse
import com.example.data.SurahMetadata
import com.example.data.SurahMetadataList
import com.example.ui.IslamicViewModel
import com.example.ui.translation.IslamicTranslations
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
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
            surahsList.filter {
                it.nameEnglish.contains(searchQuery, ignoreCase = true) ||
                it.nameAmharic.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    Scaffold(
        topBar = {
            Column {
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
                                    IslamicTranslations.get("quran", appLang)
                                } else {
                                    val surah = surahsList.find { it.number == selectedSurahNumber }
                                    surah?.let { "${it.number}. ${it.nameEnglish} (${it.nameAmharic})" } ?: ""
                                }
                            },
                            color = Color(0xFF1E1E1E),
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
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
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Back",
                                tint = Color(0xFF1E1E1E)
                            )
                        }
                    },
                    actions = {
                        if (activeTab == 0 && !showCoverPage) {
                            IconButton(onClick = { showBookmarksDialog = true }) {
                                Icon(
                                    imageVector = Icons.Default.Bookmarks,
                                    contentDescription = "Page Bookmarks",
                                    tint = Color(0xFFE5A93C)
                                )
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.White,
                        titleContentColor = Color(0xFF1E1E1E),
                        navigationIconContentColor = Color(0xFF1E1E1E)
                    )
                )
                Divider(color = Color(0xFFEEEEEE), thickness = 1.dp)
            }
        }
    ) { padding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(padding)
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
                                    fontFamily = FontFamily.Serif,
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
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF0F5A44).copy(alpha = 0.08f))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Surah Button
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color.White)
                                    .border(1.dp, Color(0xFF0F5A44).copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                                    .clickable { showSurahJumpDialog = true }
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                                    .testTag("surah_jump_btn"),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.Search, contentDescription = null, tint = Color(0xFF0F5A44), modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (appLang == "am") activeSurah.nameAmharic else activeSurah.nameEnglish,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF0F5A44)
                                )
                            }

                            // Juz Button
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(Color.White)
                                    .border(1.dp, Color(0xFF0F5A44).copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                                    .clickable { showJuzJumpDialog = true }
                                    .padding(horizontal = 10.dp, vertical = 6.dp)
                                    .testTag("juz_jump_btn"),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.GridOn, contentDescription = null, tint = Color(0xFF0F5A44), modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "${IslamicTranslations.get("juz", appLang)} $activeJuz",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF0F5A44)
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

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(horizontal = 12.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .border(1.dp, Color(0xFFE0D8C8), RoundedCornerShape(12.dp))
                            .background(Color(0xFFFCF8F1))
                            .transformable(state = transformState)
                            .pointerInput(mushafPage) {
                                detectTapGestures(
                                    onDoubleTap = {
                                        if (scale > 1f) {
                                            scale = 1f
                                            offset = Offset.Zero
                                        } else {
                                            scale = 1.8f
                                        }
                                    }
                                )
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer(
                                    scaleX = scale,
                                    scaleY = scale,
                                    translationX = offset.x,
                                    translationY = offset.y
                                )
                        ) {
                            val pageUrl = "https://android.quran.com/data/width_1024/page${String.format("%03d", mushafPage)}.png"
                            SubcomposeAsyncImage(
                                model = pageUrl,
                                contentDescription = "Quran Page $mushafPage",
                                loading = {
                                    Box(
                                        modifier = Modifier.fillMaxSize(),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                            CircularProgressIndicator(color = Color(0xFF0F5A44))
                                            Spacer(modifier = Modifier.height(8.dp))
                                            Text("ገጹ እየተጫነ ነው...", fontSize = 11.sp, color = Color.Gray)
                                        }
                                    }
                                },
                                error = {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(16.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.WifiOff,
                                            contentDescription = null,
                                            tint = Color.Gray,
                                            modifier = Modifier.size(44.dp)
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(
                                            text = if (appLang == "am") "ገጹን መጫን አልተቻለም። እባክዎ ኢንተርኔት ያብሩ።" else "Could not load Quran page image. Please check internet connection.",
                                            fontSize = 12.sp,
                                            color = Color.Gray,
                                            textAlign = TextAlign.Center,
                                            lineHeight = 18.sp
                                        )
                                        Spacer(modifier = Modifier.height(12.dp))
                                        Button(
                                            onClick = { viewModel.setMushafPage(mushafPage) }, // forces re-render
                                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F5A44))
                                        ) {
                                            Text(text = if (appLang == "am") "ደግመህ ሞክር" else "Retry")
                                        }
                                    }
                                },
                                contentScale = ContentScale.Fit,
                                modifier = Modifier.fillMaxSize()
                            )
                        }

                        // Decorative Parchment Ribbon at Corners
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(8.dp)
                                .border(1.dp, Color(0xFFE8D8B8).copy(alpha = 0.5f), RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            // Empty decorative box to outline inner parchment look
                        }
                    }

                    // BOTTOM NAVIGATION BAR (Matches the user's reference image!)
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // Left navigation (Previous Page)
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
                                    tint = if (mushafPage > 1) Color(0xFFE5A93C) else Color.LightGray,
                                    modifier = Modifier.size(36.dp)
                                )
                            }

                            // Middle Circular Page Badge indicator (Clickable for input/slide jump!)
                            Box(
                                modifier = Modifier
                                    .size(50.dp)
                                    .clip(CircleShape)
                                    .background(Color(0xFF2B2B2B))
                                    .clickable { showPageJumpDialog = true }
                                    .testTag("page_circle_badge"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = mushafPage.toString(),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = Color.White
                                )
                            }

                            // Bookmark toggle for this page
                            val isPageBookmarked = pageBookmarks.contains(mushafPage)
                            IconButton(
                                onClick = { viewModel.togglePageBookmark(mushafPage) },
                                modifier = Modifier.testTag("bookmark_page_btn")
                            ) {
                                Icon(
                                    imageVector = if (isPageBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                    contentDescription = "Bookmark Page",
                                    tint = if (isPageBookmarked) Color(0xFFE5A93C) else Color.Gray,
                                    modifier = Modifier.size(28.dp)
                                )
                            }

                            // Right navigation (Next Page)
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
                                    tint = if (mushafPage < 604) Color(0xFFE5A93C) else Color.LightGray,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                        }
                    }
                }
            } else {
                // TEXT-BASED SURAH LIST TAB (Original View preserved!)
                if (selectedSurahNumber == null) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            placeholder = { Text(IslamicTranslations.get("search_surah", appLang)) },
                            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                            trailingIcon = {
                                if (searchQuery.isNotEmpty()) {
                                    IconButton(onClick = { searchQuery = "" }) {
                                        Icon(Icons.Default.Clear, contentDescription = null)
                                    }
                                }
                            },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF0F5A44),
                                unfocusedBorderColor = Color.LightGray
                            ),
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp)
                        )

                        LazyColumn(
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(filteredSurahs) { surah ->
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { selectedSurahNumber = surah.number },
                                    shape = RoundedCornerShape(12.dp),
                                    colors = CardDefaults.cardColors(containerColor = Color.White),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Box(
                                                modifier = Modifier
                                                    .size(36.dp)
                                                    .clip(RoundedCornerShape(8.dp))
                                                    .background(Color(0xFFE6F4EA)),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Text(
                                                    text = surah.number.toString(),
                                                    color = Color(0xFF0F5A44),
                                                    fontWeight = FontWeight.Bold,
                                                    fontSize = 14.sp
                                                )
                                            }

                                            Spacer(modifier = Modifier.width(16.dp))

                                            Column {
                                                Text(
                                                    text = surah.nameEnglish,
                                                    style = MaterialTheme.typography.titleMedium,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Color.Black
                                                )
                                                Text(
                                                    text = "${surah.nameAmharic} • ${surah.verseCount} Verses",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = Color.Gray
                                                )
                                            }
                                        }

                                        Text(
                                            text = surah.nameArabic,
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF0F5A44),
                                            fontFamily = FontFamily.Serif
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else {
                    // Surah Details View (Lists all verses in chosen Surah)
                    val surahNum = selectedSurahNumber!!
                    val surahMeta = remember(surahNum) { surahsList.find { it.number == surahNum } }
                    val versesList = remember(surahNum) {
                        IslamicData.surahs.filter { it.surahNumber == surahNum }
                    }

                    if (versesList.isEmpty()) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.CloudDownload,
                                contentDescription = null,
                                tint = Color(0xFF0F5A44),
                                modifier = Modifier.size(64.dp)
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = if (appLang == "am") "ይህ ሱራ በቅርቡ ይጫናል..." else "Full verses for Surah ${surahMeta?.nameEnglish} are coming in the next update!",
                                textAlign = TextAlign.Center,
                                style = MaterialTheme.typography.bodyLarge,
                                color = Color.DarkGray
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            Button(
                                onClick = { selectedSurahNumber = null },
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F5A44))
                            ) {
                                Text("Go Back")
                            }
                        }
                    } else {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            item {
                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFAF2E4)),
                                    border = BorderStroke(1.dp, Color(0xFFCD853F))
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        Text(
                                            text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                                            fontSize = 24.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF4A3B32),
                                            textAlign = TextAlign.Center,
                                            fontFamily = FontFamily.Serif
                                        )
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = "In the name of Allah, the Entirely Merciful, the Especially Merciful.",
                                            fontSize = 11.sp,
                                            color = Color.Gray,
                                            textAlign = TextAlign.Center
                                        )
                                    }
                                }
                            }

                            items(versesList) { verse ->
                                val isBookmarked = allBookmarks.any {
                                    it.surahNumber == verse.surahNumber && it.verseNumber == verse.verseNumber
                                }

                                Card(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = CardDefaults.cardColors(containerColor = Color.White),
                                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                                    border = BorderStroke(1.dp, Color(0xFFE8D8B8).copy(alpha = 0.5f))
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(16.dp)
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
                                                    tint = if (isBookmarked) Color(0xFFD4AF37) else Color.Gray
                                                )
                                            }
                                        }

                                        Spacer(modifier = Modifier.height(14.dp))

                                        Text(
                                            text = formatQuranText(verse.cleanTextArabic),
                                            fontSize = 32.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF1A1A1A),
                                            fontFamily = FontFamily.Serif,
                                            textAlign = TextAlign.Center,
                                            lineHeight = 48.sp,
                                            modifier = Modifier.fillMaxWidth()
                                        )

                                        Spacer(modifier = Modifier.height(14.dp))

                                        Divider(color = Color(0xFFE8D8B8).copy(alpha = 0.6f))
                                        Spacer(modifier = Modifier.height(10.dp))

                                        Text(
                                            text = "አማርኛ:",
                                            fontSize = 12.sp,
                                            color = Color(0xFF8A6D3B),
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = verse.textAmharic,
                                            fontSize = 15.sp,
                                            lineHeight = 22.sp,
                                            color = Color(0xFF2C2C2C)
                                        )

                                        Spacer(modifier = Modifier.height(10.dp))

                                        Text(
                                            text = "English:",
                                            fontSize = 12.sp,
                                            color = Color(0xFF8A6D3B),
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = verse.textEnglish,
                                            fontSize = 15.sp,
                                            lineHeight = 22.sp,
                                            color = Color(0xFF2C2C2C)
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
                surahsList.filter {
                    it.nameEnglish.contains(dialogSearchQuery, ignoreCase = true) ||
                    it.nameAmharic.contains(dialogSearchQuery, ignoreCase = true) ||
                    it.number.toString() == dialogSearchQuery
                }
            }
        }

        Dialog(onDismissRequest = { showSurahJumpDialog = false }) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(LocalConfiguration.current.screenHeightDp.dp * 0.75f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (appLang == "am") "ወደ ሱራ ሂድ" else "Jump to Surah",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F5A44)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = dialogSearchQuery,
                        onValueChange = { dialogSearchQuery = it },
                        placeholder = { Text(if (appLang == "am") "ሱራ ፈልግ..." else "Search surah...") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                        shape = RoundedCornerShape(10.dp)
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
                                    .clip(RoundedCornerShape(8.dp))
                                    .clickable {
                                        viewModel.setMushafPage(startPage)
                                        showSurahJumpDialog = false
                                    }
                                    .background(Color(0xFFF7F7F7))
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = "${surah.number}.",
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF0F5A44),
                                        modifier = Modifier.width(28.dp)
                                    )
                                    Column {
                                        Text(
                                            text = surah.nameEnglish,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp
                                        )
                                        Text(
                                            text = "${surah.nameAmharic} • ${IslamicTranslations.get("page", appLang)} $startPage",
                                            fontSize = 11.sp,
                                            color = Color.Gray
                                        )
                                    }
                                }
                                Text(
                                    text = surah.nameArabic,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = Color(0xFF0F5A44)
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    TextButton(
                        onClick = { showSurahJumpDialog = false },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text("እሺ", color = Color(0xFF0F5A44))
                    }
                }
            }
        }
    }

    // 2. JUZ JUMP DIALOG
    if (showJuzJumpDialog) {
        Dialog(onDismissRequest = { showJuzJumpDialog = false }) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (appLang == "am") "ወደ ጁዝ ሂድ" else "Jump to Juz",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F5A44)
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
                            Box(
                                modifier = Modifier
                                    .aspectRatio(1f)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(
                                        if (getJuzForPage(mushafPage) == juzNum) Color(0xFF0F5A44) else Color(0xFFFAF2E4)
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
                                        color = if (getJuzForPage(mushafPage) == juzNum) Color.White else Color(0xFF0F5A44)
                                    )
                                    Text(
                                        text = "${IslamicTranslations.get("page", appLang)} $startPage",
                                        fontSize = 8.sp,
                                        color = if (getJuzForPage(mushafPage) == juzNum) Color.White.copy(alpha = 0.8f) else Color.Gray
                                    )
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    TextButton(
                        onClick = { showJuzJumpDialog = false },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text("ዝጋ (Close)", color = Color(0xFF0F5A44))
                    }
                }
            }
        }
    }

    // 3. PAGE JUMP DIALOG (SLIDER)
    if (showPageJumpDialog) {
        var sliderValue by remember { mutableStateOf(mushafPage.toFloat()) }
        Dialog(onDismissRequest = { showPageJumpDialog = false }) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = if (appLang == "am") "ወደ ገጽ መዝለል" else "Jump to Page",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F5A44)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFAF2E4)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = sliderValue.toInt().toString(),
                            fontWeight = FontWeight.Bold,
                            fontSize = 26.sp,
                            color = Color(0xFF0F5A44)
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Slider(
                        value = sliderValue,
                        onValueChange = { sliderValue = it },
                        valueRange = 1f..604f,
                        colors = SliderDefaults.colors(
                            thumbColor = Color(0xFFD4AF37),
                            activeTrackColor = Color(0xFF0F5A44),
                            inactiveTrackColor = Color.LightGray
                        ),
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("ገጽ 1", fontSize = 11.sp, color = Color.Gray)
                        Text("ገጽ 604", fontSize = 11.sp, color = Color.Gray)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        TextButton(onClick = { showPageJumpDialog = false }) {
                            Text("ተው (Cancel)", color = Color.Gray)
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Button(
                            onClick = {
                                viewModel.setMushafPage(sliderValue.toInt())
                                showPageJumpDialog = false
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F5A44))
                        ) {
                            Text(if (appLang == "am") "ሂድ (Go)" else "Jump")
                        }
                    }
                }
            }
        }
    }

    // 4. MUSHAF BOOKMARKS DIALOG
    if (showBookmarksDialog) {
        Dialog(onDismissRequest = { showBookmarksDialog = false }) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(LocalConfiguration.current.screenHeightDp.dp * 0.6f),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (appLang == "am") "የተቀመጡ ገጾች (ዕልባቶች)" else "Bookmarked Pages",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF0F5A44)
                        )
                        IconButton(onClick = { showBookmarksDialog = false }) {
                            Icon(Icons.Default.Close, contentDescription = "Close")
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))

                    if (pageBookmarks.isEmpty()) {
                        Box(
                            modifier = Modifier.weight(1f).fillMaxWidth(),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(Icons.Default.BookmarkBorder, contentDescription = null, modifier = Modifier.size(48.dp), tint = Color.LightGray)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = if (appLang == "am") "እስካሁን ምንም የተቀመጠ ገጽ የለም።" else "No bookmarked pages yet.",
                                    color = Color.Gray,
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
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(Color(0xFFFAF2E4).copy(alpha = 0.5f))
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
                                            tint = Color(0xFFD4AF37),
                                            modifier = Modifier.size(20.dp)
                                        )
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column {
                                            Text(
                                                text = "${IslamicTranslations.get("page", appLang)} $page",
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 14.sp,
                                                color = Color(0xFF0F5A44)
                                            )
                                            Text(
                                                text = "ሱራ: ${if (appLang == "am") surah.nameAmharic else surah.nameEnglish} • Juz ${getJuzForPage(page)}",
                                                fontSize = 11.sp,
                                                color = Color.Gray
                                            )
                                        }
                                    }
                                    Icon(
                                        imageVector = Icons.Default.ChevronRight,
                                        contentDescription = "Go",
                                        tint = Color(0xFF0F5A44),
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
            .size(38.dp)
            .padding(2.dp),
        contentAlignment = Alignment.Center
    ) {
        androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
            val radius = size.minDimension / 2f
            val center = Offset(size.width / 2, size.height / 2)
            
            // Draw outer gold/bronze thin circle
            drawCircle(
                color = Color(0xFFB8860B),
                radius = radius,
                style = androidx.compose.ui.graphics.drawscope.Stroke(width = 1.5.dp.toPx())
            )
            
            // Draw inner dotted circle
            drawCircle(
                color = Color(0xFFD4AF37),
                radius = radius - 3.dp.toPx(),
                style = androidx.compose.ui.graphics.drawscope.Stroke(
                    width = 1.2.dp.toPx(),
                    pathEffect = androidx.compose.ui.graphics.PathEffect.dashPathEffect(floatArrayOf(5f, 5f), 0f)
                )
            )
            
            // Draw 8 golden spokes
            val numSpokes = 8
            for (i in 0 until numSpokes) {
                val angle = (i * 360f / numSpokes) * (Math.PI / 180f)
                val spokeRadius = radius - 1.5.dp.toPx()
                val nodeX = center.x + Math.cos(angle).toFloat() * spokeRadius
                val nodeY = center.y + Math.sin(angle).toFloat() * spokeRadius
                drawCircle(
                    color = Color(0xFFCD7F32),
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
            color = Color(0xFF4E3629),
            fontFamily = FontFamily.Serif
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
                withStyle(style = androidx.compose.ui.text.SpanStyle(color = Color(0xFFD32F2F), fontWeight = FontWeight.Bold)) {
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
        "\u0670"  // Alif Khanjariyah
    )
    var result = text
    for (d in diacritics) {
        result = result.replace(d, "")
    }
    return result
}
