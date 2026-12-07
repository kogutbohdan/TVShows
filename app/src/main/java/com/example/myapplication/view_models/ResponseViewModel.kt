package com.example.myapplication.view_models

import android.util.Log
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewModelScope
import com.example.myapplication.my_packets.RetrofitInstance
import com.example.myapplication.my_packets.Show
import com.example.myapplication.my_packets.sort
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.drop
import retrofit2.HttpException
import java.io.IOException

class ResponseViewModel: ViewModel() {
    var responseState: ResponseState by mutableStateOf(ResponseState())
        private set
    private val searchFlow = MutableStateFlow("")

    val searchState=searchFlow.asStateFlow()

    init{
        reloadShows()
        viewModelScope.launch {
            searchFlow
                .drop(1)
                .debounce(500)
                .distinctUntilChanged()
                .collect {
                    reloadShows()
                }
        }
    }


    fun setSearch(text: String){
        searchFlow.value=text
    }

    fun reloadShows(onComplete:()-> Unit={}){
        responseState= responseState.copy(
            response = null,
            error = null
        )
        viewModelScope.launch {
            try{
                if(searchFlow.value.isBlank())
                    responseState= responseState.copy(response = RetrofitInstance.api.getShows(), sorting = true)
                else {
                    val showResponses = RetrofitInstance.api.serchShows(searchFlow.value)
                    val shows=mutableListOf<Show>()
                    for (showResponse in showResponses){
                        shows.add(showResponse.show)
                    }
                    responseState = responseState.copy(response = shows, sorting = false)
                }
                Log.e("R8_TEST", "name=${responseState.response?.firstOrNull()?.name}")
                Log.e("R8_TEST", "rating=${responseState.response?.firstOrNull()?.rating}")
            }catch(e: IOException){
                Log.e("TVSHOWS", "ERROR", e)
                responseState= responseState.copy(
                    response = null,
                    error = "Немає підключення до інтернету"
                )
            }catch(e: HttpException){
                responseState= responseState.copy(
                    response = null,
                    error = "Невдалося завантажити серіали спробуйте пізніше"
                )
            }finally {
                onComplete()
            }
        }
    }
    fun resort(sortingType: String?){
        if (responseState.sorting)
            responseState=responseState.copy(response=sort(responseState.response, sortingType = sortingType))
    }
}