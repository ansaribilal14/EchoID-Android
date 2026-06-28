package com.echoid.app.domain.model

import java.util.UUID

data class ListeningSession(
    val id: String = UUID.randomUUID().toString(),
    val songId: String,
    val songTitle: String,
    val artistName: String,
    val albumArtUrl: String = "",
    val startedAt: Long = System.currentTimeMillis(),
    val endedAt: Long = 0,
    val durationMs: Long = 0,
    val completionPercent: Float = 0f,
    val source: MusicSource = MusicSource.SPOTIFY,
    val deviceName: String = "",
    val isScrobbled: Boolean = false
)