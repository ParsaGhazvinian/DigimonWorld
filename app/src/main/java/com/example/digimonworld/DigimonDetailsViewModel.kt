package com.example.digimonworld

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.digimonworld.repository.DigimonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DigimonDetailsViewModel(
    private val api: DigimonRepository = DigimonRepository()
) : ViewModel() {
    private val _state = MutableStateFlow(
        DigimonDetailsState()
    )
    val state = _state.asStateFlow()

    fun onIntent(intent: DigimonDetailsIntent) {
        when (intent) {
            is DigimonDetailsIntent.LoadDigimon -> {
                loadDigimon(intent.name)
            }
        }
    }
    private fun loadDigimon(name: String) {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                    error = null
                )
            }
            try {
                val result =
                    api.getDigimonByName(name)
                _state.update {
                    it.copy(
                        digimon = result.firstOrNull(),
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