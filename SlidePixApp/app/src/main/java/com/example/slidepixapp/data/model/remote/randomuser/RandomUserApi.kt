package com.example.slidepixapp.data.model.remote.randomuser

import retrofit2.http.GET

interface RandomUserApi {

    @GET("api/")
    suspend fun getRandomUser(): RandomUserResponse
}