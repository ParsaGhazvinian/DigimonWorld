package com.example.digimonworld

import com.example.digimonworld.model.Digimon

sealed interface DigimonDetailsIntent {
    data class LoadDigimon(
        val name: String
    ) : DigimonDetailsIntent
}

data class DigimonDetailsState(
    val isLoading: Boolean = false,
    val digimon: Digimon? = null,
    val error: String? = null
)

sealed interface DigimonDetailsEvent