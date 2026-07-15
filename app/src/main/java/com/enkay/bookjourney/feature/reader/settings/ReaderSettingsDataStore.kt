package com.enkay.bookjourney.feature.reader.settings

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import com.enkay.bookjourney.feature.reader.theme.ReaderPreferences
import com.enkay.bookjourney.feature.reader.theme.ReaderTheme
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class ReaderSettingsDataStore @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {


    private val FONT_SCALE =
        floatPreferencesKey("font_scale")


    private val THEME =
        stringPreferencesKey("reader_theme")


    val settings: Flow<ReaderPreferences> =

        dataStore.data.map { preferences ->

            ReaderPreferences(

                fontScale =
                    preferences[FONT_SCALE] ?: 1f,


                theme =
                    ReaderTheme.valueOf(
                        preferences[THEME]
                            ?: ReaderTheme.PAPER.name
                    )

            )

        }



    suspend fun save(
        settings: ReaderPreferences
    ) {

        dataStore.edit { preferences ->

            preferences[FONT_SCALE] =
                settings.fontScale


            preferences[THEME] =
                settings.theme.name

        }

    }

}