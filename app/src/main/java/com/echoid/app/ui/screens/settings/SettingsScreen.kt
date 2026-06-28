package com.echoid.app.ui.screens.settings

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.echoid.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    navController: NavController,
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    if (uiState.showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { viewModel.hideLogoutDialog() },
            title = { Text("Sign Out") },
            text = { Text("Are you sure you want to sign out? Your data will be saved locally.") },
            confirmButton = { TextButton(onClick = { /* logout */ viewModel.hideLogoutDialog() }) { Text("Sign Out", color = Color.Red) } },
            dismissButton = { TextButton(onClick = { viewModel.hideLogoutDialog() }) { Text("Cancel") } }
        )
    }

    if (uiState.showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { viewModel.hideDeleteDialog() },
            title = { Text("Delete Account", color = Color.Red) },
            text = { Text("This action is permanent and cannot be undone. All your data will be deleted.") },
            confirmButton = { TextButton(onClick = { /* delete */ viewModel.hideDeleteDialog() }) { Text("Delete", color = Color.Red) } },
            dismissButton = { TextButton(onClick = { viewModel.hideDeleteDialog() }) { Text("Cancel") } }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back") }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // Appearance
            SettingsSectionHeader("Appearance")
            SettingsToggleItem("Dynamic Colors", "Use colors from your wallpaper", uiState.dynamicColors) { viewModel.setDynamicColors(it) }
            SettingsToggleItem("AMOLED Dark Mode", "Pure black background", uiState.amoledDark) { viewModel.setAmoledDark(it) }
            SettingsSelectorItem("Theme", uiState.themeMode.replaceFirstChar { it.uppercase() }, listOf("System", "Light", "Dark")) { viewModel.setThemeMode(it.lowercase()) }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            // Privacy
            SettingsSectionHeader("Privacy")
            SettingsToggleItem("Public Profile", "Anyone can see your profile", true) { /* toggle */ }
            SettingsToggleItem("Show Listening Activity", "Display your scrobbles publicly", true) { /* toggle */ }
            SettingsToggleItem("Show Stats", "Make your stats visible", true) { /* toggle */ }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            // Scrobbling
            SettingsSectionHeader("Scrobbling")
            SettingsToggleItem("Auto-Scrobble", "Automatically track your listening", uiState.autoScrobble) { viewModel.setAutoScrobble(it) }
            SettingsSelectorItem("Scrobble Threshold", "${(uiState.scrobbleThreshold * 100).toInt()}%", listOf("25%", "50%", "75%")) { /* set threshold */ }

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            // Connected Services
            SettingsSectionHeader("Connected Services")
            uiState.connectedServices.forEach { service ->
                SettingsNavigationItem(
                    icon = when (service) {
                        "Spotify" -> Icons.Default.LibraryMusic
                        "Apple Music" -> Icons.Default.MusicNote
                        else -> Icons.Default.Link
                    },
                    title = service,
                    subtitle = "Connected",
                    onClick = { /* manage service */ }
                )
            }
            SettingsNavigationItem(
                icon = Icons.Default.Add,
                title = "Connect New Service",
                subtitle = "YouTube Music, Tidal, Deezer...",
                onClick = { /* connect */ }
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            // Data
            SettingsSectionHeader("Data")
            SettingsNavigationItem(Icons.Default.Download, "Export Data", "Download your listening history", onClick = { /* export */ })
            SettingsNavigationItem(Icons.Default.Upload, "Import Data", "Import from Last.fm, Spotify", onClick = { /* import */ })
            SettingsNavigationItem(Icons.Default.Api, "Developer API", "Manage API keys and access", onClick = { /* api */ })

            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

            // Account
            SettingsSectionHeader("Account")
            SettingsNavigationItem(Icons.Default.Logout, "Sign Out", "", onClick = { viewModel.showLogoutDialog() }, titleColor = Color.Red)
            SettingsNavigationItem(Icons.Default.DeleteForever, "Delete Account", "Permanently delete all data", onClick = { viewModel.showDeleteDialog() }, titleColor = Color.Red)

            // About
            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
            SettingsSectionHeader("About")
            Text(
                text = "EchoID v1.0.0",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
            Text(
                text = "Your music. Your story. Your data.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun SettingsSectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        color = MaterialTheme.colorScheme.primary,
        fontWeight = FontWeight.SemiBold,
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
    )
}

@Composable
private fun SettingsToggleItem(
    title: String,
    subtitle: String,
    checked: Boolean,
    onToggle: (Boolean) -> Unit
) {
    ListItem(
        headlineContent = { Text(title) },
        supportingContent = { Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) },
        trailingContent = {
            Switch(checked = checked, onCheckedChange = onToggle, colors = SwitchDefaults.colors(checkedTrackColor = EchoIDPrimary))
        }
    )
}

@Composable
private fun SettingsSelectorItem(
    title: String,
    currentValue: String,
    options: List<String>,
    onSelect: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ListItem(
        headlineContent = { Text(title) },
        trailingContent = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(currentValue, color = MaterialTheme.colorScheme.onSurfaceVariant)
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    options.forEach { option ->
                        DropdownMenuItem(
                            text = { Text(option) },
                            onClick = { onSelect(option); expanded = false }
                        )
                    }
                }
                IconButton(onClick = { expanded = true }) {
                    Icon(Icons.Default.UnfoldMore, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        },
        modifier = Modifier.clickable { expanded = true }
    )
}

@Composable
private fun SettingsNavigationItem(
    icon: Any,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    titleColor: Color = MaterialTheme.colorScheme.onSurface
) {
    val iconVector = icon as? androidx.compose.ui.graphics.vector.ImageVector ?: Icons.Default.Settings
    ListItem(
        headlineContent = { Text(title, color = titleColor) },
        supportingContent = if (subtitle.isNotEmpty()) { { Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant) } } else null,
        leadingContent = { Icon(iconVector, contentDescription = null, tint = titleColor) },
        modifier = Modifier.clickable { onClick() }
    )
}