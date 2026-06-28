package com.echoid.app.di

import android.content.Context
import androidx.room.Room
import com.echoid.app.data.local.database.EchoIDDatabase
import com.echoid.app.data.local.database.dao.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): EchoIDDatabase {
        return Room.databaseBuilder(
            context,
            EchoIDDatabase::class.java,
            "echoid_database"
        ).build()
    }

    @Provides
    fun provideSongDao(database: EchoIDDatabase): SongDao = database.songDao()

    @Provides
    fun provideArtistDao(database: EchoIDDatabase): ArtistDao = database.artistDao()

    @Provides
    fun provideAlbumDao(database: EchoIDDatabase): AlbumDao = database.albumDao()

    @Provides
    fun provideListeningHistoryDao(database: EchoIDDatabase): ListeningHistoryDao = database.listeningHistoryDao()

    @Provides
    fun providePlaylistDao(database: EchoIDDatabase): PlaylistDao = database.playlistDao()

    @Provides
    fun provideUserDao(database: EchoIDDatabase): UserDao = database.userDao()
}