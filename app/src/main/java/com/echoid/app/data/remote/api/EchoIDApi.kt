package com.echoid.app.data.remote.api

import com.echoid.app.data.remote.dto.*
import retrofit2.http.*

interface EchoIDApi {

    // Auth
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): AuthResponse

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): AuthResponse

    @POST("auth/google")
    suspend fun loginWithGoogle(@Body request: TokenRequest): AuthResponse

    @POST("auth/github")
    suspend fun loginWithGitHub(@Body request: TokenRequest): AuthResponse

    @POST("auth/refresh")
    suspend fun refreshToken(@Body request: RefreshRequest): AuthResponse

    // Users
    @GET("users/me")
    suspend fun getCurrentUser(): UserDto

    @GET("users/{id}")
    suspend fun getUserById(@Path("id") id: String): UserDto

    @PUT("users/me")
    suspend fun updateProfile(@Body request: UpdateProfileRequest): UserDto

    @POST("users/{id}/follow")
    suspend fun followUser(@Path("id") id: String): GenericResponse

    @DELETE("users/{id}/follow")
    suspend fun unfollowUser(@Path("id") id: String): GenericResponse

    // Scrobbling
    @POST("scrobble")
    suspend fun scrobble(@Body request: ScrobbleRequest): ScrobbleResponse

    @GET("history")
    suspend fun getHistory(
        @Query("limit") limit: Int = 50,
        @Query("offset") offset: Int = 0
    ): PaginatedResponse<SongDto>

    @GET("history/stats")
    suspend fun getStats(
        @Query("period") period: String = "week"
    ): StatsResponse

    // Music
    @GET("songs/{id}")
    suspend fun getSong(@Path("id") id: String): SongDto

    @GET("artists/{id}")
    suspend fun getArtist(@Path("id") id: String): ArtistDto

    @GET("albums/{id}")
    suspend fun getAlbum(@Path("id") id: String): AlbumDto

    // Search
    @GET("search")
    suspend fun search(
        @Query("q") query: String,
        @Query("type") type: String = "all",
        @Query("limit") limit: Int = 20
    ): SearchResponse

    // Recommendations
    @GET("recommendations")
    suspend fun getRecommendations(
        @Query("limit") limit: Int = 20
    ): List<SongDto>

    // Playlists
    @GET("playlists")
    suspend fun getPlaylists(): List<PlaylistDto>

    @POST("playlists")
    suspend fun createPlaylist(@Body request: CreatePlaylistRequest): PlaylistDto

    // AI
    @POST("ai/chat")
    suspend fun aiChat(@Body request: AiChatRequest): AiChatResponse

    @POST("ai/analyze-taste")
    suspend fun analyzeTaste(): TasteAnalysisResponse

    @POST("ai/generate-playlist")
    suspend fun generatePlaylist(@Body request: GeneratePlaylistRequest): PlaylistDto

    // Friends
    @GET("friends/taste-matches")
    suspend fun getTasteMatches(@Query("limit") limit: Int = 10): List<UserDto>

    @GET("friends/activity")
    suspend fun getFriendActivity(@Query("limit") limit: Int = 20): List<ActivityDto>

    // Communities
    @GET("communities")
    suspend fun getCommunities(
        @Query("type") type: String? = null,
        @Query("limit") limit: Int = 20
    ): List<CommunityDto>

    // Messages
    @GET("chats")
    suspend fun getChats(): List<ChatDto>

    @GET("chats/{id}/messages")
    suspend fun getMessages(
        @Path("id") chatId: String,
        @Query("limit") limit: Int = 50
    ): List<MessageDto>

    // Notifications
    @GET("notifications")
    suspend fun getNotifications(
        @Query("limit") limit: Int = 50
    ): List<NotificationDto>

    // Export
    @GET("export/listening-history")
    suspend fun exportListeningHistory(@Query("format") format: String = "json"): ExportResponse
}