package com.echoid.app.ui.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.echoid.app.domain.model.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class ProfileUiState(
    val user: User? = null,
    val passport: MusicPassport = MusicPassport(),
    val badges: List<Badge> = emptyList(),
    val tasteMatches: List<TasteMatch> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class ProfileViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init { loadProfile() }

    private fun loadProfile() {
        viewModelScope.launch {
            val user = User(
                id = "me",
                username = "musiclover42",
                displayName = "Alex Rivera",
                bio = "Music is my therapy. Indie rock enthusiast, electronic explorer, and jazz on rainy days.",
                country = "United States",
                followerCount = 1_247,
                followingCount = 384,
                totalScrobbles = 12_847L,
                totalListeningMs = 12_847_000L,
                level = 24,
                xp = 45_200L,
                currentStreak = 12,
                longestStreak = 67
            )
            val passport = MusicPassport(
                totalScrobbles = 12_847L,
                totalListeningMs = 12_847_000L,
                countriesExplored = 23,
                languagesExplored = 14,
                genresExplored = 47,
                uniqueArtists = 847,
                uniqueAlbums = 2_341,
                firstScrobbleDate = "Jan 15, 2024",
                latestScrobbleDate = "Today",
                longestStreak = 67,
                topDecade = "2020s",
                topDiscoveryYear = 2025
            )
            val badges = listOf(
                Badge("b1", "Early Adopter", "One of the first 1000 users", rarity = BadgeRarity.RARE, earnedAt = System.currentTimeMillis()),
                Badge("b2", "Genre Explorer", "Explored 40+ genres", rarity = BadgeRarity.EPIC),
                Badge("b3", "Night Owl", "Listened 100+ hours after midnight", rarity = BadgeRarity.UNCOMMON),
                Badge("b4", "Collector", "Liked 500+ songs", rarity = BadgeRarity.RARE),
                Badge("b5", "Legend", "Reached level 20", rarity = BadgeRarity.LEGENDARY),
                Badge("b6", "Streak Master", "30-day listening streak", rarity = BadgeRarity.EPIC)
            )
            val matches = (1..6).map { i ->
                TasteMatch(
                    userId = "u$i",
                    username = "user_$i",
                    displayName = "Music Friend $i",
                    matchPercent = (95 - i * 5).toFloat(),
                    mutualCount = 20 - i * 3
                )
            }

            _uiState.update { it.copy(user = user, passport = passport, badges = badges, tasteMatches = matches, isLoading = false) }
        }
    }
}