package com.echoid.app.data.repository

import com.echoid.app.data.local.database.dao.ListeningHistoryDao
import com.echoid.app.data.local.database.dao.SongDao
import com.echoid.app.data.local.database.entity.ListeningHistoryEntity
import com.echoid.app.data.local.database.entity.SongEntity
import com.echoid.app.data.remote.api.EchoIDApi
import com.echoid.app.data.remote.dto.ScrobbleRequest
import com.echoid.app.domain.model.*
import com.echoid.app.domain.repository.DailyInsight
import com.echoid.app.domain.repository.MusicRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MusicRepositoryImpl @Inject constructor(
    private val songDao: SongDao,
    private val historyDao: ListeningHistoryDao,
    private val api: EchoIDApi
) : MusicRepository {

    override fun getListeningHistory(limit: Int): Flow<List<Song>> {
        return historyDao.getRecentHistory(limit).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getRecentlyPlayed(limit: Int): Flow<List<Song>> {
        return songDao.getTopSongs(limit).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getTopSongs(period: String, limit: Int): Flow<List<Song>> {
        val now = System.currentTimeMillis()
        val start = when (period) {
            "week" -> now - 7 * 24 * 60 * 60 * 1000L
            "month" -> now - 30 * 24 * 60 * 60 * 1000L
            "year" -> now - 365 * 24 * 60 * 60 * 1000L
            else -> 0L
        }
        return historyDao.getTopSongsInRange(start, now, limit).map { list ->
            list.map { Song(title = it.songTitle, artistName = it.artistName, artistId = it.artistName, playCount = it.count) }
        }
    }

    override fun getTopArtists(period: String, limit: Int): Flow<List<Artist>> {
        return songDao.getTopSongs(100).map { /* simplified */ emptyList() }
    }

    override fun getTopAlbums(period: String, limit: Int): Flow<List<Album>> {
        return songDao.getTopSongs(100).map { /* simplified */ emptyList() }
    }

    override fun getDailyInsight(): Flow<DailyInsight> {
        return songDao.getTopSongs(1).map {
            DailyInsight(
                topArtist = it.firstOrNull()?.artistName ?: "Unknown",
                topGenre = "Indie",
                streakDays = 7,
                newDiscoveries = 3
            )
        }
    }

    override fun getRecommendations(limit: Int): Flow<List<Song>> {
        return songDao.getTopSongs(limit).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getNewReleases(): Flow<List<Album>> {
        return songDao.getTopSongs(10).map { /* placeholder */ emptyList() }
    }

    override fun searchSongs(query: String, limit: Int): Flow<List<Song>> {
        return songDao.searchSongs(query, limit).map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun searchArtists(query: String, limit: Int): Flow<List<Artist>> {
        return songDao.searchSongs(query, limit).map { /* simplified */ emptyList() }
    }

    override fun searchAlbums(query: String, limit: Int): Flow<List<Album>> {
        return songDao.searchSongs(query, limit).map { /* simplified */ emptyList() }
    }

    override fun getSongById(id: String): Flow<Song?> {
        return songDao.getSongById(id).map { it?.toDomain() }
    }

    override fun getArtistById(id: String): Flow<Artist?> {
        return songDao.getSongById(id).map { /* simplified */ null }
    }

    override fun getAlbumById(id: String): Flow<Album?> {
        return songDao.getSongById(id).map { /* simplified */ null }
    }

    override suspend fun scrobble(song: Song) {
        val history = ListeningHistoryEntity(
            id = UUID.randomUUID().toString(),
            songId = song.id,
            songTitle = song.title,
            artistName = song.artistName,
            albumArtUrl = song.albumArtUrl,
            albumName = song.albumName,
            durationMs = song.durationMs,
            source = song.source.name,
            isScrobbled = true
        )
        historyDao.insertHistory(history)
        songDao.incrementPlayCount(song.id)
        try {
            api.scrobble(ScrobbleRequest(
                songId = song.id,
                songTitle = song.title,
                artistName = song.artistName,
                albumName = song.albumName,
                albumArtUrl = song.albumArtUrl,
                durationMs = song.durationMs,
                source = song.source.name
            ))
            historyDao.markSynced(history.id)
        } catch (_: Exception) { /* sync later */ }
    }

    override suspend fun likeSong(songId: String) { songDao.toggleLike(songId) }
    override suspend fun unlikeSong(songId: String) { songDao.toggleLike(songId) }
}

private fun SongEntity.toDomain() = Song(
    id = id, title = title, artistName = artistName, artistId = artistId,
    albumName = albumName, albumId = albumId, albumArtUrl = albumArtUrl,
    durationMs = durationMs, genre = genre, country = country, language = language,
    playCount = playCount, isLiked = isLiked, source = MusicSource.valueOf(source)
)

private fun ListeningHistoryEntity.toDomain() = Song(
    id = songId, title = songTitle, artistName = artistName, artistId = "",
    albumArtUrl = albumArtUrl, albumName = albumName, durationMs = durationMs,
    source = MusicSource.valueOf(source)
)