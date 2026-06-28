package com.echoid.app.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "artists")
data class ArtistEntity(
    @PrimaryKey val id: String,
    val name: String,
    val imageUrl: String = "",
    val bio: String = "",
    val genres: String = "", // JSON list
    val country: String = "",
    val monthlyListeners: Long = 0,
    val followerCount: Long = 0,
    val albumCount: Int = 0,
    val isFollowed: Boolean = false,
    val isVerified: Boolean = false,
    val externalId: String = "",
    val source: String = "",
    val addedAt: Long = System.currentTimeMillis()
)