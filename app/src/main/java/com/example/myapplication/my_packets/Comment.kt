package com.example.myapplication.my_packets

import kotlinx.serialization.Serializable

@Serializable
data class Comment(
    val id: Int,
    val username: String,
    val text: String,
    val isYour: Boolean = false
)
