package com.echoid.app.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.echoid.app.data.local.database.dao.*
import com.echoid.app.data.local.database.entity.*

@Database(
    entities = [
        SongEntity::class,
        ArtistEntity::class,
        AlbumEntity::class,
        ListeningHistoryEntity::class,
        PlaylistEntity::class,
        PlaylistItemEntity::class,
        UserEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class EchoIDDatabase : RoomDatabase() {
    abstract fun songDao(): SongDao
    abstract fun artistDao(): ArtistDao
    abstract fun albumDao(): AlbumDao
    abstract fun listeningHistoryDao(): ListeningHistoryDao
    abstract fun playlistDao(): PlaylistDao
    abstract fun userDao(): UserDao
}