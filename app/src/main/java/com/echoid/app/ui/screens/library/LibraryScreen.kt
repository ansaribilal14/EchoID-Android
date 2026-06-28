package com.echoid.app.ui.screens.library

import androidx.compose.foundation.clickable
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.echoid.app.ui.components.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(
    navController: NavController,
    viewModel: LibraryViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val tabs = LibraryTab.entries

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Library", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                },
                actions = {
                    IconButton(onClick = { /* sort options */ }) { Icon(Icons.Default.Sort, contentDescription = "Sort") }
                    IconButton(onClick = { /* create playlist */ }) { Icon(Icons.Default.Add, contentDescription = "Add") }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        } else {
            Column(modifier = Modifier.fillMaxSize().padding(padding).padding(bottom = 80.dp)) {
                // Tab row
                ScrollableTabRow(
                    selectedTabIndex = tabs.indexOf(uiState.selectedTab),
                    containerColor = MaterialTheme.colorScheme.background,
                    contentColor = MaterialTheme.colorScheme.primary,
                    edgePadding = 16.dp,
                    divider = {}
                ) {
                    tabs.forEach { tab ->
                        Tab(
                            selected = uiState.selectedTab == tab,
                            onClick = { viewModel.selectTab(tab) },
                            text = { Text(tab.label, fontWeight = if (uiState.selectedTab == tab) FontWeight.SemiBold else FontWeight.Normal) }
                        )
                    }
                }

                // Content based on selected tab
                when (uiState.selectedTab) {
                    LibraryTab.SONGS -> {
                        LazyColumn {
                            items(uiState.songs) { song ->
                                SongCard(
                                    song = song,
                                    onLike = { /* toggle */ },
                                    onClick = { /* play */ }
                                )
                            }
                        }
                    }
                    LibraryTab.ALBUMS -> {
                        LazyColumn {
                            item {
                                LazyRow(
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                                ) {
                                    items(uiState.albums) { album ->
                                        AlbumCard(
                                            title = album.title,
                                            artistName = album.artistName,
                                            artworkUrl = album.artworkUrl
                                        )
                                    }
                                }
                            }
                        }
                    }
                    LibraryTab.ARTISTS -> {
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                            contentPadding = PaddingValues(16.dp)
                        ) {
                            items(uiState.artists) { artist ->
                                ArtistCard(artist = artist, showFollowers = true)
                            }
                        }
                    }
                    LibraryTab.PLAYLISTS -> {
                        LazyColumn {
                            items(uiState.playlists) { playlist ->
                                ListItem(
                                    headlineContent = { Text(playlist.name, fontWeight = FontWeight.Medium) },
                                    supportingContent = {
                                        Text("${playlist.songCount} songs" + if (playlist.isAiGenerated) " \u2022 AI Generated" else "")
                                    },
                                    leadingContent = {
                                        Surface(
                                            shape = MaterialTheme.shapes.medium,
                                            color = MaterialTheme.colorScheme.primaryContainer
                                        ) {
                                            Icon(
                                                if (playlist.isAiGenerated) Icons.Default.AutoAwesome else Icons.Default.QueueMusic,
                                                contentDescription = null,
                                                modifier = Modifier.padding(12.dp),
                                                tint = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                    },
                                    modifier = Modifier.clickable { /* open playlist */ }
                                )
                                HorizontalDivider()
                            }
                        }
                    }
                    LibraryTab.LIKED -> {
                        LazyColumn {
                            items(uiState.songs.filter { it.isLiked }) { song ->
                                SongCard(song = song, onClick = { /* play */ })
                            }
                        }
                    }
                    LibraryTab.HISTORY -> {
                        LazyColumn {
                            items(uiState.songs.take(30)) { song ->
                                SongCard(song = song, onClick = { /* play */ })
                            }
                        }
                    }
                }
            }
        }
    }
}