package com.echoid.app.domain.repository

import com.echoid.app.domain.model.*
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {
    fun getUserProfile(userId: String): Flow<User?>
    fun getMusicPassport(userId: String): Flow<MusicPassport>
    fun getPlaylists(userId: String): Flow<List<Playlist>>
    fun getReviews(userId: String): Flow<List<Review>>
    fun getBadges(userId: String): Flow<List<Badge>>
    fun getFriends(userId: String): Flow<List<User>>
    fun getFollowers(userId: String): Flow<List<User>>
    fun getFollowing(userId: String): Flow<List<User>>
    fun getTasteMatches(limit: Int = 10): Flow<List<TasteMatch>>
    suspend fun updateProfile(displayName: String, bio: String, country: String)
    suspend fun updateAvatar(avatarUrl: String)
    suspend fun updateBanner(bannerUrl: String)
    suspend fun togglePrivacy()
    suspend fun followUser(userId: String)
    suspend fun unfollowUser(userId: String)
}