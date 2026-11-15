package com.example.myapplication.view_models

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.lifecycle.ViewModel
import com.example.myapplication.my_packets.Show

class CardsViewModel : ViewModel() {
    var cardsState by  mutableStateOf(CardsState())
        private set

    fun setCardsState(shows : List<Show>?=null, filter:String?=null, search:Boolean?=null,isShowsNull: Boolean=false){
        cardsState = cardsState.copy(
            shows = shows ?: if(isShowsNull) shows else cardsState.shows,
            filter = filter ?: cardsState.filter,
            search=search ?: cardsState.search
        )
    }
}