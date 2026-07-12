package com.example.digimonworld.repository

import com.example.digimonworld.api.DigimonApi
import com.example.digimonworld.api.RetrofitProvider
import com.example.digimonworld.model.Digimon

class DigimonRepository(
    private val api: DigimonApi = RetrofitProvider.digimonApi
) {

    suspend fun getAllDigimons(): List<Digimon> {
        return api.getAllDigimons()
    }

    suspend fun getDigimonByName(name: String): List<Digimon> {
        return api.getDigimonByName(name)
    }
}