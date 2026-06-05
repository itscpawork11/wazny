package com.wazny.app.presentation.screens.settings

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

private val Context.dataStore by preferencesDataStore(name = "settings")

object PrefsKeys {
    val BIOMETRIC_ENABLED = booleanPreferencesKey("biometric_enabled")
    val THEME_MODE = stringPreferencesKey("theme_mode")
}

@HiltViewModel
class SettingsViewModel @Inject constructor(
    @ApplicationContext private val context: Context
) : ViewModel() {

    val biometricEnabled: StateFlow<Boolean> = context.dataStore.data
        .map { it[PrefsKeys.BIOMETRIC_ENABLED] ?: true }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), true)

    val themeMode: StateFlow<String> = context.dataStore.data
        .map { it[PrefsKeys.THEME_MODE] ?: "system" }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "system")

    fun setBiometricEnabled(enabled: Boolean) {
        viewModelScope.launch {
            context.dataStore.edit { it[PrefsKeys.BIOMETRIC_ENABLED] = enabled }
        }
    }

    fun setThemeMode(mode: String) {
        viewModelScope.launch {
            context.dataStore.edit { it[PrefsKeys.THEME_MODE] = mode }
        }
    }
}
