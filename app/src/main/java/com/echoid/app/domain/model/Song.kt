package com.echoid.app.domain.model

import java.util.UUID

data class Song(
    val id: String = UUID.randomUUID().toString(),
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
    val source: MusicSource = MusicSource.SPOTIFY,
    val externalId: String = "",
    val lyrics: String = "",
    val audioPreviewUrl: String = "",
    val addedAt: Long = System.currentTimeMillis()
)

enum class MusicSource {
    SPOTIFY, APPLE_MUSIC, YOUTUBE_MUSIC, DEEZER, TIDAL, SOUNDCLOUD, AUDIOMACK, LOCAL, MUSICBRAINZ, LASTFM
}