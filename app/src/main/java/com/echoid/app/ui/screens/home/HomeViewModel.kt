package com.echoid.app.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.echoid.app.domain.model.*
import com.echoid.app.domain.repository.DailyInsight
import com.echoid.app.domain.repository.MusicRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class HomeUiState(
    val greeting: String = "Good morning",
    val continueListening: List<Song> = emptyList(),
    val recentlyPlayed: List<Song> = emptyList(),
    val dailyInsight: DailyInsight = DailyInsight(),
    val newReleases: List<Album> = emptyList(),
    val recommendations: List<Song> = emptyList(),
    val friendActivity: List<FriendActivity> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val musicRepository: MusicRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadHomeData()
    }

    private fun loadHomeData() {
        _uiState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
            val greeting = when {
                hour < 12 -> "Good morning"
                hour < 18 -> "Good afternoon"
                else -> "Good evening"
            }

            // Load demo data
            val demoSongs = (1..20).map { i ->
                Song(
                    id = UUID.randomUUID().toString(),
                    artistId = UUID.randomUUID().toString(),
                    title = demoSongTitles[i % demoSongTitles.size],
                    artistName = demoArtistNames[i % demoArtistNames.size],
                    albumName = "Album $i",
                    albumArtUrl = "",
                    playCount = (100 - i) * 10,
                    isLiked = i % 3 == 0
                )
            }

            val demoAlbums = (1..10).map { i ->
                Album(
                    id = UUID.randomUUID().toString(),
                    artistId = UUID.randomUUID().toString(),
                    title = "New Release $i",
                    artistName = demoArtistNames[i % demoArtistNames.size],
                    releaseYear = 2026
                )
            }

            _uiState.update {
                it.copy(
                    greeting = greeting,
                    continueListening = demoSongs.take(5),
                    recentlyPlayed = demoSongs.take(10),
                    dailyInsight = DailyInsight(
                        totalScrobbles = 47,
                        totalMinutes = 183,
                        topGenre = "Indie Rock",
                        topArtist = demoArtistNames[0],
                        moodDescription = "Your listening today has been upbeat and energetic, with a focus on alternative rock and indie pop.",
                        streakDays = 12,
                        newDiscoveries = 5
                    ),
                    newReleases = demoAlbums,
                    recommendations = demoSongs.takeLast(10),
                    isLoading = false
                )
            }
        }
    }

    companion object {
        val demoSongTitles = listOf(
            "Midnight City", "Blinding Lights", "Bohemian Rhapsody", "Starboy",
            "Levitating", "Heat Waves", "As It Was", "Bad Guy",
            "Watermelon Sugar", "Peaches", "Save Your Tears", "Stay",
            "Montero", "Industry Baby", "Good 4 U", "Kiss Me More",
            "drivers license", "Shivers", "Easy On Me", "Happier Than Ever"
        )
        val demoArtistNames = listOf(
            "M83", "The Weeknd", "Queen", "The Weeknd",
            "Dua Lipa", "Glass Animals", "Harry Styles", "Billie Eilish",
            "Harry Styles", "Justin Bieber", "The Weeknd", "The Kid LAROI",
            "Lil Nas X", "Lil Nas X", "Olivia Rodrigo", "Doja Cat",
            "Olivia Rodrigo", "Ed Sheeran", "Adele", "Billie Eilish"
        )
    }
}