package com.example.deliveryapp.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class DataStoreRepository @Inject constructor(
    private val dataStore: DataStore<Preferences>
){
    val BOARDING_VIEWED = booleanPreferencesKey("boarding_viewed")
    val USER_LOGGED_IN = booleanPreferencesKey("user_logged_in")
    val USER_SKIPPED = booleanPreferencesKey("user_skipped")

    suspend fun setUserLoggedIn(isLoggedIn: Boolean){
      dataStore.edit { pref ->
          pref[USER_LOGGED_IN] = isLoggedIn
      }
    }

    fun getUserLoggedIn(): Flow<Boolean>{
        return dataStore.data.map { pref ->
            pref[booleanPreferencesKey(USER_LOGGED_IN.toString())] ?: false
        }
    }

    suspend fun setBoardingViewed(isViewed: Boolean){
        dataStore.edit { pref ->
            pref[booleanPreferencesKey(BOARDING_VIEWED.toString())] = isViewed
        }
    }

    fun getBoardingViewed(): Flow<Boolean>{
        return dataStore.data.map { pref ->
            pref[BOARDING_VIEWED] ?: false
        }
    }

    suspend fun setUserSkipped(isSkipped: Boolean){
        dataStore.edit { pref ->
            pref[booleanPreferencesKey(USER_SKIPPED.toString())] = isSkipped
        }
    }

    fun getUserSkipped(): Flow<Boolean>{
        return dataStore.data.map { pref ->
            pref[booleanPreferencesKey(USER_SKIPPED.toString())] ?: false
        }
    }
}