package com.example.ui.screens

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CollectionsBookmark
import androidx.compose.material.icons.filled.FileUpload
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.data.MushafPageStore
import com.example.ui.theme.AppSansFontFamily
import com.example.ui.theme.ClockMonoFontFamily
import kotlinx.coroutines.launch

/**
 * Clean white & warm-orange Madinah Mushaf (Hafs) image reader — strictly NO green and NO gold.
 * Displays only user-provided high-resolution page images stored locally for offline reading.
 */
private object MushafReaderPalette {
    val White = Color(0xFFFFFFFF)
    val Ink = Color(0xFF1A1A1A)
    val MutedInk = Color(0xFF6B6B6B)
    val Divider = Color(0xFFE6E6E6)
    val Orange = Color(0xFFE67617)
    val OrangeDisabled = Color(0xFFD5C4B6)
    val CreamPill = Color(0xFFFDF0E4)
    val NeutralSurface = Color(0xFFF7F7F7)
}

@Composable
fun MushafImageReaderScreen(
    onBack: () -> Unit
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val initialPage = remember { MushafPageStore.getLastReadPage(context) }
    val pagerState = rememberPagerState(
        initialPage = (initialPage - 1).coerceIn(0, MushafPageStore.TOTAL_PAGES - 1),
        pageCount = { MushafPageStore.TOTAL_PAGES }
    )
    val currentPageNumber = pagerState.currentPage + 1

    var bookmarks by remember { mutableStateOf(MushafPageStore.getBookmarks(context)) }
    var availablePages by remember { mutableStateOf(MushafPageStore.getAvailablePages(context)) }
    var importRevision by remember { mutableIntStateOf(0) }
    var showPagesDialog by remember { mutableStateOf(false) }
    var isImporting by remember { mutableStateOf(false) }

    val isBookmarked = bookmarks.contains(currentPageNumber)

    // Persist last-read page as the user turns pages
    LaunchedEffect(currentPageNumber) {
        MushafPageStore.saveLastReadPage(context, currentPageNumber)
    }

    // Zero-permission document picker for importing user-provided Mushaf page images offline
    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenMultipleDocuments()
    ) { uris: List<Uri> ->
        if (uris.isNotEmpty()) {
            scope.launch {
                isImporting = true
                val count = MushafPageStore.importPageUris(
                    context = context,
                    uris = uris,
                    fallbackStartPage = currentPageNumber
                )
                availablePages = MushafPageStore.getAvailablePages(context)
                importRevision++
                isImporting = false
                Toast.makeText(
                    context,
                    if (count > 0) "Saved $count page image(s) offline" else "No image files imported",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    fun jumpToPage(page: Int) {
        val targetIndex = (page.coerceIn(1, MushafPageStore.TOTAL_PAGES) - 1)
        scope.launch {
            pagerState.animateScrollToPage(targetIndex)
        }
    }

    Scaffold(
        containerColor = MushafReaderPalette.White,
        contentWindowInsets = WindowInsets.systemBars,
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MushafReaderPalette.White)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 56.dp)
                        .padding(horizontal = 6.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("mushaf_reader_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = MushafReaderPalette.Ink
                        )
                    }
                    Text(
                        text = "Read Quran",
                        fontFamily = AppSansFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 19.sp,
                        color = MushafReaderPalette.Ink,
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 6.dp)
                    )
                    IconButton(
                        onClick = {
                            bookmarks = MushafPageStore.toggleBookmark(context, currentPageNumber)
                            Toast.makeText(
                                context,
                                if (bookmarks.contains(currentPageNumber)) {
                                    "Page $currentPageNumber bookmarked"
                                } else {
                                    "Bookmark removed"
                                },
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        modifier = Modifier.testTag("mushaf_reader_bookmark_button")
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) {
                                Icons.Filled.Bookmark
                            } else {
                                Icons.Outlined.BookmarkBorder
                            },
                            contentDescription = if (isBookmarked) "Remove bookmark" else "Bookmark page",
                            tint = MushafReaderPalette.Orange
                        )
                    }
                    IconButton(
                        onClick = { showPagesDialog = true },
                        modifier = Modifier.testTag("mushaf_reader_pages_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.CollectionsBookmark,
                            contentDescription = "Pages and bookmarks",
                            tint = MushafReaderPalette.Orange
                        )
                    }
                }
                HorizontalDivider(color = MushafReaderPalette.Divider, thickness = 1.dp)
            }
        },
        bottomBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MushafReaderPalette.White)
            ) {
                HorizontalDivider(color = MushafReaderPalette.Divider, thickness = 1.dp)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 64.dp)
                        .padding(horizontal = 24.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    // Previous page (<)
                    IconButton(
                        onClick = {
                            if (currentPageNumber > 1) jumpToPage(currentPageNumber - 1)
                        },
                        enabled = currentPageNumber > 1,
                        modifier = Modifier.testTag("mushaf_prev_page_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                            contentDescription = "Previous page",
                            tint = if (currentPageNumber > 1) {
                                MushafReaderPalette.Orange
                            } else {
                                MushafReaderPalette.OrangeDisabled
                            },
                            modifier = Modifier.size(30.dp)
                        )
                    }

                    Spacer(modifier = Modifier.width(18.dp))

                    // Centered page number pill (tap to jump to any page 1..604)
                    Surface(
                        onClick = { showPagesDialog = true },
                        shape = RoundedCornerShape(26.dp),
                        color = MushafReaderPalette.CreamPill,
                        modifier = Modifier
                            .widthIn(min = 76.dp)
                            .heightIn(min = 48.dp)
                            .testTag("mushaf_page_number_pill")
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                        ) {
                            Text(
                                text = "$currentPageNumber",
                                fontFamily = ClockMonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = MushafReaderPalette.Ink
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(18.dp))

                    // Next page (>)
                    IconButton(
                        onClick = {
                            if (currentPageNumber < MushafPageStore.TOTAL_PAGES) {
                                jumpToPage(currentPageNumber + 1)
                            }
                        },
                        enabled = currentPageNumber < MushafPageStore.TOTAL_PAGES,
                        modifier = Modifier.testTag("mushaf_next_page_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = "Next page",
                            tint = if (currentPageNumber < MushafPageStore.TOTAL_PAGES) {
                                MushafReaderPalette.Orange
                            } else {
                                MushafReaderPalette.OrangeDisabled
                            },
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MushafReaderPalette.White)
                .padding(innerPadding)
        ) {
            // RTL HorizontalPager so swiping right-to-left advances page 1 -> 2 -> ... -> 604
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                HorizontalPager(
                    state = pagerState,
                    beyondViewportPageCount = 1,
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MushafReaderPalette.White)
                        .testTag("mushaf_rtl_pager")
                ) { pageIndex ->
                    val pageNum = pageIndex + 1
                    val source = remember(pageNum, importRevision) {
                        MushafPageStore.resolvePageSource(context, pageNum)
                    }

                    // Keep inner page content LTR for consistent button/text alignment
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        if (source != null) {
                            ZoomableMushafImagePage(
                                pageNumber = pageNum,
                                imageModel = source
                            )
                        } else {
                            MissingPagePlaceholder(
                                pageNumber = pageNum,
                                availablePages = availablePages,
                                isImporting = isImporting,
                                onImportClick = {
                                    importLauncher.launch(arrayOf("image/*"))
                                },
                                onJumpToPage = { jumpToPage(it) }
                            )
                        }
                    }
                }
            }
        }
    }

    if (showPagesDialog) {
        MushafPagesDialog(
            currentPage = currentPageNumber,
            bookmarks = bookmarks,
            availablePages = availablePages,
            isImporting = isImporting,
            onDismiss = { showPagesDialog = false },
            onJumpToPage = { target ->
                showPagesDialog = false
                jumpToPage(target)
            },
            onRemoveBookmark = { target ->
                bookmarks = MushafPageStore.toggleBookmark(context, target)
            },
            onImportImages = {
                showPagesDialog = false
                importLauncher.launch(arrayOf("image/*"))
            }
        )
    }
}

@Composable
private fun ZoomableMushafImagePage(
    pageNumber: Int,
    imageModel: Any
) {
    val context = LocalContext.current
    var scale by remember(pageNumber) { mutableFloatStateOf(1f) }
    var offset by remember(pageNumber) { mutableStateOf(Offset.Zero) }

    val transformState = rememberTransformableState { zoomChange, panChange, _ ->
        val newScale = (scale * zoomChange).coerceIn(1f, 3.5f)
        scale = newScale
        offset = if (newScale > 1f) {
            offset + panChange
        } else {
            Offset.Zero
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MushafReaderPalette.White)
            .pointerInput(pageNumber) {
                detectTapGestures(
                    onDoubleTap = {
                        if (scale > 1.05f) {
                            scale = 1f
                            offset = Offset.Zero
                        } else {
                            scale = 2f
                        }
                    }
                )
            }
            .then(
                if (scale > 1.02f) Modifier.transformable(state = transformState) else Modifier
            ),
        contentAlignment = Alignment.Center
    ) {
        val request = remember(imageModel) {
            ImageRequest.Builder(context)
                .data(imageModel)
                .crossfade(false)
                .build()
        }
        AsyncImage(
            model = request,
            contentDescription = "Madinah Mushaf Page $pageNumber",
            contentScale = ContentScale.FillWidth,
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer(
                    scaleX = scale,
                    scaleY = scale,
                    translationX = offset.x,
                    translationY = offset.y
                )
                .testTag("mushaf_image_page_$pageNumber")
        )
    }
}

/**
 * Respectful clean white state for any page whose image file has not yet been provided.
 * Strictly zero generated or redrawn Quran text.
 */
@Composable
private fun MissingPagePlaceholder(
    pageNumber: Int,
    availablePages: List<Int>,
    isImporting: Boolean,
    onImportClick: () -> Unit,
    onJumpToPage: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MushafReaderPalette.White)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 28.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(MushafReaderPalette.CreamPill),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.Image,
                contentDescription = null,
                tint = MushafReaderPalette.Orange,
                modifier = Modifier.size(30.dp)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Page $pageNumber",
            fontFamily = AppSansFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = MushafReaderPalette.Ink
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "No image file is stored locally for page $pageNumber yet.\nAdd your Madinah Mushaf (Hafs) page images to read all 604 pages offline.",
            fontFamily = AppSansFontFamily,
            fontSize = 13.5.sp,
            color = MushafReaderPalette.MutedInk,
            textAlign = TextAlign.Center,
            lineHeight = 20.sp
        )
        Spacer(modifier = Modifier.height(22.dp))
        Button(
            onClick = onImportClick,
            enabled = !isImporting,
            colors = ButtonDefaults.buttonColors(
                containerColor = MushafReaderPalette.Orange,
                contentColor = MushafReaderPalette.White
            ),
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .heightIn(min = 50.dp)
                .testTag("mushaf_import_button")
        ) {
            if (isImporting) {
                CircularProgressIndicator(
                    color = MushafReaderPalette.White,
                    strokeWidth = 2.dp,
                    modifier = Modifier.size(18.dp)
                )
            } else {
                Icon(
                    imageVector = Icons.Default.FileUpload,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = if (isImporting) "Saving offline..." else "Add Page Images Offline",
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp
            )
        }

        if (availablePages.isNotEmpty()) {
            Spacer(modifier = Modifier.height(26.dp))
            Text(
                text = "Available offline pages (${availablePages.size} / ${MushafPageStore.TOTAL_PAGES})",
                fontFamily = AppSansFontFamily,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = MushafReaderPalette.MutedInk
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                availablePages.take(24).forEach { p ->
                    Surface(
                        onClick = { onJumpToPage(p) },
                        shape = RoundedCornerShape(18.dp),
                        color = MushafReaderPalette.CreamPill,
                        border = BorderStroke(1.dp, MushafReaderPalette.Orange.copy(alpha = 0.4f)),
                        modifier = Modifier.heightIn(min = 48.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(horizontal = 16.dp)
                        ) {
                            Text(
                                text = "Page $p",
                                fontFamily = ClockMonoFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = MushafReaderPalette.Orange
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MushafPagesDialog(
    currentPage: Int,
    bookmarks: Set<Int>,
    availablePages: List<Int>,
    isImporting: Boolean,
    onDismiss: () -> Unit,
    onJumpToPage: (Int) -> Unit,
    onRemoveBookmark: (Int) -> Unit,
    onImportImages: () -> Unit
) {
    var pageInput by remember { mutableStateOf(currentPage.toString()) }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MushafReaderPalette.White,
            border = BorderStroke(1.dp, MushafReaderPalette.Divider),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "Mushaf Pages",
                            fontFamily = AppSansFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = MushafReaderPalette.Ink
                        )
                        Text(
                            text = "${availablePages.size} / ${MushafPageStore.TOTAL_PAGES} stored offline",
                            fontSize = 12.sp,
                            color = MushafReaderPalette.MutedInk
                        )
                    }
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = MushafReaderPalette.Ink)
                    }
                }

                // Go to page input (1..604)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = pageInput,
                        onValueChange = { raw ->
                            pageInput = raw.filter { it.isDigit() }.take(3)
                        },
                        singleLine = true,
                        label = { Text("Page (1–604)") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MushafReaderPalette.Orange,
                            focusedLabelColor = MushafReaderPalette.Orange,
                            cursorColor = MushafReaderPalette.Orange,
                            focusedTextColor = MushafReaderPalette.Ink,
                            unfocusedTextColor = MushafReaderPalette.Ink
                        ),
                        modifier = Modifier.weight(1f)
                    )
                    Button(
                        onClick = {
                            val num = pageInput.toIntOrNull()
                            if (num != null && num in 1..MushafPageStore.TOTAL_PAGES) {
                                onJumpToPage(num)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MushafReaderPalette.Orange,
                            contentColor = MushafReaderPalette.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.heightIn(min = 52.dp)
                    ) {
                        Text("Go", fontWeight = FontWeight.Bold)
                    }
                }

                // Saved Bookmarks
                if (bookmarks.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Bookmarks",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp,
                            color = MushafReaderPalette.Ink
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            bookmarks.forEach { bPage ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                        .background(MushafReaderPalette.CreamPill)
                                        .border(1.dp, MushafReaderPalette.Orange.copy(alpha = 0.45f), RoundedCornerShape(18.dp))
                                        .clickable { onJumpToPage(bPage) }
                                        .padding(start = 12.dp, end = 4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Bookmark,
                                        contentDescription = null,
                                        tint = MushafReaderPalette.Orange,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "$bPage",
                                        fontFamily = ClockMonoFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = MushafReaderPalette.Ink
                                    )
                                    IconButton(
                                        onClick = { onRemoveBookmark(bPage) },
                                        modifier = Modifier.size(48.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "Remove bookmark $bPage",
                                            tint = MushafReaderPalette.MutedInk,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Available offline pages
                if (availablePages.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Offline Pages Ready",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp,
                            color = MushafReaderPalette.Ink
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            availablePages.take(40).forEach { p ->
                                Surface(
                                    onClick = { onJumpToPage(p) },
                                    shape = RoundedCornerShape(16.dp),
                                    color = if (p == currentPage) {
                                        MushafReaderPalette.Orange
                                    } else {
                                        MushafReaderPalette.NeutralSurface
                                    },
                                    modifier = Modifier.heightIn(min = 48.dp)
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier.padding(horizontal = 14.dp)
                                    ) {
                                        Text(
                                            text = "$p",
                                            fontFamily = ClockMonoFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp,
                                            color = if (p == currentPage) {
                                                MushafReaderPalette.White
                                            } else {
                                                MushafReaderPalette.Ink
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Import offline page images button
                OutlinedButton(
                    onClick = onImportImages,
                    enabled = !isImporting,
                    border = BorderStroke(1.dp, MushafReaderPalette.Orange),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.FileUpload,
                        contentDescription = null,
                        tint = MushafReaderPalette.Orange,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Import More Page Images Offline",
                        color = MushafReaderPalette.Orange,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 13.5.sp
                    )
                }
            }
        }
    }
}
