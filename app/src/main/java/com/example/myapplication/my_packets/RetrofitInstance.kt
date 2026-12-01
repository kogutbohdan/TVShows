package com.example.myapplication.my_packets

import okhttp3.JavaNetCookieJar
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.net.CookieManager
import java.net.CookiePolicy

object RetrofitInstance {
    private val cookieManager = CookieManager().apply {
        setCookiePolicy(CookiePolicy.ACCEPT_ALL)
    }

    private val okHttpClient = OkHttpClient.Builder()
        .cookieJar(JavaNetCookieJar(cookieManager))
        .build()

    // TVMaze API
    val api: ShowApiInterface = Retrofit.Builder()
        .baseUrl("https://api.tvmaze.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ShowApiInterface::class.java)

    // Власний Python backend
    val my_api: MyBackendInterface = Retrofit.Builder()
        .baseUrl(NetworkConfig.BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(MyBackendInterface::class.java)

    fun hasCookie(): Boolean {
        val cookies = cookieManager.cookieStore.cookies
        return cookies.any { it.name == "session_id" }
    }
}