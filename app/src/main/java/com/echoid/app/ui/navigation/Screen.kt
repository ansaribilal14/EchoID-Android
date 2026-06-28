package com.echoid.app.ui.navigation

sealed class Screen(val route: String) {
    // Auth
    data object Splash : Screen("splash")
    data object Onboarding : Screen("onboarding")
    data object Login : Screen("login")
    data object Register : Screen("register")

    // Main tabs
    data object Home : Screen("home")
    data object Discover : Screen("discover")
    data object Library : Screen("library")
    data object Stats : Screen("stats")
    data object AI : Screen("ai")
    data object Communities : Screen("communities")

    // Secondary
    data object Profile : Screen("profile/{userId}") {
        fun createRoute(userId: String = "me") = "profile/$userId"
    }
    data object Messages : Screen("messages")
    data object Notifications : Screen("notifications")
    data object Settings : Screen("settings")

    // Detail
    data object SongDetail : Screen("song/{songId}") {
        fun createRoute(songId: String) = "song/$songId"
    }
    data object ArtistDetail : Screen("artist/{artistId}") {
        fun createRoute(artistId: String) = "artist/$artistId"
    }
    data object AlbumDetail : Screen("album/{albumId}") {
        fun createRoute(albumId: String) = "album/$albumId"
    }
    data object PlaylistDetail : Screen("playlist/{playlistId}") {
        fun createRoute(playlistId: String) = "playlist/$playlistId"
    }
    data object ChatDetail : Screen("chat/{chatId}") {
        fun createRoute(chatId: String) = "chat/$chatId"
    }
    data object CommunityDetail : Screen("community/{communityId}") {
        fun createRoute(communityId: String) = "community/$communityId"
    }

    // Reviews
    data object WriteReview : Screen("write_review/{targetType}/{targetId}") {
        fun createRoute(targetType: String, targetId: String) = "write_review/$targetType/$targetId"
    }

    // Music Passport
    data object MusicPassport : Screen("music_passport/{userId}") {
        fun createRoute(userId: String = "me") = "music_passport/$userId"
    }

    // Search
    data object Search : Screen("search")
}