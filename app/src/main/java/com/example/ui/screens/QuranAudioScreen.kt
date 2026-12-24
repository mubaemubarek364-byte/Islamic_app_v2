package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.QuranAudioCacheManager
import com.example.data.Reciter
import com.example.data.SurahMetadata
import com.example.data.SurahMetadataList
import com.example.ui.IslamicViewModel
import com.example.ui.theme.ClockMonoFontFamily
import com.example.ui.theme.QuranArabicFontFamily
import com.example.ui.theme.SanctuaryBackdrop
import com.example.ui.theme.SanctuaryPalette
import com.example.ui.translation.IslamicTranslations

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuranAudioScreen(
    viewModel: IslamicViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val appLang by viewModel.appLanguage.collectAsState()
    val currentReciter by viewModel.currentReciter.collectAsState()
    val currentPlayingSurah by viewModel.currentPlayingSurah.collectAsState()
    val isQuranPlaying by viewModel.isQuranAudioPlaying.collectAsState()
    val isQuranLoading by viewModel.isQuranLoading.collectAsState()
    val isCurrentOffline by viewModel.isCurrentAudioOffline.collectAsState()
    val audioError by viewModel.audioErrorMessage.collectAsState()
    val downloadedKeys by viewModel.downloadedAudioKeys.collectAsState()
    val bundledSurahs by viewModel.bundledSurahs.collectAsState()
    val downloadProgress by viewModel.audioDownloadProgress.collectAsState()
    val storageByReciter by viewModel.audioStorageByReciter.collectAsState()
    val positionMs by viewModel.quranPositionMs.collectAsState()
    val durationMs by viewModel.quranDurationMs.collectAsState()

    var searchQuery by remember { mutableStateOf("") }
    var showOfflineOnly by remember { mutableStateOf(false) }
    var pendingDeleteSurah by remember { mutableStateOf<SurahMetadata?>(null) }
    var showClearAllConfirm by remember { mutableStateOf(false) }

    val surahsList = remember { SurahMetadataList.surahs }

    val reciterOfflineCount by remember(downloadedKeys, bundledSurahs, currentReciter) {
        derivedStateOf {
            val prefix = "${currentReciter.id}:"
            val downloadedNums = downloadedKeys
                .filter { it.startsWith(prefix) }
                .mapNotNull { it.removePrefix(prefix).toIntOrNull() }
                .toSet()
            if (currentReciter.id == Reciter.BUNDLED_RECITER_ID) {
                (downloadedNums + bundledSurahs).size
            } else {
                downloadedNums.size
            }
        }
    }
    val reciterActiveDownloads by remember(downloadProgress, currentReciter) {
        derivedStateOf {
            val prefix = "${currentReciter.id}:"
            downloadProgress.keys.count { it.startsWith(prefix) }
        }
    }
    val reciterStorageBytes = storageByReciter[currentReciter.id] ?: 0L

    val filteredSurahs by remember(searchQuery, showOfflineOnly, downloadedKeys, bundledSurahs, currentReciter) {
        derivedStateOf {
            val q = searchQuery.trim()
            surahsList.filter { s ->
                val isBundledForReciter = currentReciter.id == Reciter.BUNDLED_RECITER_ID && bundledSurahs.contains(s.number)
                val isSavedOffline = downloadedKeys.contains(QuranAudioCacheManager.keyFor(currentReciter.id, s.number))
                val matchesOffline = !showOfflineOnly || isBundledForReciter || isSavedOffline
                val matchesSearch = q.isEmpty() ||
                    s.nameEnglish.contains(q, ignoreCase = true) ||
                    s.nameAmharic.contains(q, ignoreCase = true) ||
                    s.nameArabic.contains(q, ignoreCase = true) ||
                    s.number.toString() == q
                matchesOffline && matchesSearch
            }
        }
    }

    Scaffold(
        containerColor = SanctuaryPalette.DeepNight,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = IslamicTranslations.get("quran_audio", appLang),
                        fontWeight = FontWeight.Bold,
                        fontSize = 19.sp
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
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
            Column(modifier = Modifier.fillMaxSize()) {
                // Search Bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                        .testTag("quran_search_bar"),
                    placeholder = {
                        Text(
                            text = IslamicTranslations.get("search_surah", appLang),
                            color = SanctuaryPalette.TextSecondary
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = SanctuaryPalette.Gold
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(
                                    imageVector = Icons.Default.Clear,
                                    contentDescription = "Clear search",
                                    tint = SanctuaryPalette.GoldBright
                                )
                            }
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = SanctuaryPalette.TextPrimary,
                        unfocusedTextColor = SanctuaryPalette.TextPrimary,
                        focusedContainerColor = SanctuaryPalette.Surface,
                        unfocusedContainerColor = SanctuaryPalette.Surface,
                        focusedBorderColor = SanctuaryPalette.Gold,
                        unfocusedBorderColor = SanctuaryPalette.GoldBorder
                    ),
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp)
                )

                // Error / Offline Banner
                AnimatedVisibility(visible = audioError != null) {
                    audioError?.let { msg ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 4.dp)
                                .testTag("audio_error_banner"),
                            shape = RoundedCornerShape(14.dp),
                            color = Color(0xFF4A1818),
                            border = BorderStroke(1.dp, Color(0xFFE57373))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CloudOff,
                                    contentDescription = null,
                                    tint = Color(0xFFFFCDD2),
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = msg,
                                    color = Color(0xFFFFEBEE),
                                    fontSize = 12.sp,
                                    lineHeight = 16.sp,
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(onClick = { viewModel.clearAudioError() }) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Dismiss",
                                        tint = Color(0xFFFFCDD2),
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Reciters Section
                Text(
                    text = IslamicTranslations.get("reciter", appLang),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    color = SanctuaryPalette.GoldBright,
                    modifier = Modifier.padding(start = 20.dp, top = 4.dp, bottom = 8.dp)
                )

                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 10.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(Reciter.defaultReciters) { reciter ->
                        val isSelected = currentReciter.id == reciter.id
                        val countForReciter = if (reciter.id == Reciter.BUNDLED_RECITER_ID) {
                            val dl = downloadedKeys.filter { it.startsWith("${reciter.id}:") }
                                .mapNotNull { it.removePrefix("${reciter.id}:").toIntOrNull() }.toSet()
                            (dl + bundledSurahs).size
                        } else {
                            downloadedKeys.count { it.startsWith("${reciter.id}:") }
                        }
                        Surface(
                            modifier = Modifier
                                .widthIn(min = 140.dp, max = 168.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .clickable { viewModel.setReciter(reciter) }
                                .testTag("reciter_${reciter.id}"),
                            shape = RoundedCornerShape(18.dp),
                            color = if (isSelected) SanctuaryPalette.SurfaceActive else SanctuaryPalette.Surface,
                            border = BorderStroke(
                                width = if (isSelected) 1.5.dp else 1.dp,
                                color = if (isSelected) SanctuaryPalette.Gold else SanctuaryPalette.GoldBorder
                            )
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (isSelected) SanctuaryPalette.Gold
                                            else SanctuaryPalette.GoldSubtleBg
                                        )
                                        .border(
                                            1.dp,
                                            SanctuaryPalette.Gold.copy(alpha = 0.5f),
                                            CircleShape
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = reciter.name.first().toString(),
                                        color = if (isSelected) SanctuaryPalette.TextOnGold else SanctuaryPalette.GoldBright,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = reciter.name,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (isSelected) SanctuaryPalette.GoldBright else SanctuaryPalette.TextPrimary,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = reciter.arabicName,
                                    fontSize = 11.sp,
                                    color = SanctuaryPalette.TextSecondary,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    fontFamily = QuranArabicFontFamily
                                )
                                if (countForReciter > 0) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = if (appLang == "am") "$countForReciter ኦፍላይን" else "$countForReciter offline",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF7CE8A6)
                                    )
                                }
                            }
                        }
                    }
                }

                // Offline Storage & Batch Controls Bar
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = SanctuaryPalette.Surface,
                    border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.OfflinePin,
                                    contentDescription = null,
                                    tint = if (reciterOfflineCount > 0) Color(0xFF7CE8A6) else SanctuaryPalette.Gold,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = when {
                                        reciterActiveDownloads > 0 && appLang == "am" ->
                                            "በማውረድ ላይ ($reciterActiveDownloads) • $reciterOfflineCount/114 ተቀምጠዋል"
                                        reciterActiveDownloads > 0 ->
                                            "Downloading ($reciterActiveDownloads) • $reciterOfflineCount/114 saved"
                                        appLang == "am" ->
                                            "ኦፍላይን፡ $reciterOfflineCount/114 (${QuranAudioCacheManager.formatBytes(reciterStorageBytes)})"
                                        appLang == "ar" ->
                                            "بدون إنترنت: $reciterOfflineCount/114 (${QuranAudioCacheManager.formatBytes(reciterStorageBytes)})"
                                        else ->
                                            "Offline: $reciterOfflineCount/114 (${QuranAudioCacheManager.formatBytes(reciterStorageBytes)})"
                                    },
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = SanctuaryPalette.TextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            if (reciterStorageBytes > 0L) {
                                TextButton(
                                    onClick = { showClearAllConfirm = true },
                                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp),
                                    modifier = Modifier.heightIn(min = 48.dp)
                                ) {
                                    Text(
                                        text = when (appLang) {
                                            "am" -> "አጥፋ"
                                            "ar" -> "مسح"
                                            else -> "Clear"
                                        },
                                        fontSize = 11.sp,
                                        color = Color(0xFFFFB4AB),
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            FilterChip(
                                selected = !showOfflineOnly,
                                onClick = { showOfflineOnly = false },
                                label = {
                                    Text(
                                        text = if (appLang == "am") "ሁሉም (114)" else "All (114)",
                                        fontSize = 11.sp,
                                        maxLines = 1
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = SanctuaryPalette.Gold,
                                    selectedLabelColor = SanctuaryPalette.TextOnGold,
                                    containerColor = SanctuaryPalette.DeepNight,
                                    labelColor = SanctuaryPalette.TextPrimary
                                ),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("filter_all_audio")
                            )
                            FilterChip(
                                selected = showOfflineOnly,
                                onClick = { showOfflineOnly = true },
                                label = {
                                    Text(
                                        text = if (appLang == "am") "ኦፍላይን ($reciterOfflineCount)" else "Offline ($reciterOfflineCount)",
                                        fontSize = 11.sp,
                                        maxLines = 1
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color(0xFF1F6F4A),
                                    selectedLabelColor = Color.White,
                                    containerColor = SanctuaryPalette.DeepNight,
                                    labelColor = SanctuaryPalette.TextPrimary
                                ),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("filter_offline_audio")
                            )
                            Spacer(modifier = Modifier.weight(1f))
                            FilledTonalButton(
                                onClick = { viewModel.downloadJuzAmmaOffline(currentReciter) },
                                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                colors = ButtonDefaults.filledTonalButtonColors(
                                    containerColor = SanctuaryPalette.GoldSubtleBg,
                                    contentColor = SanctuaryPalette.GoldBright
                                ),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .heightIn(min = 48.dp)
                                    .testTag("download_juz_amma_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Download,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = when (appLang) {
                                        "am" -> "ጁዝ 30"
                                        "ar" -> "جزء عم"
                                        else -> "Juz 30"
                                    },
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Surahs List
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentPadding = PaddingValues(
                        start = 16.dp,
                        end = 16.dp,
                        top = 4.dp,
                        bottom = if (currentPlayingSurah != null) 160.dp else 24.dp
                    ),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (filteredSurahs.isEmpty()) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 48.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Icon(
                                        imageVector = if (showOfflineOnly) Icons.Default.CloudDownload else Icons.Default.MusicOff,
                                        contentDescription = null,
                                        tint = SanctuaryPalette.Gold.copy(alpha = 0.6f),
                                        modifier = Modifier.size(44.dp)
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = when {
                                            showOfflineOnly && appLang == "am" -> "እስካሁን የወረደ ሱራ የለም። በኢንተርኔት ያውርዱ።"
                                            showOfflineOnly && appLang == "ar" -> "لا توجد سور محفوظة بعد. قم بالتنزيل للاستماع بدون إنترنت."
                                            showOfflineOnly -> "No downloaded Surahs yet. Download any Surah to play offline."
                                            appLang == "am" -> "ምንም ሱራ አልተገኘም"
                                            appLang == "ar" -> "لم يتم العثور على سورة"
                                            else -> "No matching Surah found"
                                        },
                                        color = SanctuaryPalette.TextSecondary,
                                        fontSize = 13.sp,
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.padding(horizontal = 24.dp)
                                    )
                                }
                            }
                        }
                    } else {
                        items(filteredSurahs, key = { it.number }) { surah ->
                            val isThisPlaying = currentPlayingSurah == surah.number
                            val key = QuranAudioCacheManager.keyFor(currentReciter.id, surah.number)
                            val isBundledReady = currentReciter.id == Reciter.BUNDLED_RECITER_ID && bundledSurahs.contains(surah.number)
                            val isDownloadedReady = downloadedKeys.contains(key)
                            val isOfflineReady = isBundledReady || isDownloadedReady
                            val progress = downloadProgress[key]

                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable { viewModel.toggleQuranPlayPause(surah.number) }
                                    .testTag("surah_audio_item_${surah.number}"),
                                shape = RoundedCornerShape(16.dp),
                                color = if (isThisPlaying) SanctuaryPalette.SurfaceActive else SanctuaryPalette.Surface,
                                border = BorderStroke(
                                    width = if (isThisPlaying) 1.5.dp else 1.dp,
                                    color = if (isThisPlaying) SanctuaryPalette.Gold else SanctuaryPalette.GoldBorder
                                )
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(start = 12.dp, end = 6.dp, top = 10.dp, bottom = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(38.dp)
                                            .clip(CircleShape)
                                            .background(
                                                if (isThisPlaying) SanctuaryPalette.Gold
                                                else SanctuaryPalette.GoldSubtleBg
                                            )
                                            .border(
                                                1.dp,
                                                SanctuaryPalette.Gold.copy(alpha = 0.4f),
                                                CircleShape
                                            ),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = surah.number.toString(),
                                            color = if (isThisPlaying) SanctuaryPalette.TextOnGold else SanctuaryPalette.GoldBright,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(10.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(
                                                text = surah.nameEnglish,
                                                fontSize = 14.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = SanctuaryPalette.TextPrimary,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = surah.nameArabic,
                                                fontSize = 15.sp,
                                                color = SanctuaryPalette.GoldBright,
                                                fontWeight = FontWeight.Bold,
                                                fontFamily = QuranArabicFontFamily,
                                                maxLines = 1
                                            )
                                        }
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            val versesLabel = when (appLang) {
                                                "am" -> "${surah.nameAmharic} • ${surah.verseCount} አያት"
                                                "ar" -> "${surah.verseCount} آية"
                                                else -> "${surah.verseCount} verses"
                                            }
                                            Text(
                                                text = versesLabel,
                                                fontSize = 11.sp,
                                                color = SanctuaryPalette.TextSecondary,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            if (isOfflineReady) {
                                                Surface(
                                                    shape = RoundedCornerShape(6.dp),
                                                    color = Color(0xFF145A32)
                                                ) {
                                                    Text(
                                                        text = when {
                                                            isBundledReady && appLang == "am" -> "ዝግጁ ኦፍላይን"
                                                            isBundledReady -> "Built-in"
                                                            appLang == "am" -> "ኦፍላይን"
                                                            else -> "Offline"
                                                        },
                                                        fontSize = 9.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        color = Color(0xFF9BE7B8),
                                                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 1.dp)
                                                    )
                                                }
                                            }
                                        }
                                    }

                                    // Offline Download / Progress / Built-in / Delete button
                                    if (isBundledReady && !isDownloadedReady) {
                                        Box(
                                            modifier = Modifier
                                                .size(48.dp)
                                                .testTag("bundled_audio_${surah.number}"),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Verified,
                                                contentDescription = "Built-in offline audio",
                                                tint = Color(0xFF7CE8A6),
                                                modifier = Modifier.size(22.dp)
                                            )
                                        }
                                    } else {
                                        IconButton(
                                            onClick = {
                                                when {
                                                    progress != null -> viewModel.cancelQuranDownload(currentReciter.id, surah.number)
                                                    isDownloadedReady -> pendingDeleteSurah = surah
                                                    else -> viewModel.downloadQuranSurah(currentReciter, surah.number)
                                                }
                                            },
                                            modifier = Modifier.testTag("download_audio_${surah.number}")
                                        ) {
                                            when {
                                                progress != null -> {
                                                    Box(contentAlignment = Alignment.Center) {
                                                        CircularProgressIndicator(
                                                            progress = { if (progress > 0) progress / 100f else 0.1f },
                                                            modifier = Modifier.size(26.dp),
                                                            color = SanctuaryPalette.GoldBright,
                                                            trackColor = SanctuaryPalette.GoldBorder,
                                                            strokeWidth = 2.5.dp
                                                        )
                                                        Text(
                                                            text = "$progress",
                                                            fontSize = 8.sp,
                                                            fontWeight = FontWeight.Bold,
                                                            color = SanctuaryPalette.GoldBright
                                                        )
                                                    }
                                                }
                                                isDownloadedReady -> Icon(
                                                    imageVector = Icons.Default.OfflinePin,
                                                    contentDescription = "Downloaded offline (tap to delete)",
                                                    tint = Color(0xFF7CE8A6),
                                                    modifier = Modifier.size(24.dp)
                                                )
                                                else -> Icon(
                                                    imageVector = Icons.Default.DownloadForOffline,
                                                    contentDescription = "Download for offline",
                                                    tint = SanctuaryPalette.Gold.copy(alpha = 0.85f),
                                                    modifier = Modifier.size(24.dp)
                                                )
                                            }
                                        }
                                    }

                                    // Play / Pause button
                                    IconButton(
                                        onClick = { viewModel.toggleQuranPlayPause(surah.number) },
                                        modifier = Modifier.testTag("play_button_${surah.number}")
                                    ) {
                                        when {
                                            isThisPlaying && isQuranLoading -> CircularProgressIndicator(
                                                modifier = Modifier.size(22.dp),
                                                color = SanctuaryPalette.GoldBright,
                                                strokeWidth = 2.dp
                                            )
                                            isThisPlaying && isQuranPlaying -> Icon(
                                                imageVector = Icons.Default.PauseCircle,
                                                contentDescription = "Pause",
                                                tint = SanctuaryPalette.GoldBright,
                                                modifier = Modifier.size(32.dp)
                                            )
                                            else -> Icon(
                                                imageVector = Icons.Default.PlayCircleOutline,
                                                contentDescription = "Play",
                                                tint = SanctuaryPalette.Gold.copy(alpha = 0.85f),
                                                modifier = Modifier.size(30.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Floating Royal Emerald & Gold Bottom Player Bar
            AnimatedVisibility(
                visible = currentPlayingSurah != null,
                enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
                exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
            ) {
                currentPlayingSurah?.let { surahNum ->
                    val playingSurah = surahsList.find { it.number == surahNum }
                    playingSurah?.let { surah ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp)
                                .testTag("bottom_media_player"),
                            shape = RoundedCornerShape(20.dp),
                            color = Color.Transparent,
                            border = BorderStroke(1.2.dp, SanctuaryPalette.GoldBorderStrong),
                            shadowElevation = 8.dp
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        Brush.linearGradient(
                                            listOf(SanctuaryPalette.SurfaceActive, SanctuaryPalette.DeepNight)
                                        )
                                    )
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(38.dp)
                                            .clip(CircleShape)
                                            .background(SanctuaryPalette.Gold),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (isQuranLoading) {
                                            CircularProgressIndicator(
                                                modifier = Modifier.size(18.dp),
                                                color = SanctuaryPalette.TextOnGold,
                                                strokeWidth = 2.dp
                                            )
                                        } else {
                                            Icon(
                                                imageVector = if (isQuranPlaying) Icons.Default.GraphicEq else Icons.Default.VolumeOff,
                                                contentDescription = null,
                                                tint = SanctuaryPalette.TextOnGold,
                                                modifier = Modifier.size(20.dp)
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.width(10.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Text(
                                                text = "${surah.number}. ${surah.nameEnglish}",
                                                color = SanctuaryPalette.TextPrimary,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 13.sp,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            if (isCurrentOffline) {
                                                Surface(
                                                    shape = RoundedCornerShape(6.dp),
                                                    color = Color(0xFF145A32)
                                                ) {
                                                    Text(
                                                        text = "OFFLINE",
                                                        fontSize = 8.sp,
                                                        fontWeight = FontWeight.Bold,
                                                        color = Color(0xFF9BE7B8),
                                                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 1.dp)
                                                    )
                                                }
                                            }
                                        }
                                        Text(
                                            text = currentReciter.name,
                                            color = SanctuaryPalette.GoldBright,
                                            fontSize = 11.sp,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }

                                    IconButton(
                                        onClick = { viewModel.playPrevSurah() },
                                        modifier = Modifier.testTag("media_prev")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.SkipPrevious,
                                            contentDescription = "Previous Surah",
                                            tint = SanctuaryPalette.GoldBright,
                                            modifier = Modifier.size(24.dp)
                                        )
                                    }
                                    IconButton(
                                        onClick = { viewModel.toggleQuranPlayPause(surah.number) },
                                        modifier = Modifier.testTag("media_play_pause")
                                    ) {
                                        Icon(
                                            imageVector = if (isQuranPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                            contentDescription = if (isQuranPlaying) "Pause" else "Play",
                                            tint = SanctuaryPalette.GoldBright,
                                            modifier = Modifier.size(28.dp)
                                        )
                                    }
                                    IconButton(
                                        onClick = { viewModel.playNextSurah() },
                                        modifier = Modifier.testTag("media_next")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.SkipNext,
                                            contentDescription = "Next Surah",
                                            tint = SanctuaryPalette.GoldBright,
                                            modifier = Modifier.size(24.dp)
                                        )
                                    }
                                    IconButton(
                                        onClick = { viewModel.stopQuranSurah() },
                                        modifier = Modifier.testTag("media_stop")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Close,
                                            contentDescription = "Stop",
                                            tint = SanctuaryPalette.TextSecondary,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }

                                if (durationMs > 0) {
                                    Slider(
                                        value = positionMs.coerceIn(0, durationMs).toFloat(),
                                        onValueChange = { viewModel.seekQuranTo(it.toInt()) },
                                        valueRange = 0f..durationMs.toFloat(),
                                        colors = SliderDefaults.colors(
                                            thumbColor = SanctuaryPalette.GoldBright,
                                            activeTrackColor = SanctuaryPalette.Gold,
                                            inactiveTrackColor = SanctuaryPalette.GoldBorder
                                        ),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(24.dp)
                                    )
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = formatDuration(positionMs),
                                            fontSize = 10.sp,
                                            fontFamily = ClockMonoFontFamily,
                                            color = SanctuaryPalette.TextSecondary
                                        )
                                        Text(
                                            text = formatDuration(durationMs),
                                            fontSize = 10.sp,
                                            fontFamily = ClockMonoFontFamily,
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

    // Confirm delete single downloaded Surah
    pendingDeleteSurah?.let { surah ->
        AlertDialog(
            onDismissRequest = { pendingDeleteSurah = null },
            containerColor = SanctuaryPalette.Surface,
            title = {
                Text(
                    text = when (appLang) {
                        "am" -> "ከኦፍላይን ይጥፋ?"
                        "ar" -> "حذف الملف المحفوظ؟"
                        else -> "Remove Offline MP3?"
                    },
                    color = SanctuaryPalette.GoldBright,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = when (appLang) {
                        "am" -> "ሱራ ${surah.nameEnglish} (${currentReciter.name}) ከስልክዎ ላይ ይሰረዛል።"
                        "ar" -> "سيتم حذف سورة ${surah.nameArabic} من الجهاز لتوفير المساحة."
                        else -> "Delete Surah ${surah.nameEnglish} (${currentReciter.name}) from offline storage?"
                    },
                    color = SanctuaryPalette.TextPrimary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.deleteQuranSurah(currentReciter.id, surah.number)
                        pendingDeleteSurah = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB71C1C))
                ) {
                    Text(
                        text = when (appLang) {
                            "am" -> "አጥፋ"
                            "ar" -> "حذف"
                            else -> "Delete"
                        },
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingDeleteSurah = null }) {
                    Text(
                        text = when (appLang) {
                            "am" -> "ሰርዝ"
                            "ar" -> "إلغاء"
                            else -> "Cancel"
                        },
                        color = SanctuaryPalette.TextSecondary
                    )
                }
            }
        )
    }

    // Confirm clear all for current reciter
    if (showClearAllConfirm) {
        AlertDialog(
            onDismissRequest = { showClearAllConfirm = false },
            containerColor = SanctuaryPalette.Surface,
            title = {
                Text(
                    text = when (appLang) {
                        "am" -> "ሁሉም የ${currentReciter.name} MP3 ይጥፋ?"
                        "ar" -> "مسح كل تنزيلات ${currentReciter.arabicName}؟"
                        else -> "Clear All ${currentReciter.name} Audio?"
                    },
                    color = SanctuaryPalette.GoldBright,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = QuranAudioCacheManager.formatBytes(reciterStorageBytes),
                    color = SanctuaryPalette.TextPrimary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.deleteAllReciterAudio(currentReciter.id)
                        showClearAllConfirm = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB71C1C))
                ) {
                    Text(
                        text = when (appLang) {
                            "am" -> "ሁሉንም አጥፋ"
                            "ar" -> "مسح الكل"
                            else -> "Clear All"
                        },
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearAllConfirm = false }) {
                    Text(
                        text = when (appLang) {
                            "am" -> "ሰርዝ"
                            "ar" -> "إلغاء"
                            else -> "Cancel"
                        },
                        color = SanctuaryPalette.TextSecondary
                    )
                }
            }
        )
    }
}

private fun formatDuration(ms: Int): String {
    val totalSec = (ms / 1000).coerceAtLeast(0)
    val h = totalSec / 3600
    val m = (totalSec % 3600) / 60
    val s = totalSec % 60
    return if (h > 0) String.format("%d:%02d:%02d", h, m, s)
    else String.format("%02d:%02d", m, s)
}
