package com.echoid.app.domain.repository

import com.echoid.app.domain.model.*
import kotlinx.coroutines.flow.Flow

interface MusicRepository {
    fun getListeningHistory(limit: Int = 50): Flow<List<Song>>
    fun getRecentlyPlayed(limit: Int = 20): Flow<List<Song>>
    fun getTopSongs(period: String = "week", limit: Int = 10): Flow<List<Song>>
    fun getTopArtists(period: String = "week", limit: Int = 10): Flow<List<Artist>>
    fun getTopAlbums(period: String = "week", limit: Int = 10): Flow<List<Album>>
    fun getDailyInsight(): Flow<DailyInsight>
    fun getRecommendations(limit: Int = 20): Flow<List<Song>>
    fun getNewReleases(): Flow<List<Album>>
    fun searchSongs(query: String, limit: Int = 20): Flow<List<Song>>
    fun searchArtists(query: String, limit: Int = 20): Flow<List<Artist>>
    fun searchAlbums(query: String, limit: Int = 20): Flow<List<Album>>
    fun getSongById(id: String): Flow<Song?>
    fun getArtistById(id: String): Flow<Artist?>
    fun getAlbumById(id: String): Flow<Album?>
    suspend fun scrobble(song: Song)
    suspend fun likeSong(songId: String)
    suspend fun unlikeSong(songId: String)
}

data class DailyInsight(
    val totalScrobbles: Int = 0,
    val totalMinutes: Int = 0,
    val topGenre: String = "",
    val topArtist: String = "",
    val moodDescription: String = "",
    val streakDays: Int = 0,
    val newDiscoveries: Int = 0
)