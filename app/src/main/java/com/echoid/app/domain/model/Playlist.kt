package com.echoid.app.domain.model

import java.util.UUID

data class Playlist(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val description: String = "",
    val artworkUrl: String = "",
    val songCount: Int = 0,
    val totalDurationMs: Long = 0,
    val isPublic: Boolean = true,
    val isCollaborative: Boolean = false,
    val isAiGenerated: Boolean = false,
    val songs: List<Song> = emptyList(),
    val ownerName: String = "",
    val ownerId: String = "",
    val followers: Int = 0,
    val tags: List<String> = emptyList(),
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)