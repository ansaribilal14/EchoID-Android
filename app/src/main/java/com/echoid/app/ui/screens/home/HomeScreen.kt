package com.echoid.app.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.echoid.app.ui.components.*
import com.echoid.app.ui.navigation.Screen
import com.echoid.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = uiState.greeting,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "What are you listening to?",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { navController.navigate(Screen.Search.route) }) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                    IconButton(onClick = { navController.navigate(Screen.Notifications.route) }) {
                        BadgedBox(badge = { Badge { Text("3") } }) {
                            Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { padding ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = EchoIDPrimary)
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(bottom = 80.dp) // space for mini player
            ) {
                // AI Daily Insight
                item {
                    AiSummaryCard(
                        summary = uiState.dailyInsight.moodDescription,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }

                // Listening Streak
                item {
                    ListeningStreakCard(
                        streakDays = uiState.dailyInsight.streakDays,
                        longestStreak = 21
                    )
                }

                // Continue Listening
                item { SectionHeader("Continue Listening") }
                items(uiState.continueListening) { song ->
                    SongCard(
                        song = song,
                        onLike = { /* toggle like */ },
                        onClick = { /* navigate to song detail */ }
                    )
                }

                // Recently Played horizontal scroll
                item { SectionHeader("Recently Played") }
                item {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp)
                    ) {
                        items(uiState.recentlyPlayed) { song ->
                            AlbumCard(
                                title = song.title,
                                artistName = song.artistName,
                                artworkUrl = song.albumArtUrl
                            )
                        }
                    }
                }

                // Quick Stats
                item {
                    Spacer(modifier = Modifier.height(8.dp))
                    StatsRow(
                        items = listOf(
                            StatsCardData(
                                "Today", "${uiState.dailyInsight.totalScrobbles}",
                                Icons.Default.MusicNote, EchoIDPrimary,
                                "scrobbles"
                            ),
                            StatsCardData(
                                "Minutes", "${uiState.dailyInsight.totalMinutes}",
                                Icons.Default.Schedule, EchoIDSecondary,
                                "listened today"
                            ),
                            StatsCardData(
                                "Discovered", "${uiState.dailyInsight.newDiscoveries}",
                                Icons.Default.Favorite, EchoIDAccent,
                                "new artists"
                            )
                        )
                    )
                }

                // New Releases
                item { SectionHeader("New Releases", onSeeAll = { /* navigate */ }) }
                item {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp)
                    ) {
                        items(uiState.newReleases) { album ->
                            AlbumCard(
                                title = album.title,
                                artistName = album.artistName,
                                artworkUrl = album.artworkUrl,
                                onClick = { /* navigate */ }
                            )
                        }
                    }
                }

                // Recommendations
                item { SectionHeader("Recommended For You", onSeeAll = { /* navigate */ }) }
                items(uiState.recommendations) { song ->
                    SongCard(
                        song = song,
                        onLike = { /* toggle like */ },
                        onClick = { /* navigate */ }
                    )
                }

                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}