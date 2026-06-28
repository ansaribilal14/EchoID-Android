package com.echoid.app.ui.screens.communities

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.echoid.app.ui.theme.EchoIDPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CommunitiesScreen(
    navController: NavController,
    viewModel: CommunitiesViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Communities", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = { /* create community */ }) { Icon(Icons.Default.Add, contentDescription = "Create") }
                    IconButton(onClick = { /* search */ }) { Icon(Icons.Default.Search, contentDescription = "Search") }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(bottom = 80.dp)) {
                items(uiState.communities) { community ->
                    ListItem(
                        headlineContent = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(community.name, fontWeight = FontWeight.SemiBold)
                                if (community.isJoined) {
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Surface(
                                        shape = RoundedCornerShape(4.dp),
                                        color = EchoIDPrimary.copy(alpha = 0.15f)
                                    ) {
                                        Text("Joined", style = MaterialTheme.typography.labelSmall, color = EchoIDPrimary, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                                    }
                                }
                            }
                        },
                        supportingContent = {
                            Column {
                                Text(community.description, maxLines = 2)
                                Spacer(modifier = Modifier.height(4.dp))
                                Row {
                                    Text("${community.memberCount} members", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text("${community.postCount} posts", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        },
                        leadingContent = {
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier.size(48.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = when (community.type) {
                                            com.echoid.app.domain.model.CommunityType.ARTIST -> "\uD83C\uDFB5"
                                            com.echoid.app.domain.model.CommunityType.GENRE -> "\uD83C\uDFB6"
                                            com.echoid.app.domain.model.CommunityType.COUNTRY -> "\uD83C\uDF0D"
                                            com.echoid.app.domain.model.CommunityType.ALBUM_CLUB -> "\uD83D\uDCDA"
                                            com.echoid.app.domain.model.CommunityType.GENERAL -> "\uD83C\uDF0D"
                                        },
                                        fontSize = androidx.compose.ui.unit.TextUnit(24f, androidx.compose.ui.unit.TextUnitType.Sp)
                                    )
                                }
                            }
                        },
                        modifier = Modifier.clickable { /* navigate to community */ }
                    )
                    HorizontalDivider()
                }
                item { Spacer(modifier = Modifier.height(16.dp)) }
            }
        }
    }
}