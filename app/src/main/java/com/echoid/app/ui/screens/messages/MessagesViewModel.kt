package com.echoid.app.ui.screens.messages

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.echoid.app.domain.model.Chat
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MessagesUiState(
    val chats: List<Chat> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class MessagesViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(MessagesUiState())
    val uiState: StateFlow<MessagesUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val chats = listOf(
                Chat("c1", "u1", "Sarah Chen", "", "Have you heard the new Tame Impala? It's incredible!", System.currentTimeMillis() - 300000, 2, true),
                Chat("c2", "u2", "Marcus Johnson", "", "Check out this playlist I made for the road trip", System.currentTimeMillis() - 3600000, 0, false),
                Chat("c3", "u3", "Yuki Tanaka", "", "Your taste match is 92%! We should swap playlists", System.currentTimeMillis() - 7200000, 1, true),
                Chat("c4", "u4", "Alex Petrov", "", "That hidden gem recommendation was perfect", System.currentTimeMillis() - 86400000, 0, false),
                Chat("c5", "u5", "Emma Williams", "", "Want to join the album club this week?", System.currentTimeMillis() - 172800000, 0, false)
            )
            _uiState.update { it.copy(chats = chats, isLoading = false) }
        }
    }
}