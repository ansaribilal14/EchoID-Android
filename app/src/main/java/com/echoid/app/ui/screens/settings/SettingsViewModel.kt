package com.echoid.app.ui.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.echoid.app.data.local.datastore.SettingsDataStore
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val themeMode: String = "system",
    val dynamicColors: Boolean = true,
    val amoledDark: Boolean = false,
    val autoScrobble: Boolean = true,
    val scrobbleThreshold: Float = 0.5f,
    val language: String = "en",
    val connectedServices: List<String> = listOf("Spotify", "Apple Music"),
    val showLogoutDialog: Boolean = false,
    val showDeleteDialog: Boolean = false
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsDataStore: SettingsDataStore
) : ViewModel() {
    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            settingsDataStore.themeMode.collect { _uiState.update { s -> s.copy(themeMode = it) } }
        }
        viewModelScope.launch {
            settingsDataStore.dynamicColors.collect { _uiState.update { s -> s.copy(dynamicColors = it) } }
        }
        viewModelScope.launch {
            settingsDataStore.amoledDark.collect { _uiState.update { s -> s.copy(amoledDark = it) } }
        }
        viewModelScope.launch {
            settingsDataStore.autoScrobble.collect { _uiState.update { s -> s.copy(autoScrobble = it) } }
        }
    }

    fun setThemeMode(mode: String) { viewModelScope.launch { settingsDataStore.setThemeMode(mode) } }
    fun setDynamicColors(enabled: Boolean) { viewModelScope.launch { settingsDataStore.setDynamicColors(enabled) } }
    fun setAmoledDark(enabled: Boolean) { viewModelScope.launch { settingsDataStore.setAmoledDark(enabled) } }
    fun setAutoScrobble(enabled: Boolean) { viewModelScope.launch { settingsDataStore.setAutoScrobble(enabled) } }
    fun showLogoutDialog() { _uiState.update { it.copy(showLogoutDialog = true) } }
    fun hideLogoutDialog() { _uiState.update { it.copy(showLogoutDialog = false) } }
    fun showDeleteDialog() { _uiState.update { it.copy(showDeleteDialog = true) } }
    fun hideDeleteDialog() { _uiState.update { it.copy(showDeleteDialog = false) } }
}