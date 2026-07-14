package com.example.digimonworld.navigation

import kotlinx.serialization.Serializable

@Serializable
object DigimonListRoute

@Serializable
data class DigimonDetailRoute(
    val name: String
)