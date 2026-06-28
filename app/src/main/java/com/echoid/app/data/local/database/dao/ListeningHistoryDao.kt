package com.echoid.app.data.local.database.dao

import androidx.room.*
import com.echoid.app.data.local.database.entity.ListeningHistoryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ListeningHistoryDao {
    @Query("SELECT * FROM listening_history ORDER BY scrobbledAt DESC LIMIT :limit")
    fun getRecentHistory(limit: Int = 50): Flow<List<ListeningHistoryEntity>>

    @Query("SELECT * FROM listening_history WHERE scrobbledAt BETWEEN :start AND :end ORDER BY scrobbledAt DESC")
    fun getHistoryInRange(start: Long, end: Long): Flow<List<ListeningHistoryEntity>>

    @Query("SELECT COUNT(*) FROM listening_history WHERE isScrobbled = 1 AND scrobbledAt BETWEEN :start AND :end")
    fun getScrobbleCountInRange(start: Long, end: Long): Flow<Int>

    @Query("SELECT artistName, COUNT(*) as count FROM listening_history WHERE isScrobbled = 1 AND scrobbledAt BETWEEN :start AND :end GROUP BY artistName ORDER BY count DESC LIMIT :limit")
    fun getTopArtistsInRange(start: Long, end: Long, limit: Int = 10): Flow<List<ArtistCount>>

    @Query("SELECT songTitle, artistName, COUNT(*) as count FROM listening_history WHERE isScrobbled = 1 AND scrobbledAt BETWEEN :start AND :end GROUP BY songId ORDER BY count DESC LIMIT :limit")
    fun getTopSongsInRange(start: Long, end: Long, limit: Int = 10): Flow<List<SongCount>>

    @Query("SELECT * FROM listening_history WHERE isSynced = 0")
    suspend fun getUnsyncedScrobbles(): List<ListeningHistoryEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(history: ListeningHistoryEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistoryBatch(history: List<ListeningHistoryEntity>)

    @Query("UPDATE listening_history SET isSynced = 1 WHERE id = :id")
    suspend fun markSynced(id: String)

    @Query("DELETE FROM listening_history WHERE scrobbledAt < :before")
    suspend fun deleteOlderThan(before: Long)

    data class ArtistCount(val artistName: String, val count: Int)
    data class SongCount(val songTitle: String, val artistName: String, val count: Int)
}