package com.echoid.app.domain.model

data class TasteMatch(
    val userId: String,
    val username: String,
    val displayName: String,
    val avatarUrl: String = "",
    val matchPercent: Float,
    val mutualArtists: List<Artist> = emptyList(),
    val mutualAlbums: List<Album> = emptyList(),
    val mutualSongs: List<Song> = emptyList(),
    val mutualCount: Int = 0
)

data class FriendActivity(
    val userId: String,
    val username: String,
    val avatarUrl: String = "",
    val songTitle: String,
    val artistName: String,
    val albumArtUrl: String = "",
    val action: String = "listened to",
    val timestamp: Long = System.currentTimeMillis()
)

data class Notification(
    val id: String,
    val type: NotificationType,
    val title: String,
    val body: String,
    val avatarUrl: String = "",
    val isRead: Boolean = false,
    val actionUrl: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

enum class NotificationType {
    FRIEND_ACTIVITY, NEW_FOLLOWER, REPLY, MENTION, NEW_RELEASE, CONCERT_ALERT, ACHIEVEMENT, AI_INSIGHT, SYSTEM
}

data class Review(
    val id: String,
    val userId: String,
    val username: String,
    val userAvatar: String = "",
    val targetType: ReviewTarget,
    val targetId: String,
    val targetTitle: String,
    val targetArtworkUrl: String = "",
    val rating: Float,
    val content: String,
    val images: List<String> = emptyList(),
    val likes: Int = 0,
    val comments: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)

enum class ReviewTarget { ALBUM, SONG, ARTIST, EP, SINGLE, CONCERT }

data class Message(
    val id: String,
    val chatId: String,
    val senderId: String,
    val senderName: String,
    val senderAvatar: String = "",
    val content: String,
    val type: MessageType = MessageType.TEXT,
    val mediaUrl: String = "",
    val isRead: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

enum class MessageType { TEXT, VOICE, IMAGE, SONG, ALBUM, PLAYLIST, AI_RECOMMENDATION }

data class Chat(
    val id: String,
    val otherUserId: String,
    val otherUsername: String,
    val otherAvatar: String = "",
    val lastMessage: String = "",
    val lastMessageTime: Long = 0,
    val unreadCount: Int = 0,
    val isOnline: Boolean = false
)

data class Community(
    val id: String,
    val name: String,
    val description: String,
    val artworkUrl: String = "",
    val type: CommunityType,
    val memberCount: Int = 0,
    val postCount: Int = 0,
    val isJoined: Boolean = false,
    val isOwner: Boolean = false,
    val tags: List<String> = emptyList(),
    val createdAt: Long = System.currentTimeMillis()
)

enum class CommunityType { ARTIST, GENRE, COUNTRY, ALBUM_CLUB, GENERAL }

data class StatPeriod(
    val label: String,
    val scrobbles: Int,
    val listeningMs: Long,
    val uniqueArtists: Int,
    val uniqueSongs: Int
)