package com.echoid.app.domain.model

import java.util.UUID

data class Artist(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val imageUrl: String = "",
    val bio: String = "",
    val genres: List<String> = emptyList(),
    val country: String = "",
    val monthlyListeners: Long = 0,
    val followerCount: Long = 0,
    val albumCount: Int = 0,
    val isFollowed: Boolean = false,
    val isVerified: Boolean = false,
    val topSongs: List<Song> = emptyList(),
    val topAlbums: List<Album> = emptyList(),
    val similarArtists: List<Artist> = emptyList(),
    val externalId: String = "",
    val source: MusicSource = MusicSource.SPOTIFY,
    val addedAt: Long = System.currentTimeMillis()
)