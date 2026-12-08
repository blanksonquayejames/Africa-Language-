package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "afrilingo_prefs")

data class UserPrefsState(
    val streakDays: Int = 1,
    val totalXp: Int = 0,
    val slowPlaybackDefault: Boolean = false,
    val exploredCountryCodes: Set<String> = emptySet(),
    val phpServerUrl: String = "",
    val lastSyncMessage: String = "Local-first cache active"
)

class UserPreferencesRepository(private val context: Context) {
    private object Keys {
        val STREAK_DAYS = intPreferencesKey("streak_days")
        val TOTAL_XP = intPreferencesKey("total_xp")
        val SLOW_PLAYBACK = booleanPreferencesKey("slow_playback")
        val EXPLORED_COUNTRIES = stringPreferencesKey("explored_countries")
        val PHP_SERVER_URL = stringPreferencesKey("php_server_url")
        val LAST_SYNC_MSG = stringPreferencesKey("last_sync_msg")
    }

    val userPrefs: Flow<UserPrefsState> = context.dataStore.data.map { prefs ->
        val countriesRaw = prefs[Keys.EXPLORED_COUNTRIES].orEmpty()
        val countries = if (countriesRaw.isBlank()) emptySet() else countriesRaw.split(",").toSet()
        UserPrefsState(
            streakDays = prefs[Keys.STREAK_DAYS] ?: 1,
            totalXp = prefs[Keys.TOTAL_XP] ?: 0,
            slowPlaybackDefault = prefs[Keys.SLOW_PLAYBACK] ?: false,
            exploredCountryCodes = countries,
            phpServerUrl = prefs[Keys.PHP_SERVER_URL] ?: "",
            lastSyncMessage = prefs[Keys.LAST_SYNC_MSG] ?: "Local-first cache active"
        )
    }

    suspend fun addXp(delta: Int) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.TOTAL_XP] ?: 0
            prefs[Keys.TOTAL_XP] = current + delta
        }
    }

    suspend fun markCountryExplored(isoCode: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.EXPLORED_COUNTRIES].orEmpty()
                .split(",")
                .filter { it.isNotBlank() }
                .toMutableSet()
            current.add(isoCode)
            prefs[Keys.EXPLORED_COUNTRIES] = current.joinToString(",")
        }
    }

    suspend fun setSlowPlayback(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[Keys.SLOW_PLAYBACK] = enabled
        }
    }

    suspend fun setPhpServerUrl(url: String) {
        context.dataStore.edit { prefs ->
            prefs[Keys.PHP_SERVER_URL] = url.trim()
        }
    }

    suspend fun setLastSyncMessage(message: String) {
        context.dataStore.edit { prefs ->
            prefs[Keys.LAST_SYNC_MSG] = message
        }
    }
}
