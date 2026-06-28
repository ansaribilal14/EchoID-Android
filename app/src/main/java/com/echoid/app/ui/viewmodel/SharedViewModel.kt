package com.echoid.app.ui.viewmodel

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.echoid.app.domain.model.Song
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class SharedViewModel @Inject constructor() : ViewModel() {

    private val _currentlyPlaying = MutableStateFlow<Song?>(null)
    val currentlyPlaying: StateFlow<Song?> = _currentlyPlaying.asStateFlow()

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()

    private val _dynamicAccent = MutableStateFlow(Color(0xFF6C63FF))
    val dynamicAccent: StateFlow<Color> = _dynamicAccent.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    fun updateCurrentlyPlaying(song: Song?) { _currentlyPlaying.value = song }
    fun updatePlayingState(playing: Boolean) { _isPlaying.value = playing }
    fun updateDynamicAccent(color: Color) { _dynamicAccent.value = color }
    fun updateSearchQuery(query: String) { _searchQuery.value = query }
}