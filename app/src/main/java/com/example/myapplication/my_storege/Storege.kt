package com.example.myapplication.my_storege

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json
import kotlin.collections.emptyList


private val Context.dataStorege by preferencesDataStore(
    name="settings"
)

class Storege(private val context: Context) {
    private val SORTING_TYPE= stringPreferencesKey("sorting_type")
    private val IDS_SELECTED_TVSHOWS= stringPreferencesKey("ids_selected_twshows")
    val sortingType: Flow<String> = context.dataStorege.data.map{ prefs->
        prefs[SORTING_TYPE] ?: "rating"
    }
    val ids: Flow<List<Int>> = context.dataStorege.data.map{prefs->
        prefs[IDS_SELECTED_TVSHOWS]?.let{
            Json.decodeFromString<List<Int>>(it)
        }?: emptyList()
    }

    suspend fun setSortingType(value: String){
        context.dataStorege.edit {prefs ->
            prefs[SORTING_TYPE]=value
        }
    }

    suspend fun setSelectedTvShows(idsList: List<Int>) {
        context.dataStorege.edit { prefs ->
            prefs[IDS_SELECTED_TVSHOWS] = Json.encodeToString(idsList)
        }
    }
}