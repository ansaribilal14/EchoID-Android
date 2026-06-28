package com.echoid.app.ui.screens.stats

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.echoid.app.ui.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatsScreen(
    navController: NavController,
    viewModel: StatsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val periods = listOf("day", "week", "month", "year", "lifetime")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Stats", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(bottom = 80.dp)
            ) {
                // Period selector
                item {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        items(periods) { period ->
                            FilterChip(
                                selected = uiState.selectedPeriod == period,
                                onClick = { viewModel.selectPeriod(period) },
                                label = { Text(period.replaceFirstChar { it.uppercase() }) },
                                shape = RoundedCornerShape(20.dp)
                            )
                        }
                    }
                }

                // Overview stats
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    StatsRow(items = listOf(
                        StatsCardData("Total Scrobbles", "${uiState.totalScrobbles}", Icons.Default.MusicNote, com.echoid.app.ui.theme.EchoIDPrimary),
                        StatsCardData("Listening Hours", "${"%.0f".format(uiState.totalHours)}", Icons.Default.Schedule, com.echoid.app.ui.theme.EchoIDSecondary),
                        StatsCardData("Artists", "${uiState.uniqueArtists}", Icons.Default.People, com.echoid.app.ui.theme.EchoIDAccent)
                    ))
                }

                item { Spacer(modifier = Modifier.height(8.dp)) }
                item {
                StatsRow(items = listOf(
                    StatsCardData("Songs", "${uiState.uniqueSongs}", Icons.Default.LibraryMusic, com.echoid.app.ui.theme.GenreIndie),
                    StatsCardData("Genres", "${uiState.topGenres.size}", Icons.Default.Category, com.echoid.app.ui.theme.GenreElectronic)
                ))
                }

                // Listening Heatmap placeholder
                item { SectionHeader("Listening Heatmap") }
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                    ) {
                        // Heatmap grid visualization
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("2026", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Spacer(modifier = Modifier.height(8.dp))
                            // Simplified heatmap grid (7 rows x 52 columns)
                            val weeks = 52
                            Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                for (week in 0 until weeks) {
                                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                        for (day in 0 until 7) {
                                            val index = week * 7 + day
                                            val intensity = if (index < uiState.heatmapData.size) {
                                                (uiState.heatmapData[index].count / 20f).coerceIn(0f, 1f)
                                            } else 0f
                                            Box(
                                                modifier = Modifier
                                                    .size(10.dp)
                                                    .clip(RoundedCornerShape(2.dp))
                                                    .background(
                                                        when {
                                                            intensity == 0f -> MaterialTheme.colorScheme.surfaceContainerHigh
                                                            intensity < 0.25f -> com.echoid.app.ui.theme.EchoIDPrimary.copy(alpha = 0.25f)
                                                            intensity < 0.5f -> com.echoid.app.ui.theme.EchoIDPrimary.copy(alpha = 0.5f)
                                                            intensity < 0.75f -> com.echoid.app.ui.theme.EchoIDPrimary.copy(alpha = 0.75f)
                                                            else -> com.echoid.app.ui.theme.EchoIDPrimary
                                                        }
                                                    )
                                            )
                                        }
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("Less", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Spacer(modifier = Modifier.width(4.dp))
                                Box(modifier = Modifier.size(10.dp).clip(RoundedCornerShape(2.dp)).background(MaterialTheme.colorScheme.surfaceContainerHigh))
                                Spacer(modifier = Modifier.width(2.dp))
                                Box(modifier = Modifier.size(10.dp).clip(RoundedCornerShape(2.dp)).background(com.echoid.app.ui.theme.EchoIDPrimary.copy(alpha = 0.25f)))
                                Spacer(modifier = Modifier.width(2.dp))
                                Box(modifier = Modifier.size(10.dp).clip(RoundedCornerShape(2.dp)).background(com.echoid.app.ui.theme.EchoIDPrimary.copy(alpha = 0.5f)))
                                Spacer(modifier = Modifier.width(2.dp))
                                Box(modifier = Modifier.size(10.dp).clip(RoundedCornerShape(2.dp)).background(com.echoid.app.ui.theme.EchoIDPrimary.copy(alpha = 0.75f)))
                                Spacer(modifier = Modifier.width(2.dp))
                                Box(modifier = Modifier.size(10.dp).clip(RoundedCornerShape(2.dp)).background(com.echoid.app.ui.theme.EchoIDPrimary))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("More", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }

                // Genre Distribution
                item { SectionHeader("Genre Distribution") }
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            uiState.topGenres.forEach { genre ->
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = genre.genre,
                                        style = MaterialTheme.typography.bodyMedium,
                                        modifier = Modifier.width(100.dp)
                                    )
                                    LinearProgressIndicator(
                                        progress = { genre.percentage },
                                        modifier = Modifier.weight(1f).height(8.dp).clip(RoundedCornerShape(4.dp)),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "${(genre.percentage * 100).toInt()}%",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.width(40.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                // Top Songs
                item { SectionHeader("Top Songs") }
                items(uiState.topSongs) { song ->
                    SongCard(
                        song = song,
                        showRank = true,
                        rank = uiState.topSongs.indexOf(song) + 1
                    )
                }

                // Top Artists
                item { SectionHeader("Top Artists") }
                item {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp)
                    ) {
                        items(uiState.topArtists) { artist ->
                            ArtistCard(artist = artist, showFollowers = true)
                        }
                    }
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}