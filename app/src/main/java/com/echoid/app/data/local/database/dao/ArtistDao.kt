package com.echoid.app.data.local.database.dao

import androidx.room.*
import com.echoid.app.data.local.database.entity.ArtistEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ArtistDao {
    @Query("SELECT * FROM artists ORDER BY monthlyListeners DESC LIMIT :limit")
    fun getTopArtists(limit: Int = 10): Flow<List<ArtistEntity>>

    @Query("SELECT * FROM artists WHERE id = :id")
    fun getArtistById(id: String): Flow<ArtistEntity?>

    @Query("SELECT * FROM artists WHERE isFollowed = 1 ORDER BY name ASC")
    fun getFollowedArtists(): Flow<List<ArtistEntity>>

    @Query("SELECT * FROM artists WHERE name LIKE '%' || :query || '%' LIMIT :limit")
    fun searchArtists(query: String, limit: Int = 20): Flow<List<ArtistEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArtist(artist: ArtistEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArtists(artists: List<ArtistEntity>)

    @Query("UPDATE artists SET isFollowed = NOT isFollowed WHERE id = :artistId")
    suspend fun toggleFollow(artistId: String)
}