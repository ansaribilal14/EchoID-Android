package com.echoid.app.data.repository

import com.echoid.app.data.local.database.dao.UserDao
import com.echoid.app.data.local.database.entity.UserEntity
import com.echoid.app.data.remote.api.EchoIDApi
import com.echoid.app.data.remote.dto.LoginRequest
import com.echoid.app.data.remote.dto.RegisterRequest
import com.echoid.app.domain.model.User
import com.echoid.app.domain.repository.AuthRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val userDao: UserDao,
    private val api: EchoIDApi
) : AuthRepository {

    override val currentUser: Flow<User?> = userDao.getCurrentUser().map { it?.toDomain() }
    override val isAuthenticated: Flow<Boolean> = userDao.getCurrentUser().map { it != null }

    override suspend fun login(email: String, password: String): Result<User> {
        return try {
            val response = api.login(LoginRequest(email, password))
            val entity = response.user.toEntity(response.accessToken, response.refreshToken)
            userDao.insertUser(entity)
            Result.success(entity.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun register(username: String, email: String, password: String): Result<User> {
        return try {
            val response = api.register(RegisterRequest(username, email, password))
            val entity = response.user.toEntity(response.accessToken, response.refreshToken)
            userDao.insertUser(entity)
            Result.success(entity.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun loginWithGoogle(idToken: String): Result<User> {
        return try {
            val response = api.loginWithGoogle(com.echoid.app.data.remote.dto.TokenRequest(idToken))
            val entity = response.user.toEntity(response.accessToken, response.refreshToken)
            userDao.insertUser(entity)
            Result.success(entity.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun loginWithGitHub(code: String): Result<User> {
        return try {
            val response = api.loginWithGitHub(com.echoid.app.data.remote.dto.TokenRequest(code))
            val entity = response.user.toEntity(response.accessToken, response.refreshToken)
            userDao.insertUser(entity)
            Result.success(entity.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun logout() { userDao.clearAll() }

    override suspend fun deleteAccount() {
        try { /* api call */ } catch (_: Exception) {}
        userDao.clearAll()
    }
}

private fun com.echoid.app.data.remote.dto.UserDto.toEntity(accessToken: String, refreshToken: String) = UserEntity(
    id = id, username = username, displayName = displayName, email = email,
    avatarUrl = avatarUrl, bannerUrl = bannerUrl, bio = bio, country = country,
    isPublic = isPublic, isVerified = isVerified, followerCount = followerCount,
    followingCount = followingCount, totalScrobbles = totalScrobbles,
    totalListeningMs = totalListeningMs, level = level, xp = xp,
    currentStreak = currentStreak, longestStreak = longestStreak,
    accessToken = accessToken, refreshToken = refreshToken
)

private fun UserEntity.toDomain() = User(
    id = id, username = username, displayName = displayName, email = email,
    avatarUrl = avatarUrl, bannerUrl = bannerUrl, bio = bio, country = country,
    isPublic = isPublic, isVerified = isVerified, followerCount = followerCount,
    followingCount = followingCount, totalScrobbles = totalScrobbles,
    totalListeningMs = totalListeningMs, level = level, xp = xp,
    currentStreak = currentStreak, longestStreak = longestStreak
)