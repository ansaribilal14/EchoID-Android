package com.echoid.app.domain.model

data class MusicPassport(
    val totalListeningMs: Long = 0,
    val totalScrobbles: Long = 0,
    val countriesExplored: Int = 0,
    val languagesExplored: Int = 0,
    val genresExplored: Int = 0,
    val uniqueArtists: Int = 0,
    val uniqueAlbums: Int = 0,
    val firstScrobbleDate: String = "",
    val latestScrobbleDate: String = "",
    val longestStreak: Int = 0,
    val topDecade: String = "",
    val topDiscoveryYear: Int = 0,
    val topCountries: List<CountryStat> = emptyList(),
    val topGenres: List<GenreStat> = emptyList(),
    val topLanguages: List<LanguageStat> = emptyList(),
    val rareArtists: List<Artist> = emptyList()
)

data class CountryStat(
    val country: String,
    val count: Int,
    val percentage: Float
)

data class GenreStat(
    val genre: String,
    val count: Int,
    val percentage: Float
)

data class LanguageStat(
    val language: String,
    val count: Int,
    val percentage: Float
)