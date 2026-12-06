package com.duemate.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.duemate.core.network.AccessTokenProvider
import com.duemate.domain.model.UserSession
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class SessionLocalDataSource(
    private val dataStore: DataStore<Preferences>,
) : AccessTokenProvider {
    fun observeSession(): Flow<UserSession?> = dataStore.data.map { preferences ->
        val token = preferences[Keys.ACCESS_TOKEN] ?: return@map null
        UserSession(
            accessToken = token,
            userName = preferences[Keys.USER_NAME].orEmpty(),
            email = preferences[Keys.EMAIL].orEmpty(),
        )
    }

    suspend fun save(session: UserSession) {
        dataStore.edit { preferences ->
            preferences[Keys.ACCESS_TOKEN] = session.accessToken
            preferences[Keys.USER_NAME] = session.userName
            preferences[Keys.EMAIL] = session.email
        }
    }

    suspend fun clear() {
        dataStore.edit { preferences ->
            preferences.remove(Keys.ACCESS_TOKEN)
            preferences.remove(Keys.USER_NAME)
            preferences.remove(Keys.EMAIL)
        }
    }

    override suspend fun accessToken(): String? =
        dataStore.data.first()[Keys.ACCESS_TOKEN]

    private object Keys {
        val ACCESS_TOKEN = stringPreferencesKey("access_token")
        val USER_NAME = stringPreferencesKey("user_name")
        val EMAIL = stringPreferencesKey("email")
    }
}
