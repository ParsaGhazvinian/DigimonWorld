package com.example.digimonworld

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.digimonworld.model.Digimon
import com.example.digimonworld.repository.DigimonRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DigimonListViewModel(
    private val api: DigimonRepository = DigimonRepository()
) : ViewModel() {
    private val _state = MutableStateFlow(DigimonListState())
    val state = _state.asStateFlow()
    private val _event = MutableSharedFlow<DigimonListEvent>()
    val event = _event.asSharedFlow()

    private var originalDigimons = emptyList<Digimon>()
    fun onIntent(intent: DigimonListIntent) {
        when (intent) {
            DigimonListIntent.LoadDigimons -> {
                loadDigimons()
            }
            is DigimonListIntent.SelectDigimon -> {
                viewModelScope.launch {
                    _event.emit(
                        DigimonListEvent.NavigateToDetails(intent.name)
                    )
                }
            }
            is DigimonListIntent.SortDigimons -> {
                sortDigimons(intent.sortType)
            }
        }
    }
    private fun loadDigimons() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                    error = null
                )
            }

            try {
                val result = api.getAllDigimons()
                originalDigimons = result
                _state.update {
                    it.copy(
                        digimons = result,
                        error = null
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        error = e.message
                    )
                }
            } finally {
                _state.update {
                    it.copy(
                        isLoading = false,
                    )
                }
            }

        }

    }
    private fun sortDigimons(sortType: SortType) {
        val sortedList = when (sortType) {
            SortType.DEFAULT -> {
                originalDigimons
            }
            SortType.LEVEL_ASC -> {
                originalDigimons.sortedBy {
                    levelValue(it.level)
                }
            }
            SortType.LEVEL_DESC -> {
                originalDigimons.sortedByDescending {
                    levelValue(it.level)
                }
            }
        }
        _state.update {
            it.copy(
                digimons = sortedList,
                sortType = sortType
            )
        }
    }
    private fun levelValue(level: String): Int {
        return when(level) {
            "Fresh" -> 0
            "In Training" -> 1
            "Training" -> 2
            "Rookie" -> 3
            "Armor" -> 4
            "Champion" -> 5
            "Ultimate" -> 6
            "Mega" -> 7
            else -> Int.MAX_VALUE
        }
    }
}