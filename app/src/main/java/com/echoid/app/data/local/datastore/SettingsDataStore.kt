package com.echoid.app.data.local.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class SettingsDataStore(private val context: Context) {
    companion object {
        private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "echoid_settings")

        val THEME_MODE = stringPreferencesKey("theme_mode")
        val DYNAMIC_COLORS = booleanPreferencesKey("dynamic_colors")
        val AMOLED_DARK = booleanPreferencesKey("amoled_dark")
        val LANGUAGE = stringPreferencesKey("language")
        val SCROBBLE_THRESHOLD = floatPreferencesKey("scrobble_threshold")
        val AUTO_SCROBBLE = booleanPreferencesKey("auto_scrobble")
        val NOTIFICATION_FRIEND_ACTIVITY = booleanPreferencesKey("notif_friend_activity")
        val NOTIFICATION_NEW_RELEASES = booleanPreferencesKey("notif_new_releases")
        val NOTIFICATION_ACHIEVEMENTS = booleanPreferencesKey("notif_achievements")
        val PRIVACY_PROFILE_PUBLIC = booleanPreferencesKey("privacy_public")
        val PRIVACY_SHOW_ACTIVITY = booleanPreferencesKey("privacy_show_activity")
    }

    val themeMode: Flow<String> = context.dataStore.data.map { it[THEME_MODE] ?: "system" }
    val dynamicColors: Flow<Boolean> = context.dataStore.data.map { it[DYNAMIC_COLORS] ?: true }
    val amoledDark: Flow<Boolean> = context.dataStore.data.map { it[AMOLED_DARK] ?: false }
    val language: Flow<String> = context.dataStore.data.map { it[LANGUAGE] ?: "en" }
    val scrobbleThreshold: Flow<Float> = context.dataStore.data.map { it[SCROBBLE_THRESHOLD] ?: 0.5f }
    val autoScrobble: Flow<Boolean> = context.dataStore.data.map { it[AUTO_SCROBBLE] ?: true }

    suspend fun setThemeMode(mode: String) = context.dataStore.edit { it[THEME_MODE] = mode }
    suspend fun setDynamicColors(enabled: Boolean) = context.dataStore.edit { it[DYNAMIC_COLORS] = enabled }
    suspend fun setAmoledDark(enabled: Boolean) = context.dataStore.edit { it[AMOLED_DARK] = enabled }
    suspend fun setLanguage(lang: String) = context.dataStore.edit { it[LANGUAGE] = lang }
    suspend fun setScrobbleThreshold(threshold: Float) = context.dataStore.edit { it[SCROBBLE_THRESHOLD] = threshold }
    suspend fun setAutoScrobble(enabled: Boolean) = context.dataStore.edit { it[AUTO_SCROBBLE] = enabled }
}