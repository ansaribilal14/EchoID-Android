package com.echoid.app.ui.screens.notifications

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsScreen(
    navController: NavController,
    viewModel: NotificationsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notifications", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, contentDescription = "Back") }
                },
                actions = {
                    TextButton(onClick = { /* mark all read */ }) { Text("Mark all read") }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize().padding(padding)) {
                items(uiState.notifications) { notification ->
                    val icon = when (notification.type) {
                        com.echoid.app.domain.model.NotificationType.FRIEND_ACTIVITY -> Icons.Default.MusicNote
                        com.echoid.app.domain.model.NotificationType.NEW_FOLLOWER -> Icons.Default.PersonAdd
                        com.echoid.app.domain.model.NotificationType.NEW_RELEASE -> Icons.Default.Album
                        com.echoid.app.domain.model.NotificationType.ACHIEVEMENT -> Icons.Default.EmojiEvents
                        com.echoid.app.domain.model.NotificationType.AI_INSIGHT -> Icons.Default.AutoAwesome
                        com.echoid.app.domain.model.NotificationType.REPLY -> Icons.Default.Reply
                        com.echoid.app.domain.model.NotificationType.CONCERT_ALERT -> Icons.Default.Event
                        com.echoid.app.domain.model.NotificationType.MENTION -> Icons.Default.AlternateEmail
                        com.echoid.app.domain.model.NotificationType.SYSTEM -> Icons.Default.Info
                    }
                    val iconColor = when (notification.type) {
                        com.echoid.app.domain.model.NotificationType.ACHIEVEMENT -> Color(0xFFFFB347)
                        com.echoid.app.domain.model.NotificationType.FRIEND_ACTIVITY -> Color(0xFF6C63FF)
                        com.echoid.app.domain.model.NotificationType.NEW_RELEASE -> Color(0xFF00D4AA)
                        com.echoid.app.domain.model.NotificationType.AI_INSIGHT -> Color(0xFFE040FB)
                        com.echoid.app.domain.model.NotificationType.CONCERT_ALERT -> Color(0xFFFF6B9D)
                        else -> MaterialTheme.colorScheme.onSurfaceVariant
                    }

                    ListItem(
                        headlineContent = {
                            Text(
                                notification.title,
                                fontWeight = if (!notification.isRead) FontWeight.SemiBold else FontWeight.Normal,
                                maxLines = 1, overflow = TextOverflow.Ellipsis
                            )
                        },
                        supportingContent = {
                            Text(
                                notification.body,
                                maxLines = 2, overflow = TextOverflow.Ellipsis,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        },
                        leadingContent = {
                            Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(24.dp))
                        },
                        modifier = Modifier.then(
                            if (!notification.isRead) Modifier.background(Color(0xFF6C63FF).copy(alpha = 0.05f))
                            else Modifier
                        )
                    )
                    HorizontalDivider()
                }
            }
        }
    }
}