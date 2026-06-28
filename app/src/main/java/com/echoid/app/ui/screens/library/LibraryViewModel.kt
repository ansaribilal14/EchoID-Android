package com.echoid.app.ui.screens.library

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.echoid.app.domain.model.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class LibraryUiState(
    val songs: List<Song> = emptyList(),
    val albums: List<Album> = emptyList(),
    val artists: List<Artist> = emptyList(),
    val playlists: List<Playlist> = emptyList(),
    val selectedTab: LibraryTab = LibraryTab.SONGS,
    val isLoading: Boolean = true
)

enum class LibraryTab(val label: String) {
    SONGS("Songs"), ALBUMS("Albums"), ARTISTS("Artists"),
    PLAYLISTS("Playlists"), LIKED("Liked"), HISTORY("History")
}

@HiltViewModel
class LibraryViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(LibraryUiState())
    val uiState: StateFlow<LibraryUiState> = _uiState.asStateFlow()

    init { loadLibraryData() }

    private fun loadLibraryData() {
        viewModelScope.launch {
            val songs = (1..50).map { i ->
                Song(
                    id = UUID.randomUUID().toString(),
                    artistId = UUID.randomUUID().toString(),
                    title = "Library Song $i",
                    artistName = "Artist ${(i * 3) % 20 + 1}",
                    albumName = "Album ${(i / 5) + 1}",
                    isLiked = i % 4 == 0,
                    playCount = (50 - i) * 5
                )
            }
            val albums = (1..15).map { i ->
                Album(
                    id = UUID.randomUUID().toString(),
                    artistId = UUID.randomUUID().toString(),
                    title = "My Album $i",
                    artistName = "Artist $i",
                    isLiked = i % 3 == 0
                )
            }
            val artists = (1..12).map { i ->
                Artist(
                    id = UUID.randomUUID().toString(),
                    name = "Saved Artist $i",
                    isFollowed = true,
                    monthlyListeners = (12 - i) * 500_000L
                )
            }
            val playlists = (1..8).map { i ->
                Playlist(
                    id = UUID.randomUUID().toString(),
                    name = listOf("Chill Vibes", "Workout Mix", "Late Night", "Road Trip", "Focus Mode", "Throwbacks", "Discoveries", "Favorites")[i - 1],
                    description = "My personal playlist",
                    songCount = (8 - i) * 5 + 10,
                    isAiGenerated = i == 1
                )
            }

            _uiState.update {
                it.copy(songs = songs, albums = albums, artists = artists, playlists = playlists, isLoading = false)
            }
        }
    }

    fun selectTab(tab: LibraryTab) { _uiState.update { it.copy(selectedTab = tab) } }
}