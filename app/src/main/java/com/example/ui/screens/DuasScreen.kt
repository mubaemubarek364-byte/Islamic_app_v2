package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.IslamicData
import com.example.ui.IslamicViewModel
import com.example.ui.theme.QuranArabicFontFamily
import com.example.ui.theme.SanctuaryBackdrop
import com.example.ui.theme.SanctuaryPalette
import com.example.ui.translation.IslamicTranslations

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DuasScreen(
    viewModel: IslamicViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val appLang by viewModel.appLanguage.collectAsState()
    val duas = remember { IslamicData.duas }
    val categories = remember(duas) {
        listOf("All") + duas.map { it.category }.distinct()
    }

    var selectedCategory by remember { mutableStateOf("All") }
    var expandedDuaId by remember { mutableStateOf<Int?>(null) }

    val filteredDuas = remember(selectedCategory, duas) {
        if (selectedCategory == "All") duas else duas.filter { it.category == selectedCategory }
    }

    Scaffold(
        containerColor = SanctuaryPalette.DeepNight,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = IslamicTranslations.get("duas", appLang),
                        fontWeight = FontWeight.Bold,
                        fontSize = 19.sp
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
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
                // Burnished Gold Category Filter Chips
                if (categories.size > 2) {
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(categories) { category ->
                            val selected = selectedCategory == category
                            FilterChip(
                                selected = selected,
                                onClick = { selectedCategory = category },
                                label = {
                                    Text(
                                        text = if (category == "All") {
                                            when (appLang) {
                                                "am" -> "ሁሉም"
                                                "ar" -> "الكل"
                                                else -> "All"
                                            }
                                        } else category,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                        fontSize = 13.sp
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = SanctuaryPalette.Gold,
                                    selectedLabelColor = SanctuaryPalette.TextOnGold,
                                    containerColor = SanctuaryPalette.Surface,
                                    labelColor = SanctuaryPalette.TextPrimary
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selected,
                                    borderColor = SanctuaryPalette.GoldBorder,
                                    selectedBorderColor = SanctuaryPalette.GoldBright
                                ),
                                shape = RoundedCornerShape(20.dp)
                            )
                        }
                    }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredDuas, key = { it.id }) { dua ->
                        val isExpanded = expandedDuaId == dua.id

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(18.dp))
                                .clickable { expandedDuaId = if (isExpanded) null else dua.id },
                            shape = RoundedCornerShape(18.dp),
                            color = if (isExpanded) SanctuaryPalette.SurfaceElevated else SanctuaryPalette.Surface,
                            border = BorderStroke(
                                width = if (isExpanded) 1.4.dp else 1.dp,
                                color = if (isExpanded) SanctuaryPalette.GoldBorderStrong else SanctuaryPalette.GoldBorder
                            )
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
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = if (appLang == "am") dua.titleAmharic else dua.titleEnglish,
                                            fontSize = 15.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = SanctuaryPalette.TextPrimary
                                        )
                                        Spacer(modifier = Modifier.height(3.dp))
                                        Text(
                                            text = dua.category,
                                            fontSize = 11.sp,
                                            color = SanctuaryPalette.GoldBright,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Icon(
                                        imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                        contentDescription = if (isExpanded) "Collapse" else "Expand",
                                        tint = SanctuaryPalette.GoldBright
                                    )
                                }

                                Spacer(modifier = Modifier.height(14.dp))

                                // Luminous Arabic Supplication
                                Text(
                                    text = dua.textArabic,
                                    fontSize = 27.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SanctuaryPalette.GoldSoft,
                                    fontFamily = QuranArabicFontFamily,
                                    textAlign = TextAlign.Right,
                                    lineHeight = 44.sp,
                                    modifier = Modifier.fillMaxWidth()
                                )

                                AnimatedVisibility(
                                    visible = isExpanded,
                                    enter = expandVertically() + fadeIn(),
                                    exit = shrinkVertically() + fadeOut()
                                ) {
                                    Column(modifier = Modifier.fillMaxWidth()) {
                                        Spacer(modifier = Modifier.height(14.dp))
                                        HorizontalDivider(color = SanctuaryPalette.Hairline)
                                        Spacer(modifier = Modifier.height(12.dp))

                                        Text(
                                            text = "አማርኛ ትርጉም",
                                            fontSize = 11.sp,
                                            color = SanctuaryPalette.GoldBright,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = dua.textAmharic,
                                            fontSize = 14.5.sp,
                                            lineHeight = 23.sp,
                                            color = SanctuaryPalette.TextPrimary
                                        )

                                        Spacer(modifier = Modifier.height(12.dp))

                                        Text(
                                            text = "English Translation",
                                            fontSize = 11.sp,
                                            color = SanctuaryPalette.TextSecondary,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = dua.textEnglish,
                                            fontSize = 14.sp,
                                            lineHeight = 22.sp,
                                            color = SanctuaryPalette.TextSecondary
                                        )

                                        Spacer(modifier = Modifier.height(14.dp))

                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clip(RoundedCornerShape(12.dp))
                                                .background(SanctuaryPalette.GoldSubtleBg)
                                                .padding(12.dp),
                                            verticalAlignment = Alignment.Top
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Info,
                                                contentDescription = "Benefit",
                                                tint = SanctuaryPalette.GoldBright,
                                                modifier = Modifier.size(18.dp)
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Column {
                                                Text(
                                                    text = IslamicTranslations.get("benefits", appLang),
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = SanctuaryPalette.GoldBright
                                                )
                                                Spacer(modifier = Modifier.height(2.dp))
                                                Text(
                                                    text = if (appLang == "am") dua.benefitAmharic else dua.benefitEnglish,
                                                    fontSize = 12.sp,
                                                    color = SanctuaryPalette.TextPrimary,
                                                    lineHeight = 18.sp
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    item { Spacer(modifier = Modifier.height(16.dp)) }
                }
            }
        }
    }
}
