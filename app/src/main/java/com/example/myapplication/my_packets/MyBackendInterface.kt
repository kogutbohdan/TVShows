package com.example.myapplication.my_packets

import retrofit2.http.GET
import retrofit2.http.Query

interface MyBackendInterface {
    @GET("comments/")
    suspend fun getComments(
        @Query("show_id") showId: Int
    ): List<Comment>
}