package com.enkay.bookjourney.data.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class SessionManager @Inject constructor(

    private val dataStore: DataStore<Preferences>

) {

    companion object {

        private val LOGGED_IN_USER =
            stringPreferencesKey("logged_in_user")

    }

    val loggedInUser: Flow<String?> =
        dataStore.data.map { preferences ->

            preferences[LOGGED_IN_USER]

        }

    suspend fun saveLoggedInUser(
        username: String
    ) {

        dataStore.edit { preferences ->

            preferences[LOGGED_IN_USER] = username

        }

    }

    suspend fun clearSession() {

        dataStore.edit { preferences ->

            preferences.remove(LOGGED_IN_USER)

        }

    }

}