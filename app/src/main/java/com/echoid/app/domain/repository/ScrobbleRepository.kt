package com.echoid.app.domain.repository

import com.echoid.app.domain.model.*
import kotlinx.coroutines.flow.Flow

interface ScrobbleRepository {
    fun getStats(period: String): Flow<StatPeriod>
    fun getListeningHeatmap(year: Int): Flow<List<DayStat>>
    fun getGenreDistribution(): Flow<List<GenreStat>>
    fun getMoodDistribution(): Flow<List<MoodStat>>
    fun getArtistTimeline(): Flow<List<TimelineEntry>>
    fun getAlbumTimeline(): Flow<List<TimelineEntry>>
    fun getCountryMap(): Flow<List<CountryStat>>
    fun getLanguageDistribution(): Flow<List<LanguageStat>>
    fun getDiscoveryRate(): Flow<Float>
    fun getReplayRate(): Flow<Float>
    fun getSkipRate(): Flow<Float>
    fun getDeviceUsage(): Flow<List<DeviceStat>>
    fun getServiceUsage(): Flow<List<ServiceStat>>
    suspend fun syncScrobbles()
}

data class DayStat(
    val date: String,
    val count: Int,
    val dayOfWeek: Int
)

data class MoodStat(
    val mood: String,
    val percentage: Float,
    val count: Int
)

data class TimelineEntry(
    val label: String,
    val count: Int,
    val timestamp: Long
)

data class DeviceStat(
    val deviceName: String,
    val percentage: Float,
    val scrobbles: Int
)

data class ServiceStat(
    val service: MusicSource,
    val percentage: Float,
    val scrobbles: Int
)