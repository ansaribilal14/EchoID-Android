package com.echoid.app

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class EchoIDApp : Application(), Configuration.Provider {

    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()

    override fun onCreate() {
        super.onCreate()
        createNotificationChannels()
    }

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channels = listOf(
                NotificationChannel(
                    CHANNEL_SCROBBLE,
                    "Scrobbling",
                    NotificationManager.IMPORTANCE_LOW
                ).apply { description = "Background scrobble notifications" },
                NotificationChannel(
                    CHANNEL_SOCIAL,
                    "Social",
                    NotificationManager.IMPORTANCE_DEFAULT
                ).apply { description = "Friend activity, messages, and mentions" },
                NotificationChannel(
                    CHANNEL_MUSIC,
                    "Music Updates",
                    NotificationManager.IMPORTANCE_DEFAULT
                ).apply { description = "New releases and concert alerts" },
                NotificationChannel(
                    CHANNEL_ACHIEVEMENT,
                    "Achievements",
                    NotificationManager.IMPORTANCE_DEFAULT
                ).apply { description = "Badges, levels, and milestones" }
            )

            val notificationManager = getSystemService(NotificationManager::class.java)
            notificationManager.createNotificationChannels(channels)
        }
    }

    companion object {
        const val CHANNEL_SCROBBLE = "scrobble"
        const val CHANNEL_SOCIAL = "social"
        const val CHANNEL_MUSIC = "music"
        const val CHANNEL_ACHIEVEMENT = "achievement"
    }
}