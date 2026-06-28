package com.echoid.app.ui.screens.ai

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AiMessage(
    val id: String = java.util.UUID.randomUUID().toString(),
    val content: String,
    val isUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

data class AIUiState(
    val messages: List<AiMessage> = emptyList(),
    val inputText: String = "",
    val isTyping: Boolean = false,
    val musicPersonality: String = "The Melodic Explorer",
    val personalityDescription: String = "You gravitate toward atmospheric indie rock and electronic music. Your taste evolves with the seasons \u2014 upbeat in summer, introspective in winter. You discover new artists faster than 87% of users."
)

@HiltViewModel
class AIViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(AIUiState())
    val uiState: StateFlow<AIUiState> = _uiState.asStateFlow()

    init {
        _uiState.update {
            it.copy(
                messages = listOf(
                    AiMessage(content = "Hi! I'm your AI music companion. Ask me anything about your listening habits, get recommendations, or just chat about music!", isUser = false)
                )
            )
        }
    }

    fun updateInput(text: String) { _uiState.update { it.copy(inputText = text) } }

    fun sendMessage() {
        val current = _uiState.value
        if (current.inputText.isBlank()) return

        val userMsg = AiMessage(content = current.inputText, isUser = true)
        val updatedMessages = current.messages + userMsg

        _uiState.update { it.copy(messages = updatedMessages, inputText = "", isTyping = true) }

        viewModelScope.launch {
            kotlinx.coroutines.delay(1500) // Simulate AI thinking
            val aiResponse = generateResponse(current.inputText)
            _uiState.update { it.copy(messages = it.messages + AiMessage(content = aiResponse, isUser = false), isTyping = false) }
        }
    }

    private fun generateResponse(input: String): String {
        val lower = input.lowercase()
        return when {
            lower.contains("recommend") || lower.contains("suggest") ->
                "Based on your recent listening pattern of indie rock and electronic music, I'd recommend checking out: Tame Impala's latest album, Bon Iver's new single, and the upcoming release from Glass Animals. Want me to create a playlist?"
            lower.contains("taste") || lower.contains("personality") ->
                "Your music personality is 'The Melodic Explorer'. You gravitate toward atmospheric indie rock and electronic music. Your taste evolves with the seasons \u2014 upbeat in summer, introspective in winter. You discover new artists faster than 87% of users."
            lower.contains("mood") || lower.contains("feeling") ->
                "Looking at your recent listening patterns, your current mood seems contemplative and introspective. You've been listening to slower tempos and minor key compositions, particularly at night. This matches your usual autumn/winter pattern."
            lower.contains("playlist") || lower.contains("create") ->
                "I'd love to create a playlist! What's the vibe? Some ideas: 'Rainy evening acoustic', 'Morning energy boost', 'Deep focus instrumental', or 'Underground Korean R&B' \u2014 just describe what you're feeling!"
            lower.contains("similar") ->
                "Based on artists you've been scrobbling heavily this week, you might enjoy: Cigarettes After Sex, Men I Trust, Japanese Breakfast, and Cate Le Bon. They share the dream-pop and shoegaze qualities you seem to love."
            lower.contains("hidden gem") || lower.contains("undiscovered") ->
                "Here are some hidden gems based on your taste: 'Mystery of Love' by Sufjan Stevens, 'Space Song' by Beach House, 'Glimpse of Us' by Joji, and 'Chamber of Reflection' by Mac DeMarco. All have under 1B streams but match your profile perfectly."
            lower.contains("genre") || lower.contains("favorite") ->
                "Your top genres this month: 1. Indie Rock (28%), 2. Dream Pop (18%), 3. Electronic (15%), 4. Alternative R&B (12%). Your genre diversity score is 0.73, putting you in the top 15% of eclectic listeners!"
            else ->
                "That's a great question! I can analyze your listening patterns, recommend music, create playlists, describe your taste profile, or just chat about music. What would you like to explore?"
        }
    }
}