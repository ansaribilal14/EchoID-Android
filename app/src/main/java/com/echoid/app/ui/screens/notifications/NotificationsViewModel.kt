package com.echoid.app.ui.screens.notifications

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.echoid.app.domain.model.Notification
import com.echoid.app.domain.model.NotificationType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

data class NotificationsUiState(
    val notifications: List<Notification> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class NotificationsViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(NotificationsUiState())
    val uiState: StateFlow<NotificationsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            val notifications = listOf(
                Notification("n1", NotificationType.FRIEND_ACTIVITY, "Sarah Chen", "listened to \"Midnight City\" by M83", isRead = false, timestamp = System.currentTimeMillis() - 120000),
                Notification("n2", NotificationType.NEW_FOLLOWER, "New Follower", "Alex Petrov started following you", isRead = false, timestamp = System.currentTimeMillis() - 600000),
                Notification("n3", NotificationType.NEW_RELEASE, "New Release", "Tame Impala released \"New Person, Same Old Mistakes\"", isRead = false, timestamp = System.currentTimeMillis() - 1800000),
                Notification("n4", NotificationType.ACHIEVEMENT, "Achievement Unlocked!", "You earned the \"Genre Explorer\" badge", isRead = true, timestamp = System.currentTimeMillis() - 7200000),
                Notification("n5", NotificationType.AI_INSIGHT, "AI Insight", "Your listening pattern suggests you're in a reflective mood today", isRead = true, timestamp = System.currentTimeMillis() - 14400000),
                Notification("n6", NotificationType.REPLY, "Reply", "Marcus Johnson replied to your album review", isRead = true, timestamp = System.currentTimeMillis() - 28800000),
                Notification("n7", NotificationType.CONCERT_ALERT, "Concert Alert", "Glass Animals is touring near you! Tickets available now.", isRead = true, timestamp = System.currentTimeMillis() - 86400000)
            )
            _uiState.update { it.copy(notifications = notifications, isLoading = false) }
        }
    }
}