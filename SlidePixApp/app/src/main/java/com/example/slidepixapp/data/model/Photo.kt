package com.example.slidepixapp.data.model

data class Photo(
    val id: String,
    val url: String,
    val author: String? = null,
    val likes: Int = 0
)