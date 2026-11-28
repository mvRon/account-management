package com.ronm.accountmanagement.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

val FOLLOWED_IDS_KEY = stringSetPreferencesKey("followed_ids")
val Context.dataStore by preferencesDataStore(name = "settings")

suspend fun toggleFollowed(context: Context, id: Int) {
    context.dataStore.edit { data ->
        val oldInstance = (data[FOLLOWED_IDS_KEY] ?: emptySet())
            .mapNotNull { it.toIntOrNull() }
            .toSet()
        val newInstance = if (id in oldInstance) oldInstance - id else oldInstance + id
        data[FOLLOWED_IDS_KEY] = newInstance.map { it.toString() }.toSet()
    }
}