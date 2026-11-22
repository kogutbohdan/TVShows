package com.example.myapplication.view_models

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import com.example.myapplication.my_storege.Storege
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class SelectedViewModel(app: Application): AndroidViewModel(app) {
    private val storege= Storege(app)

    var selectedShows by mutableStateOf<List<Int>>(emptyList())
        private set

    init{
        viewModelScope.launch {
            storege.ids.collect {
                selectedShows=it
            }
        }
    }


    fun addSelectedShow(id:Int){
        viewModelScope.launch {
            storege.setSelectedTvShows((selectedShows)+id)
        }
    }

    fun removeSelectedShow(id:Int){
        viewModelScope.launch{
            storege.setSelectedTvShows(selectedShows.filter{it!=id})
        }
    }

}