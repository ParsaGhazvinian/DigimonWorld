package com.example.digimonworld.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.digimonworld.model.Digimon
import com.example.digimonworld.screen.DigimonDetailScreen
import com.example.digimonworld.screen.DigimonListScreen
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
import com.example.digimonworld.DigimonDetailsIntent
import com.example.digimonworld.DigimonDetailsViewModel
import com.example.digimonworld.DigimonListEvent
import com.example.digimonworld.DigimonListIntent
import com.example.digimonworld.DigimonListViewModel

@Composable
fun AppNavigation(
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = DigimonListRoute
    ) {
        composable<DigimonListRoute> {
            val viewModel: DigimonListViewModel = viewModel()
            val state by viewModel.state.collectAsState()
            LaunchedEffect(Unit) {
                if (state.digimons.isEmpty()) {
                    viewModel.onIntent(
                        DigimonListIntent.LoadDigimons
                    )
                }
            }
            LaunchedEffect(Unit) {
                viewModel.event.collect { event ->
                    when (event) {
                        is DigimonListEvent.NavigateToDetails -> {
                            navController.navigate(
                                DigimonDetailRoute(event.name)
                            )
                        }
                    }
                }
            }

            DigimonListScreen(
                state = state,
                onDigimonClick = { digimon ->
                    viewModel.onIntent(
                        DigimonListIntent.SelectDigimon(
                            digimon.name
                        )
                    )
                },
                onSortClick = {
                    viewModel.onIntent(
                        DigimonListIntent.SortDigimons(it)
                    )
                }
            )
        }

        composable<DigimonDetailRoute> {
            val route = it.toRoute<DigimonDetailRoute>()
            val viewModel: DigimonDetailsViewModel = viewModel()
            val state by viewModel.state.collectAsState()
            LaunchedEffect(route.name) {
                viewModel.onIntent(
                    DigimonDetailsIntent.LoadDigimon(
                        route.name
                    )
                )
            }
            state.digimon?.let { digimon ->
                DigimonDetailScreen(
                    state = state,
                    onBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}