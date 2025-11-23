package com.example.slidepixapp.data.model

data class Comment(
    val id: String,
    val photoId: String,
    val userId: String,
    val username: String,
    val text: String,
    val timestamp: Long = System.currentTimeMillis()
)