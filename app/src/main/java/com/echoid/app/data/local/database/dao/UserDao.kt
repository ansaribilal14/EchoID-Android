package com.echoid.app.data.local.database.dao

import androidx.room.*
import com.echoid.app.data.local.database.entity.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Query("SELECT * FROM users LIMIT 1")
    fun getCurrentUser(): Flow<UserEntity?>

    @Query("SELECT * FROM users WHERE id = :id")
    fun getUserById(id: String): Flow<UserEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    @Update
    suspend fun updateUser(user: UserEntity)

    @Query("UPDATE users SET accessToken = :token, refreshToken = :refreshToken WHERE id = :userId")
    suspend fun updateTokens(userId: String, token: String, refreshToken: String)

    @Query("DELETE FROM users")
    suspend fun clearAll()
}