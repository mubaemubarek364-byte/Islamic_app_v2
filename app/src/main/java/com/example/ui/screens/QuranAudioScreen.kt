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
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
            surahsList.filter {
                it.nameEnglish.contains(searchQuery, ignoreCase = true) ||
                it.nameAmharic.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = IslamicTranslations.get("quran_audio", appLang))
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("back_button")
                    ) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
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
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFFFAF6EE))
                .padding(padding)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Search Bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                        .testTag("quran_search_bar"),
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

                // Reciters Section Header
                Text(
                    text = IslamicTranslations.get("reciter", appLang),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF0F5A44),
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp, bottom = 6.dp)
                )

                // Horizontally Scrollable Reciters Selector
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(Reciter.defaultReciters) { reciter ->
                        val isSelected = currentReciter.id == reciter.id
                        val borderCol = if (isSelected) Color(0xFFFFCC00) else Color.LightGray.copy(alpha = 0.5f)
                        val bgCol = if (isSelected) Color(0xFF0F5A44) else Color.White
                        val textCol = if (isSelected) Color.White else Color.Black
                        val subTextCol = if (isSelected) Color(0xFFFFCC00) else Color.Gray

                        Card(
                            modifier = Modifier
                                .width(145.dp)
                                .clickable { viewModel.setReciter(reciter) }
                                .testTag("reciter_${reciter.id}"),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.5.dp, borderCol),
                            colors = CardDefaults.cardColors(containerColor = bgCol),
                            elevation = CardDefaults.cardElevation(defaultElevation = if (isSelected) 4.dp else 1.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 8.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                // Rounded Initial Badge mimicking photo
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(if (isSelected) Color(0xFFFFCC00) else Color(0xFFE6F4EA)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = reciter.name.first().toString(),
                                        color = if (isSelected) Color(0xFF0F5A44) else Color(0xFF0F5A44),
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 16.sp
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = reciter.name,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = textCol,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = reciter.arabicName,
                                    fontSize = 11.sp,
                                    color = subTextCol,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    fontFamily = FontFamily.Serif
                                )
                            }
                        }
                    }
                }

                Divider(color = Color.LightGray.copy(alpha = 0.5f))

                // List of Surahs for Playback
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 100.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filteredSurahs) { surah ->
                        val isThisPlaying = currentPlayingSurah == surah.number
                        val cardBg = if (isThisPlaying) Color(0xFFE8F5E9) else Color.White
                        val cardBorder = if (isThisPlaying) BorderStroke(1.5.dp, Color(0xFF0F5A44)) else null

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("surah_audio_item_${surah.number}"),
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = cardBg),
                            border = cardBorder,
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    // Number Circle
                                    Box(
                                        modifier = Modifier
                                            .size(32.dp)
                                            .clip(CircleShape)
                                            .background(Color(0xFFE6F4EA)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = surah.number.toString(),
                                            color = Color(0xFF0F5A44),
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp
                                        )
                                    }

                                    Spacer(modifier = Modifier.width(14.dp))

                                    Column {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Text(
                                                text = surah.nameEnglish,
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.Bold,
                                                color = Color.Black
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = surah.nameArabic,
                                                fontSize = 14.sp,
                                                color = Color(0xFF0F5A44),
                                                fontWeight = FontWeight.Bold,
                                                fontFamily = FontFamily.Serif
                                            )
                                        }
                                        Text(
                                            text = "${surah.nameAmharic} • ${surah.verseCount} Verses",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color.Gray
                                        )
                                    }
                                }

                                // Interactive Play/Pause Trigger
                                IconButton(
                                    onClick = { viewModel.toggleQuranPlayPause(surah.number) },
                                    modifier = Modifier
                                        .size(44.dp)
                                        .testTag("play_button_${surah.number}")
                                ) {
                                    if (isThisPlaying) {
                                        if (isQuranLoading) {
                                            CircularProgressIndicator(
                                                modifier = Modifier.size(24.dp),
                                                color = Color(0xFF0F5A44),
                                                strokeWidth = 2.dp
                                            )
                                        } else if (isQuranPlaying) {
                                            Icon(
                                                imageVector = Icons.Default.PauseCircle,
                                                contentDescription = "Pause",
                                                tint = Color(0xFF0F5A44),
                                                modifier = Modifier.size(36.dp)
                                            )
                                        } else {
                                            Icon(
                                                imageVector = Icons.Default.PlayCircle,
                                                contentDescription = "Play",
                                                tint = Color(0xFF0F5A44),
                                                modifier = Modifier.size(36.dp)
                                            )
                                        }
                                    } else {
                                        Icon(
                                            imageVector = Icons.Default.PlayCircleOutline,
                                            contentDescription = "Play",
                                            tint = Color.Gray,
                                            modifier = Modifier.size(32.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Floating Bottom Media Player Bar
            AnimatedVisibility(
                visible = currentPlayingSurah != null,
                enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
                exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
                modifier = Modifier.align(Alignment.BottomCenter)
            ) {
                currentPlayingSurah?.let { surahNum ->
                    val playingSurahMeta = surahsList.find { it.number == surahNum }
                    playingSurahMeta?.let { surah ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                                .border(1.5.dp, Color(0xFFFFCC00), RoundedCornerShape(16.dp))
                                .testTag("bottom_media_player"),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF0A2219)), // High contrast deep green
                            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    // Animated audio graphic / loading indicator
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(CircleShape)
                                            .background(Color(0xFF143B2B)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (isQuranLoading) {
                                            CircularProgressIndicator(
                                                modifier = Modifier.size(20.dp),
                                                color = Color(0xFFFFCC00),
                                                strokeWidth = 2.dp
                                            )
                                        } else {
                                            Icon(
                                                imageVector = if (isQuranPlaying) Icons.Default.VolumeUp else Icons.Default.VolumeMute,
                                                contentDescription = null,
                                                tint = Color(0xFFFFCC00)
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.width(12.dp))

                                    Column {
                                        Text(
                                            text = "${surah.number}. ${surah.nameEnglish} (${surah.nameArabic})",
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = "${IslamicTranslations.get("reciter", appLang)}: ${currentReciter.name}",
                                            color = Color(0xFFFFCC00),
                                            fontSize = 12.sp,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }

                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    // Play / Pause Button
                                    IconButton(
                                        onClick = { viewModel.toggleQuranPlayPause(surah.number) },
                                        modifier = Modifier.testTag("media_play_pause")
                                    ) {
                                        Icon(
                                            imageVector = if (isQuranPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                            contentDescription = if (isQuranPlaying) "Pause" else "Play",
                                            tint = Color.White,
                                            modifier = Modifier.size(28.dp)
                                        )
                                    }

                                    // Stop Button
                                    IconButton(
                                        onClick = { viewModel.stopQuranSurah() },
                                        modifier = Modifier.testTag("media_stop")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Stop,
                                            contentDescription = "Stop",
                                            tint = Color.Red,
                                            modifier = Modifier.size(28.dp)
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
