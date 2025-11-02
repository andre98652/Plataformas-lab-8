package com.example.restoguia.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private const val DATASTORE_NAME = "settings_datastore"

// Extension del Context para obtener DataStore
val Context.dataStore by preferencesDataStore(name = DATASTORE_NAME)

// Clave para el tema oscuro
private val KEY_DARK_THEME = booleanPreferencesKey("dark_theme_enabled")

class ThemeRepository(private val context: Context) {

    val isDarkTheme: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[KEY_DARK_THEME] ?: false // por defecto: Tema Claro
    }

    suspend fun setDarkTheme(enabled: Boolean) {
        context.dataStore.edit { prefs ->
            prefs[KEY_DARK_THEME] = enabled
        }
    }
}
