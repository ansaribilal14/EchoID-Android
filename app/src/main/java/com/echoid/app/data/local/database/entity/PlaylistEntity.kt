package com.echoid.app.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "playlists")
data class PlaylistEntity(
    @PrimaryKey val id: String,
    val name: String,
    val description: String = "",
    val artworkUrl: String = "",
    val songCount: Int = 0,
    val totalDurationMs: Long = 0,
    val isPublic: Boolean = true,
    val isCollaborative: Boolean = false,
    val isAiGenerated: Boolean = false,
    val ownerName: String = "",
    val ownerId: String = "",
    val tags: String = "", // JSON list
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)