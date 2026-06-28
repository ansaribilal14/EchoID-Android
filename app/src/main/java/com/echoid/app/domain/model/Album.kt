package com.echoid.app.domain.model

import java.util.UUID

data class Album(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val artistName: String,
    val artistId: String,
    val artworkUrl: String = "",
    val releaseDate: String = "",
    val releaseYear: Int = 0,
    val totalTracks: Int = 0,
    val genres: List<String> = emptyList(),
    val songs: List<Song> = emptyList(),
    val isLiked: Boolean = false,
    val rating: Float = 0f,
    val reviewCount: Int = 0,
    val externalId: String = "",
    val source: MusicSource = MusicSource.SPOTIFY,
    val addedAt: Long = System.currentTimeMillis()
)