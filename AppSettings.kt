package com.zinlifeos.app.settings

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.settingsStore by preferencesDataStore(name = "zin_settings")

class AppSettings(private val context: Context) {
    private val themeKey = stringPreferencesKey("theme")
    private val languageKey = stringPreferencesKey("language")
    private val notificationsKey = booleanPreferencesKey("notifications_enabled")

    val theme: Flow<String> = context.settingsStore.data.map { it[themeKey] ?: "SYSTEM" }
    val language: Flow<String> = context.settingsStore.data.map { it[languageKey] ?: "HINDI_ENGLISH" }
    val notificationsEnabled: Flow<Boolean> = context.settingsStore.data.map { it[notificationsKey] ?: true }

    suspend fun setTheme(value: String) { context.settingsStore.edit { it[themeKey] = value } }
    suspend fun setLanguage(value: String) { context.settingsStore.edit { it[languageKey] = value } }
    suspend fun setNotificationsEnabled(value: Boolean) { context.settingsStore.edit { it[notificationsKey] = value } }
}
