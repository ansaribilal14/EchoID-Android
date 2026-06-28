package com.echoid.app.data.local.database.dao

import androidx.room.*
import com.echoid.app.data.local.database.entity.AlbumEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AlbumDao {
    @Query("SELECT * FROM albums ORDER BY rating DESC LIMIT :limit")
    fun getTopAlbums(limit: Int = 10): Flow<List<AlbumEntity>>

    @Query("SELECT * FROM albums WHERE id = :id")
    fun getAlbumById(id: String): Flow<AlbumEntity?>

    @Query("SELECT * FROM albums WHERE isLiked = 1 ORDER BY addedAt DESC")
    fun getLikedAlbums(): Flow<List<AlbumEntity>>

    @Query("SELECT * FROM albums WHERE title LIKE '%' || :query || '%' OR artistName LIKE '%' || :query || '%' LIMIT :limit")
    fun searchAlbums(query: String, limit: Int = 20): Flow<List<AlbumEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlbum(album: AlbumEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlbums(albums: List<AlbumEntity>)

    @Query("UPDATE albums SET isLiked = NOT isLiked WHERE id = :albumId")
    suspend fun toggleLike(albumId: String)
}