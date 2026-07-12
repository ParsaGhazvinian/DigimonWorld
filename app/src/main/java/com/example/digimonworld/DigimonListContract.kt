package com.example.digimonworld

import com.example.digimonworld.model.Digimon

sealed interface DigimonListIntent {
    data object LoadDigimons : DigimonListIntent

    data class SelectDigimon(
        val name: String
    ) : DigimonListIntent
}

data class DigimonListState(
    val isLoading: Boolean = false,
    val digimons: List<Digimon> = emptyList(),
    val error: String? = null
)

sealed interface DigimonListEvent {
    data class NavigateToDetails(
        val name: String
    ) : DigimonListEvent
}