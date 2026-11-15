package com.example.myapplication.my_packets

import retrofit2.http.GET
import retrofit2.http.Query

interface ShowApiInterface {
    @GET("/shows")
    suspend fun getShows(): List<Show>
    @GET("/search/shows")
    suspend fun serchShows(@Query("q") query: String): List<ShowResponse>
}