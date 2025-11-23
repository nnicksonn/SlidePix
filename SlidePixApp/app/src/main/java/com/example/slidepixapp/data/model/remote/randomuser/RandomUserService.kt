package com.example.slidepixapp.data.model.remote.randomuser

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RandomUserService {

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://randomuser.me/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val api: RandomUserApi = retrofit.create(RandomUserApi::class.java)
}