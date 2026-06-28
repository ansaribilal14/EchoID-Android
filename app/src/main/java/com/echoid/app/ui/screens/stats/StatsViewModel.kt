package com.echoid.app.ui.screens.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.echoid.app.domain.model.*
import com.echoid.app.domain.repository.DayStat
import com.echoid.app.domain.repository.ScrobbleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class StatsUiState(
    val totalScrobbles: Long = 12_847L,
    val totalHours: Float = 1_284.5f,
    val uniqueArtists: Int = 847,
    val uniqueSongs: Int = 3_421,
    val topSongs: List<Song> = emptyList(),
    val topArtists: List<Artist> = emptyList(),
    val topGenres: List<GenreStat> = emptyList(),
    val heatmapData: List<DayStat> = emptyList(),
    val selectedPeriod: String = "week",
    val isLoading: Boolean = true
)

@HiltViewModel
class StatsViewModel @Inject constructor(
    private val scrobbleRepository: ScrobbleRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(StatsUiState())
    val uiState: StateFlow<StatsUiState> = _uiState.asStateFlow()

    init { loadStats() }

    private fun loadStats() {
        viewModelScope.launch {
            val topSongs = (1..10).map { i ->
                Song(
                    id = UUID.randomUUID().toString(),
                    artistId = UUID.randomUUID().toString(),
                    title = "Top Song #$i",
                    artistName = "Popular Artist",
                    playCount = (10 - i) * 47
                )
            }
            val topArtists = (1..10).map { i ->
                Artist(name = "Top Artist #$i", monthlyListeners = (10 - i) * 2_000_000L)
            }
            val genres = listOf(
                GenreStat("Indie Rock", 2847, 0.22f),
                GenreStat("Pop", 2193, 0.17f),
                GenreStat("Electronic", 1674, 0.13f),
                GenreStat("Hip-Hop", 1412, 0.11f),
                GenreStat("R&B", 1024, 0.08f),
                GenreStat("Jazz", 891, 0.07f),
                GenreStat("Classical", 723, 0.06f),
                GenreStat("K-Pop", 645, 0.05f),
                GenreStat("Rock", 512, 0.04f),
                GenreStat("Other", 926, 0.07f)
            )
            val heatmap = (1..365).map {
                DayStat("2026-$it", (Math.random() * 20).toInt(), it % 7)
            }

            _uiState.update {
                it.copy(
                    topSongs = topSongs, topArtists = topArtists,
                    topGenres = genres, heatmapData = heatmap, isLoading = false
                )
            }
        }
    }

    fun selectPeriod(period: String) { _uiState.update { it.copy(selectedPeriod = period) } }
}