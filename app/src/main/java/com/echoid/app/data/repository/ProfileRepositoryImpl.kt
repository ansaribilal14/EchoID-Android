package com.echoid.app.data.repository

import com.echoid.app.data.remote.api.EchoIDApi
import com.echoid.app.domain.model.*
import com.echoid.app.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProfileRepositoryImpl @Inject constructor(
    private val api: EchoIDApi
) : ProfileRepository {

    override fun getUserProfile(userId: String): Flow<User?> = flowOf(null)
    override fun getMusicPassport(userId: String): Flow<MusicPassport> = flowOf(MusicPassport())
    override fun getPlaylists(userId: String): Flow<List<Playlist>> = flowOf(emptyList())
    override fun getReviews(userId: String): Flow<List<Review>> = flowOf(emptyList())
    override fun getBadges(userId: String): Flow<List<Badge>> = flowOf(emptyList())
    override fun getFriends(userId: String): Flow<List<User>> = flowOf(emptyList())
    override fun getFollowers(userId: String): Flow<List<User>> = flowOf(emptyList())
    override fun getFollowing(userId: String): Flow<List<User>> = flowOf(emptyList())
    override fun getTasteMatches(limit: Int): Flow<List<TasteMatch>> = flowOf(emptyList())

    override suspend fun updateProfile(displayName: String, bio: String, country: String) {
        try { api.updateProfile(com.echoid.app.data.remote.dto.UpdateProfileRequest(displayName, bio, country)) } catch (_: Exception) {}
    }

    override suspend fun updateAvatar(avatarUrl: String) {
        try { api.updateProfile(com.echoid.app.data.remote.dto.UpdateProfileRequest(avatarUrl = avatarUrl)) } catch (_: Exception) {}
    }

    override suspend fun updateBanner(bannerUrl: String) {
        try { api.updateProfile(com.echoid.app.data.remote.dto.UpdateProfileRequest(bannerUrl = bannerUrl)) } catch (_: Exception) {}
    }

    override suspend fun togglePrivacy() {}
    override suspend fun followUser(userId: String) { try { api.followUser(userId) } catch (_: Exception) {} }
    override suspend fun unfollowUser(userId: String) { try { api.unfollowUser(userId) } catch (_: Exception) {} }
}