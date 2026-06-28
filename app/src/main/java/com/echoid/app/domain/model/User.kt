package com.echoid.app.domain.model

import java.util.UUID

data class User(
    val id: String = UUID.randomUUID().toString(),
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
    val connectedServices: List<MusicSource> = emptyList(),
    val badges: List<Badge> = emptyList(),
    val achievements: List<Achievement> = emptyList()
)

data class Badge(
    val id: String,
    val name: String,
    val description: String,
    val iconUrl: String = "",
    val category: String = "",
    val rarity: BadgeRarity = BadgeRarity.COMMON,
    val earnedAt: Long = 0
)

enum class BadgeRarity { COMMON, UNCOMMON, RARE, EPIC, LEGENDARY }

data class Achievement(
    val id: String,
    val name: String,
    val description: String,
    val iconUrl: String = "",
    val xpReward: Long = 0,
    val isUnlocked: Boolean = false,
    val unlockedAt: Long = 0,
    val progress: Float = 0f
)