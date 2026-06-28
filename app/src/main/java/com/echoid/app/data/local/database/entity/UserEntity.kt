package com.echoid.app.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    val username: String,
    val displayName: String = "",
    val email: String = "",
    val avatarUrl: String = "",
    val bannerUrl: String = "",
    val bio: String = "",
    val country: String = "",
    val isPublic: Boolean = true,
    val isVerified: Boolean = false,
    val followerCount: Int = 0,
    val followingCount: Int = 0,
    val totalScrobbles: Long = 0,
    val totalListeningMs: Long = 0,
    val level: Int = 1,
    val xp: Long = 0,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val joinedAt: Long = System.currentTimeMillis(),
    val lastActiveAt: Long = System.currentTimeMillis(),
    val connectedServices: String = "", // JSON list
    val accessToken: String = "",
    val refreshToken: String = ""
)