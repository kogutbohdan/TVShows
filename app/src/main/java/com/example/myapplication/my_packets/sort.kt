package com.example.myapplication.my_packets

import android.util.Log


fun sort(list: List<Show>?, sortingType: String?): List<Show>? {
    list?.forEach {
        Log.d(
            "R8_DEBUG",
            "${it.name}: rating=${it.rating}, average=${it.rating?.average}"
        )
    }
    return when(sortingType){
        "rating"->list?.sortedByDescending { it.rating.average }
        "date"->list?.sortedByDescending { it.premiered }
        "date_old"->list?.sortedBy { it.premiered }
        else -> list?.sortedBy { it.name }
    }
}