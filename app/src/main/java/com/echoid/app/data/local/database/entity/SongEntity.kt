package com.echoid.app.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.echoid.app.domain.model.MusicSource

@Entity(tableName = "songs")
data class SongEntity(
    @PrimaryKey val id: String,
    val title: String,
    val artistName: String,
    val artistId: String,
    val albumName: String = "",
    val albumId: String = "",
    val albumArtUrl: String = "",
    val durationMs: Long = 0,
    val genre: String = "",
    val country: String = "",
    val language: String = "",
    val releaseYear: Int = 0,
    val playCount: Int = 0,
    val skipCount: Int = 0,
    val isLiked: Boolean = false,
    val source: String = MusicSource.SPOTIFY.name,
    val externalId: String = "",
    val lyrics: String = "",
    val audioPreviewUrl: String = "",
    val addedAt: Long = System.currentTimeMillis()
)