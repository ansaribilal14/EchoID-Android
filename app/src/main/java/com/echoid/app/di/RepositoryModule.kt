package com.echoid.app.di

import com.echoid.app.domain.repository.AuthRepository
import com.echoid.app.domain.repository.MusicRepository
import com.echoid.app.domain.repository.ProfileRepository
import com.echoid.app.domain.repository.ScrobbleRepository
import com.echoid.app.data.repository.AuthRepositoryImpl
import com.echoid.app.data.repository.MusicRepositoryImpl
import com.echoid.app.data.repository.ProfileRepositoryImpl
import com.echoid.app.data.repository.ScrobbleRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindMusicRepository(impl: MusicRepositoryImpl): MusicRepository

    @Binds
    @Singleton
    abstract fun bindProfileRepository(impl: ProfileRepositoryImpl): ProfileRepository

    @Binds
    @Singleton
    abstract fun bindScrobbleRepository(impl: ScrobbleRepositoryImpl): ScrobbleRepository
}
