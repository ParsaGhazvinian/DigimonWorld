package com.example.digimonworld

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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

}