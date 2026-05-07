package com.example.bigschoolexample.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.bigschoolexample.data.connectivity.NetworkMonitor
import com.example.bigschoolexample.data.repository.SimpsonsRepositoryImpl
import com.example.bigschoolexample.domain.model.AppResult
import com.example.bigschoolexample.domain.repository.SimpsonsRepository
import com.example.bigschoolexample.presentation.state.CharacterUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SimpsonViewModel @JvmOverloads constructor(
    application: Application,
    private val repository: SimpsonsRepository = SimpsonsRepositoryImpl(
        networkMonitor = NetworkMonitor(application)
    )
) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(CharacterUiState())
    val uiState: StateFlow<CharacterUiState> = _uiState.asStateFlow()

    init {
        getCharacters()
    }

    fun getCharacters() {
        if (_uiState.value.isLoading || _uiState.value.endReached) return

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            val nextPage = _uiState.value.currentPage
            when (val result = repository.getCharacters(nextPage)) {
                is AppResult.Success -> {
                    _uiState.update { 
                        it.copy(
                            isLoading = false, 
                            characters = it.characters + result.data,
                            currentPage = nextPage + 1,
                            endReached = result.data.isEmpty() // O basarse en un total de la API si estuviera disponible
                        ) 
                    }
                }
                is AppResult.Error -> {
                    _uiState.update { it.copy(isLoading = false, error = result.message) }
                }
                is AppResult.Loading -> {
                    _uiState.update { it.copy(isLoading = true) }
                }
            }
        }
    }

    fun searchCharacters(query: String) {
        if (query.isBlank()) {
            _uiState.update { it.copy(characters = emptyList(), currentPage = 1, endReached = false) }
            getCharacters()
            return
        }
        
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null, endReached = true) } // Bloqueamos paginación en búsqueda simple
            
            val result = repository.getCharacters(1)
            when (result) {
                is AppResult.Success -> {
                    val filtered = result.data.filter { 
                        it.name.contains(query, ignoreCase = true) 
                    }
                    _uiState.update { it.copy(isLoading = false, characters = filtered) }
                }
                is AppResult.Error -> {
                    _uiState.update { it.copy(isLoading = false, error = result.message) }
                }
                else -> {}
            }
        }
    }

    fun getHomer() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            when (val result = repository.getCharacterById(11)) {
                is AppResult.Success -> {
                    _uiState.update { it.copy(isLoading = false, characters = listOf(result.data)) }
                }
                is AppResult.Error -> {
                    _uiState.update { it.copy(isLoading = false, error = result.message) }
                }
                is AppResult.Loading -> {
                    _uiState.update { it.copy(isLoading = true) }
                }
            }
        }
    }
}
