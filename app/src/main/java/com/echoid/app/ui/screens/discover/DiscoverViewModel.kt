package com.echoid.app.ui.screens.discover

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.echoid.app.domain.model.*
import androidx.compose.ui.graphics.Color
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class DiscoverUiState(
    val trendingSongs: List<Song> = emptyList(),
    val trendingAlbums: List<Album> = emptyList(),
    val trendingArtists: List<Artist> = emptyList(),
    val genres: List<GenreItem> = emptyList(),
    val isLoading: Boolean = true
)

data class GenreItem(
    val name: String,
    val color: Color,
    val icon: String
)

@HiltViewModel
class DiscoverViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(DiscoverUiState())
    val uiState: StateFlow<DiscoverUiState> = _uiState.asStateFlow()

    init { loadDiscoverData() }

    private fun loadDiscoverData() {
        viewModelScope.launch {
            val songs = (1..20).map { i ->
                Song(
                    id = UUID.randomUUID().toString(),
                    artistId = UUID.randomUUID().toString(),
                    title = "Trending Song $i",
                    artistName = "Artist $i",
                    albumName = "Album $i",
                    playCount = (20 - i) * 50
                )
            }
            val albums = (1..10).map { i ->
                Album(
                    id = UUID.randomUUID().toString(),
                    artistId = UUID.randomUUID().toString(),
                    title = "Hot Album $i",
                    artistName = "Artist ${(i * 2) % 20}",
                    releaseYear = 2026
                )
            }
            val artists = (1..15).map { i ->
                Artist(
                    id = UUID.randomUUID().toString(),
                    name = "Popular Artist $i",
                    monthlyListeners = (15 - i) * 1_000_000L,
                    isVerified = i < 5
                )
            }

            _uiState.update {
                it.copy(
                    trendingSongs = songs,
                    trendingAlbums = albums,
                    trendingArtists = artists,
                    genres = listOf(
                        GenreItem("Pop", Color(0xFFFF6B9D), "\uD83C\uDFB5"),
                        GenreItem("Rock", Color(0xFFFF4444), "\uD83E\uDEA8"),
                        GenreItem("Hip-Hop", Color(0xFFFFB347), "\uD83C\uDFB4"),
                        GenreItem("Electronic", Color(0xFF00D4FF), "\uD83C\uDF9E"),
                        GenreItem("R&B", Color(0xFFFF7043), "\uD83C\uDFB6"),
                        GenreItem("Jazz", Color(0xFFB388FF), "\uD83C\uDFB7"),
                        GenreItem("Classical", Color(0xFFCE93D8), "\uD83C\uDFBB"),
                        GenreItem("Indie", Color(0xFF66BB6A), "\uD83C\uDFB5"),
                        GenreItem("K-Pop", Color(0xFFE040FB), "\u2728"),
                        GenreItem("Metal", Color(0xFF90A4AE), "\u26A1"),
                        GenreItem("Latin", Color(0xFFFF8A65), "\uD83C\uDF1E"),
                        GenreItem("Afrobeats", Color(0xFFFFD54F), "\uD83C\uDFD3")
                    ),
                    isLoading = false
                )
            }
        }
    }
}