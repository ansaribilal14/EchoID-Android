package com.echoid.app.ui.screens.communities

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.echoid.app.domain.model.Community
import com.echoid.app.domain.model.CommunityType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class CommunitiesUiState(
    val communities: List<Community> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class CommunitiesViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(CommunitiesUiState())
    val uiState: StateFlow<CommunitiesUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val communities = listOf(
                Community(id = "c1", name = "Indie Rock Lovers", description = "For fans of indie rock, shoegaze, and alternative music", type = CommunityType.GENRE, memberCount = 12_450, postCount = 3_200, isJoined = true),
                Community(id = "c2", name = "K-Pop World", description = "Everything K-Pop \u2014 from BTS to new groups", type = CommunityType.GENRE, memberCount = 45_200, postCount = 18_400, isJoined = false),
                Community(id = "c3", name = "Radiohead Fan Club", description = "Dedicated to the legendary band Radiohead", type = CommunityType.ARTIST, memberCount = 8_300, postCount = 1_500, isJoined = true),
                Community(id = "c4", name = "Japan Music Scene", description = "Japanese music from J-Pop to City Pop to Visual Kei", type = CommunityType.COUNTRY, memberCount = 15_600, postCount = 4_100, isJoined = false),
                Community(id = "c5", name = "Album of the Week Club", description = "Weekly album discussions and deep dives", type = CommunityType.ALBUM_CLUB, memberCount = 22_100, postCount = 8_700, isJoined = true),
                Community(id = "c6", name = "Electronic Music", description = "House, techno, ambient, and everything electronic", type = CommunityType.GENRE, memberCount = 31_400, postCount = 12_300, isJoined = false),
                Community(id = "c7", name = "UK Music Scene", description = "From The Beatles to modern UK garage", type = CommunityType.COUNTRY, memberCount = 9_800, postCount = 2_900, isJoined = false),
                Community(id = "c8", name = "Jazz & Blues", description = "Classic jazz, modern jazz, blues, and fusion", type = CommunityType.GENRE, memberCount = 6_200, postCount = 1_100, isJoined = true)
            )
            _uiState.update { it.copy(communities = communities, isLoading = false) }
        }
    }
}