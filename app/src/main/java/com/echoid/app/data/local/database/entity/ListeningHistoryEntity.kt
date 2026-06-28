package com.echoid.app.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Index

@Entity(
    tableName = "listening_history",
    indices = [
        Index("songId"),
        Index("scrobbledAt"),
        Index("source")
    ]
)
data class ListeningHistoryEntity(
    @PrimaryKey val id: String,
    val songId: String,
    val songTitle: String,
    val artistName: String,
    val albumArtUrl: String = "",
    val albumName: String = "",
    val durationMs: Long = 0,
    val completionPercent: Float = 0f,
    val source: String = "",
    val deviceName: String = "",
    val isScrobbled: Boolean = false,
    val isSynced: Boolean = false,
    val scrobbledAt: Long = System.currentTimeMillis()
)