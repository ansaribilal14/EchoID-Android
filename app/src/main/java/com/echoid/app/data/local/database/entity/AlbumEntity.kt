package com.echoid.app.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "albums")
data class AlbumEntity(
    @PrimaryKey val id: String,
    val title: String,
    val artistName: String,
    val artistId: String,
    val artworkUrl: String = "",
    val releaseDate: String = "",
    val releaseYear: Int = 0,
    val totalTracks: Int = 0,
    val genres: String = "", // JSON list
    val isLiked: Boolean = false,
    val rating: Float = 0f,
    val reviewCount: Int = 0,
    val externalId: String = "",
    val source: String = "",
    val addedAt: Long = System.currentTimeMillis()
)