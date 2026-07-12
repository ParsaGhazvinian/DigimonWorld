package com.example.digimonworld.api

import com.example.digimonworld.model.Digimon
import retrofit2.http.GET
import retrofit2.http.Path

interface DigimonApi {

    @GET("api/digimon")
    suspend fun getAllDigimons(): List<Digimon>

    @GET("api/digimon/name/{name}")
    suspend fun getDigimonByName(
        @Path("name") name: String,
    ): List<Digimon>
}