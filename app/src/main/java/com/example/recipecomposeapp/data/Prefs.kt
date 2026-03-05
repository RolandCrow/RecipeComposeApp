package com.example.recipecomposeapp.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

class Prefs(val context: Context) {

    private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "recipes")

    suspend fun saveString(key: String, value: String) {
        val prefKey = stringPreferencesKey(key)
        context.dataStore.edit { prefs ->
            prefs[prefKey] = value
        }
    }

    suspend fun getString(key: String): String? {
        val prefKey = stringPreferencesKey(key)
        return context.dataStore.data.first()[prefKey]
    }

    suspend fun saveInt(key: String, value: Int) {
        val prefsKey = intPreferencesKey(key)
        context.dataStore.edit {  prefs->
            prefs[prefsKey] = value
        }
    }

    suspend fun getInt(key: String): Int? {
        val prefKey = intPreferencesKey(key)
        return context.dataStore.data.first()[prefKey]
    }

    suspend fun getKey(key: String): Boolean {
        val prefsKey = stringPreferencesKey(key)
        return context.dataStore.data.first().contains(prefsKey)
    }
}