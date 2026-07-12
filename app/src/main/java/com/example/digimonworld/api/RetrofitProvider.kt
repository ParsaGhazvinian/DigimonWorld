package com.example.digimonworld.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.getValue

private const val BASE_URL = "https://digimon-api.vercel.app/"

object RetrofitProvider {
    val digimonApi: DigimonApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(DigimonApi::class.java)
    }
}