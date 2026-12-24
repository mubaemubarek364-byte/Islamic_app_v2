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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.Reciter
import com.example.data.SurahMetadataList
import com.example.ui.IslamicViewModel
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

    var searchQuery by remember { mutableStateOf("") }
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
                        .padding(horizontal = 16.dp, vertical = 12.dp)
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

                // Reciters Section
                Text(
                    text = IslamicTranslations.get("reciter", appLang),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    color = SanctuaryPalette.GoldBright,
                    modifier = Modifier.padding(start = 20.dp, bottom = 10.dp)
                )

                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 14.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(Reciter.defaultReciters) { reciter ->
                        val isSelected = currentReciter.id == reciter.id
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
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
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
                                        fontSize = 16.sp
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = reciter.name,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (isSelected) SanctuaryPalette.GoldBright else SanctuaryPalette.TextPrimary,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = reciter.arabicName,
                                    fontSize = 12.sp,
                                    color = SanctuaryPalette.TextSecondary,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    fontFamily = QuranArabicFontFamily
                                )
                            }
                        }
                    }
                }

                // Surahs List
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentPadding = PaddingValues(
                        start = 16.dp,
                        end = 16.dp,
                        top = 4.dp,
                        bottom = if (currentPlayingSurah != null) 114.dp else 24.dp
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
                                        imageVector = Icons.Default.MusicOff,
                                        contentDescription = null,
                                        tint = SanctuaryPalette.Gold.copy(alpha = 0.6f),
                                        modifier = Modifier.size(44.dp)
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = when (appLang) {
                                            "am" -> "ምንም ሱራ አልተገኘም"
                                            "ar" -> "لم يتم العثور على سورة"
                                            else -> "No matching Surah found"
                                        },
                                        color = SanctuaryPalette.TextSecondary,
                                        fontSize = 14.sp
                                    )
                                }
                            }
                        }
                    } else {
                        items(filteredSurahs, key = { it.number }) { surah ->
                            val isThisPlaying = currentPlayingSurah == surah.number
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
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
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

                                    Spacer(modifier = Modifier.width(12.dp))

                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(
                                                text = surah.nameEnglish,
                                                fontSize = 15.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = SanctuaryPalette.TextPrimary,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = surah.nameArabic,
                                                fontSize = 16.sp,
                                                color = SanctuaryPalette.GoldBright,
                                                fontWeight = FontWeight.Bold,
                                                fontFamily = QuranArabicFontFamily
                                            )
                                        }
                                        val versesLabel = when (appLang) {
                                            "am" -> "${surah.nameAmharic} • ${surah.verseCount} አያቶች"
                                            "ar" -> "${surah.verseCount} آية"
                                            else -> "${surah.nameAmharic} • ${surah.verseCount} verses"
                                        }
                                        Text(
                                            text = versesLabel,
                                            fontSize = 12.sp,
                                            color = SanctuaryPalette.TextSecondary
                                        )
                                    }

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
                                                modifier = Modifier.size(34.dp)
                                            )
                                            else -> Icon(
                                                imageVector = Icons.Default.PlayCircleOutline,
                                                contentDescription = "Play",
                                                tint = SanctuaryPalette.Gold.copy(alpha = 0.85f),
                                                modifier = Modifier.size(32.dp)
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
                                .padding(horizontal = 16.dp, vertical = 12.dp)
                                .testTag("bottom_media_player"),
                            shape = RoundedCornerShape(20.dp),
                            color = Color.Transparent,
                            border = BorderStroke(1.2.dp, SanctuaryPalette.GoldBorderStrong),
                            shadowElevation = 8.dp
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        Brush.linearGradient(
                                            listOf(SanctuaryPalette.SurfaceActive, SanctuaryPalette.DeepNight)
                                        )
                                    )
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(42.dp)
                                        .clip(CircleShape)
                                        .background(SanctuaryPalette.Gold),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (isQuranLoading) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(20.dp),
                                            color = SanctuaryPalette.TextOnGold,
                                            strokeWidth = 2.dp
                                        )
                                    } else {
                                        Icon(
                                            imageVector = if (isQuranPlaying) Icons.Default.GraphicEq else Icons.Default.VolumeOff,
                                            contentDescription = null,
                                            tint = SanctuaryPalette.TextOnGold,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${surah.number}. ${surah.nameEnglish} (${surah.nameArabic})",
                                        color = SanctuaryPalette.TextPrimary,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = currentReciter.name,
                                        color = SanctuaryPalette.GoldBright,
                                        fontSize = 12.sp,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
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
                                    onClick = { viewModel.stopQuranSurah() },
                                    modifier = Modifier.testTag("media_stop")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Stop",
                                        tint = SanctuaryPalette.TextSecondary,
                                        modifier = Modifier.size(22.dp)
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
