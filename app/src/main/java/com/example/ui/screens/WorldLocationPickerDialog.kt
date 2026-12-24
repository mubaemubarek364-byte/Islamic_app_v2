package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.WorldLocation
import com.example.data.WorldLocations
import com.example.data.WorldRegion
import com.example.ui.theme.SanctuaryPalette
import kotlinx.coroutines.launch

@Composable
fun WorldLocationPickerDialog(
    appLang: String,
    currentLocationName: String,
    onSelect: (WorldLocation) -> Unit,
    onDismiss: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedRegion by remember { mutableStateOf(WorldRegion.ALL) }
    var onlineResults by remember { mutableStateOf<List<WorldLocation>>(emptyList()) }
    var isSearchingOnline by remember { mutableStateOf(false) }
    var onlineStatusMessage by remember { mutableStateOf<String?>(null) }

    val coroutineScope = rememberCoroutineScope()

    val filteredCities by remember(searchQuery, selectedRegion) {
        derivedStateOf {
            val q = searchQuery.trim().lowercase()
            WorldLocations.cities.filter { loc ->
                val matchesRegion = selectedRegion == WorldRegion.ALL || loc.region == selectedRegion
                val matchesQuery = q.isEmpty() ||
                    loc.city.lowercase().contains(q) ||
                    loc.country.lowercase().contains(q) ||
                    loc.displayName.lowercase().contains(q)
                matchesRegion && matchesQuery
            }
        }
    }

    val displayedCities by remember(filteredCities, onlineResults, searchQuery) {
        derivedStateOf {
            if (searchQuery.trim().length >= 2 && onlineResults.isNotEmpty()) {
                val existing = filteredCities.map { it.displayName.lowercase() }.toSet()
                filteredCities + onlineResults.filterNot { it.displayName.lowercase() in existing }
            } else {
                filteredCities
            }
        }
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.94f)
                .fillMaxHeight(0.86f)
                .testTag("world_location_picker_dialog"),
            shape = RoundedCornerShape(24.dp),
            color = SanctuaryPalette.Surface,
            border = BorderStroke(1.2.dp, SanctuaryPalette.GoldBorderStrong)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Public,
                            contentDescription = null,
                            tint = SanctuaryPalette.GoldBright,
                            modifier = Modifier.size(24.dp)
                        )
                        Column {
                            Text(
                                text = when (appLang) {
                                    "am" -> "የዓለም ከተሞች እና አገሮች"
                                    "ar" -> "مدن ودول العالم"
                                    else -> "World Cities & Countries"
                                },
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = SanctuaryPalette.GoldBright,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = when (appLang) {
                                    "am" -> "ከተማ ሲመርጡ ሰዓትና የሶላት አሰጋገድ አውቶ ይቀየራል"
                                    "ar" -> "يتم تحديث الوقت وطريقة الحساب تلقائياً"
                                    else -> "Auto-updates timezone & prayer method"
                                },
                                fontSize = 11.sp,
                                color = SanctuaryPalette.TextSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("world_location_close_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Close",
                            tint = SanctuaryPalette.TextPrimary
                        )
                    }
                }

                // Search bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = {
                        searchQuery = it
                        onlineStatusMessage = null
                        if (it.trim().length < 2) {
                            onlineResults = emptyList()
                        }
                    },
                    placeholder = {
                        Text(
                            text = when (appLang) {
                                "am" -> "ፈልግ (ምሳሌ፡ Dubai, China, Addis...)"
                                "ar" -> "ابحث عن مدينة أو دولة..."
                                else -> "Search city or country (Dubai, China, Addis...)"
                            },
                            fontSize = 13.sp,
                            color = SanctuaryPalette.TextSecondary
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = null,
                            tint = SanctuaryPalette.GoldBright
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = {
                                searchQuery = ""
                                onlineResults = emptyList()
                                onlineStatusMessage = null
                            }) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Clear search",
                                    tint = SanctuaryPalette.TextSecondary
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = SanctuaryPalette.TextPrimary,
                        unfocusedTextColor = SanctuaryPalette.TextPrimary,
                        focusedBorderColor = SanctuaryPalette.Gold,
                        unfocusedBorderColor = SanctuaryPalette.GoldBorder,
                        focusedContainerColor = SanctuaryPalette.DeepNight,
                        unfocusedContainerColor = SanctuaryPalette.DeepNight,
                        cursorColor = SanctuaryPalette.GoldBright
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("world_location_search_input")
                )

                // Region Filter Chips
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    WorldRegion.entries.forEach { region ->
                        val isSelected = selectedRegion == region
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedRegion = region },
                            label = {
                                Text(
                                    text = region.label(appLang),
                                    fontSize = 12.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = SanctuaryPalette.Gold,
                                selectedLabelColor = SanctuaryPalette.TextOnGold,
                                containerColor = SanctuaryPalette.DeepNight,
                                labelColor = SanctuaryPalette.TextPrimary
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = isSelected,
                                borderColor = SanctuaryPalette.GoldBorder,
                                selectedBorderColor = SanctuaryPalette.Gold
                            ),
                            modifier = Modifier.heightIn(min = 48.dp)
                        )
                    }
                }

                // Online Search Button when query is typed
                if (searchQuery.trim().length >= 2) {
                    OutlinedButton(
                        onClick = {
                            if (!isSearchingOnline) {
                                isSearchingOnline = true
                                onlineStatusMessage = null
                                coroutineScope.launch {
                                    val found = WorldLocations.searchCitiesOnline(searchQuery)
                                    onlineResults = found
                                    isSearchingOnline = false
                                    onlineStatusMessage = if (found.isEmpty()) {
                                        when (appLang) {
                                            "am" -> "በኦንላይን አልተገኘም (ኢንተርኔት ወይም ስም ያረጋግጡ)"
                                            "ar" -> "لم يتم العثور على نتائج عبر الإنترنت"
                                            else -> "No online matches found. Check spelling or connection."
                                        }
                                    } else {
                                        when (appLang) {
                                            "am" -> "${found.size} ከተሞች ከኦንላይን ተገኝተዋል"
                                            "ar" -> "تم العثور على ${found.size} مدينة عبر الإنترنت"
                                            else -> "Found ${found.size} online worldwide matches"
                                        }
                                    }
                                }
                            }
                        },
                        border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = SanctuaryPalette.GoldBright),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .testTag("world_location_online_search_button")
                    ) {
                        if (isSearchingOnline) {
                            CircularProgressIndicator(
                                color = SanctuaryPalette.GoldBright,
                                strokeWidth = 2.dp,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                        } else {
                            Icon(
                                imageVector = Icons.Default.Public,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                        }
                        Text(
                            text = when (appLang) {
                                "am" -> "በዓለም ዙሪያ ኦንላይን ፈልግ፡ \"${searchQuery.trim()}\""
                                "ar" -> "بحث عالمي عبر الإنترنت: \"${searchQuery.trim()}\""
                                else -> "Search Online Worldwide: \"${searchQuery.trim()}\""
                            },
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                onlineStatusMessage?.let { msg ->
                    Text(
                        text = msg,
                        fontSize = 11.sp,
                        color = SanctuaryPalette.GoldSoft,
                        modifier = Modifier.padding(horizontal = 4.dp)
                    )
                }

                // Count summary
                Text(
                    text = when (appLang) {
                        "am" -> "${displayedCities.size} ከተሞች (ኢትዮጵያ፣ አረብ፣ ቻይና እና ዓለም)"
                        "ar" -> "${displayedCities.size} مدينة حول العالم"
                        else -> "${displayedCities.size} cities available"
                    },
                    fontSize = 11.sp,
                    color = SanctuaryPalette.TextSecondary,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )

                // List of worldwide cities
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(SanctuaryPalette.DeepNight),
                    contentPadding = PaddingValues(vertical = 4.dp)
                ) {
                    if (displayedCities.isEmpty()) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(28.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = when (appLang) {
                                        "am" -> "ከተማ አልተገኘም። ከላይ 'ኦንላይን ፈልግ' የሚለውን ይጫኑ።"
                                        "ar" -> "لا توجد نتائج محلية. جرب البحث عبر الإنترنت أعلاه."
                                        else -> "No built-in city matched. Tap 'Search Online Worldwide' above."
                                    },
                                    color = SanctuaryPalette.TextSecondary,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    } else {
                        items(
                            items = displayedCities,
                            key = { "${it.city}_${it.country}_${it.latitude}_${it.longitude}" }
                        ) { loc ->
                            val isCurrent = currentLocationName.equals(loc.displayName, ignoreCase = true) ||
                                currentLocationName.equals(loc.city, ignoreCase = true)
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        if (isCurrent) SanctuaryPalette.SurfaceActive else SanctuaryPalette.DeepNight
                                    )
                                    .clickable { onSelect(loc) }
                                    .heightIn(min = 56.dp)
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Icon(
                                        imageVector = if (loc.isOnlineResult) Icons.Default.Public else Icons.Default.LocationOn,
                                        contentDescription = null,
                                        tint = if (isCurrent) SanctuaryPalette.GoldBright else SanctuaryPalette.Gold.copy(alpha = 0.7f),
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = loc.city,
                                            fontSize = 14.sp,
                                            fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.SemiBold,
                                            color = if (isCurrent) SanctuaryPalette.GoldBright else SanctuaryPalette.TextPrimary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = loc.country + if (loc.isOnlineResult) " • Online" else "",
                                            fontSize = 11.sp,
                                            color = SanctuaryPalette.TextSecondary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (isCurrent) SanctuaryPalette.Gold else SanctuaryPalette.Surface,
                                    border = BorderStroke(
                                        0.8.dp,
                                        if (isCurrent) SanctuaryPalette.Gold else SanctuaryPalette.GoldBorder
                                    )
                                ) {
                                    Text(
                                        text = "${WorldLocations.formatUtcOffset(loc.timezoneOffset)} • ${loc.recommendedMethod.name}",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        fontFamily = FontFamily.Monospace,
                                        color = if (isCurrent) SanctuaryPalette.TextOnGold else SanctuaryPalette.GoldSoft,
                                        maxLines = 1,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            HorizontalDivider(color = SanctuaryPalette.Hairline)
                        }
                    }
                }
            }
        }
    }
}
