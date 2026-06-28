package com.echoid.app.data.repository

import com.echoid.app.data.local.database.dao.ListeningHistoryDao
import com.echoid.app.data.remote.api.EchoIDApi
import com.echoid.app.domain.model.*
import com.echoid.app.domain.repository.DayStat
import com.echoid.app.domain.repository.DeviceStat
import com.echoid.app.domain.repository.MoodStat
import com.echoid.app.domain.repository.ScrobbleRepository
import com.echoid.app.domain.repository.ServiceStat
import com.echoid.app.domain.repository.TimelineEntry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ScrobbleRepositoryImpl @Inject constructor(
    private val historyDao: ListeningHistoryDao,
    private val api: EchoIDApi
) : ScrobbleRepository {

    override fun getStats(period: String): Flow<StatPeriod> = flowOf(
        StatPeriod(label = period, scrobbles = 0, listeningMs = 0, uniqueArtists = 0, uniqueSongs = 0)
    )

    override fun getListeningHeatmap(year: Int): Flow<List<DayStat>> = flowOf(emptyList())
    override fun getGenreDistribution(): Flow<List<GenreStat>> = flowOf(emptyList())
    override fun getMoodDistribution(): Flow<List<MoodStat>> = flowOf(emptyList())
    override fun getArtistTimeline(): Flow<List<TimelineEntry>> = flowOf(emptyList())
    override fun getAlbumTimeline(): Flow<List<TimelineEntry>> = flowOf(emptyList())
    override fun getCountryMap(): Flow<List<CountryStat>> = flowOf(emptyList())
    override fun getLanguageDistribution(): Flow<List<LanguageStat>> = flowOf(emptyList())
    override fun getDiscoveryRate(): Flow<Float> = flowOf(0.3f)
    override fun getReplayRate(): Flow<Float> = flowOf(0.5f)
    override fun getSkipRate(): Flow<Float> = flowOf(0.1f)
    override fun getDeviceUsage(): Flow<List<DeviceStat>> = flowOf(emptyList())
    override fun getServiceUsage(): Flow<List<ServiceStat>> = flowOf(emptyList())

    override suspend fun syncScrobbles() {
        val unsynced = historyDao.getUnsyncedScrobbles()
        for (item in unsynced) {
            try {
                api.scrobble(com.echoid.app.data.remote.dto.ScrobbleRequest(
                    songId = item.songId, songTitle = item.songTitle,
                    artistName = item.artistName, albumName = item.albumName,
                    albumArtUrl = item.albumArtUrl, durationMs = item.durationMs,
                    source = item.source
                ))
                historyDao.markSynced(item.id)
            } catch (_: Exception) { /* retry later */ }
        }
    }
}