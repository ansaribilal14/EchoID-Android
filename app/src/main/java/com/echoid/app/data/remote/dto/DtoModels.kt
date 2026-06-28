package com.echoid.app.data.remote.dto

import com.google.gson.annotations.SerializedName

// Auth DTOs
data class LoginRequest(val email: String, val password: String)
data class RegisterRequest(val username: String, val email: String, val password: String)
data class TokenRequest(val token: String)
data class RefreshRequest(val refreshToken: String)
data class AuthResponse(
    val user: UserDto,
    val accessToken: String,
    val refreshToken: String
)

// User DTOs
data class UserDto(
    val id: String,
    val username: String,
    val displayName: String = "",
    val email: String = "",
    val avatarUrl: String = "",
    val bannerUrl: String = "",
    val bio: String = "",
    val country: String = "",
    val isPublic: Boolean = true,
    val isVerified: Boolean = false,
    val followerCount: Int = 0,
    val followingCount: Int = 0,
    val totalScrobbles: Long = 0,
    val totalListeningMs: Long = 0,
    val level: Int = 1,
    val xp: Long = 0,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val badges: List<BadgeDto> = emptyList()
)

data class BadgeDto(
    val id: String,
    val name: String,
    val description: String,
    val iconUrl: String = "",
    val rarity: String = "COMMON",
    val earnedAt: Long = 0
)

data class UpdateProfileRequest(
    val displayName: String? = null,
    val bio: String? = null,
    val country: String? = null,
    val avatarUrl: String? = null,
    val bannerUrl: String? = null,
    val isPublic: Boolean? = null
)

// Music DTOs
data class SongDto(
    val id: String,
    val title: String,
    val artistName: String,
    val artistId: String,
    val albumName: String = "",
    val albumId: String = "",
    val albumArtUrl: String = "",
    val durationMs: Long = 0,
    val genre: String = "",
    val country: String = "",
    val language: String = "",
    val releaseYear: Int = 0,
    val playCount: Int = 0,
    val isLiked: Boolean = false,
    val source: String = "SPOTIFY"
)

data class ArtistDto(
    val id: String,
    val name: String,
    val imageUrl: String = "",
    val bio: String = "",
    val genres: List<String> = emptyList(),
    val country: String = "",
    val monthlyListeners: Long = 0,
    val followerCount: Long = 0,
    val isVerified: Boolean = false,
    val isFollowed: Boolean = false
)

data class AlbumDto(
    val id: String,
    val title: String,
    val artistName: String,
    val artistId: String,
    val artworkUrl: String = "",
    val releaseDate: String = "",
    val releaseYear: Int = 0,
    val totalTracks: Int = 0,
    val genres: List<String> = emptyList(),
    val isLiked: Boolean = false,
    val rating: Float = 0f
)

// Scrobble DTOs
data class ScrobbleRequest(
    val songId: String,
    val songTitle: String,
    val artistName: String,
    val albumName: String = "",
    val albumArtUrl: String = "",
    val durationMs: Long = 0,
    val completionPercent: Float = 0f,
    val source: String = "SPOTIFY",
    val timestamp: Long = System.currentTimeMillis()
)

data class ScrobbleResponse(val success: Boolean, val scrobbleId: String)

// Stats DTOs
data class StatsResponse(
    val period: String,
    val totalScrobbles: Int,
    val totalMinutes: Int,
    val topSongs: List<SongDto>,
    val topArtists: List<ArtistDto>,
    val topAlbums: List<AlbumDto>,
    val topGenres: List<GenreCountDto>
)

data class GenreCountDto(val genre: String, val count: Int)

// Search DTOs
data class SearchResponse(
    val songs: List<SongDto> = emptyList(),
    val artists: List<ArtistDto> = emptyList(),
    val albums: List<AlbumDto> = emptyList(),
    val users: List<UserDto> = emptyList()
)

// Playlist DTOs
data class PlaylistDto(
    val id: String,
    val name: String,
    val description: String = "",
    val artworkUrl: String = "",
    val songCount: Int = 0,
    val isPublic: Boolean = true,
    val isAiGenerated: Boolean = false
)

data class CreatePlaylistRequest(
    val name: String,
    val description: String = "",
    val isPublic: Boolean = true
)

// AI DTOs
data class AiChatRequest(val message: String, val context: String = "")
data class AiChatResponse(val reply: String, val suggestions: List<String> = emptyList())
data class TasteAnalysisResponse(
    val personality: String,
    val summary: String,
    val topMoods: List<String>,
    val rareGems: List<SongDto>,
    val recommendations: List<SongDto>
)
data class GeneratePlaylistRequest(
    val prompt: String,
    val songCount: Int = 20
)

// Social DTOs
data class ActivityDto(
    val userId: String,
    val username: String,
    val avatarUrl: String = "",
    val songTitle: String,
    val artistName: String,
    val albumArtUrl: String = "",
    val action: String,
    val timestamp: Long
)

data class CommunityDto(
    val id: String,
    val name: String,
    val description: String,
    val artworkUrl: String = "",
    val type: String,
    val memberCount: Int = 0,
    val postCount: Int = 0,
    val isJoined: Boolean = false
)

data class ChatDto(
    val id: String,
    val otherUserId: String,
    val otherUsername: String,
    val otherAvatar: String = "",
    val lastMessage: String = "",
    val lastMessageTime: Long = 0,
    val unreadCount: Int = 0
)

data class MessageDto(
    val id: String,
    val chatId: String,
    val senderId: String,
    val senderName: String,
    val senderAvatar: String = "",
    val content: String,
    val type: String = "TEXT",
    val mediaUrl: String = "",
    val isRead: Boolean = false,
    val timestamp: Long
)

data class NotificationDto(
    val id: String,
    val type: String,
    val title: String,
    val body: String,
    val avatarUrl: String = "",
    val isRead: Boolean = false,
    val actionUrl: String = "",
    val timestamp: Long
)

// Common
data class GenericResponse(val success: Boolean, val message: String = "")
data class PaginatedResponse<T>(
    val items: List<T>,
    val total: Int,
    val offset: Int,
    val limit: Int
)
data class ExportResponse(val downloadUrl: String, val format: String)