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
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            when (val result = repository.getCharacters(1)) {
                is AppResult.Success -> {
                    _uiState.update { it.copy(isLoading = false, characters = result.data) }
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
            getCharacters()
            return
        }
        
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            // Note: The current repository doesn't have a search method by name.
            // For now, we will filter the current list or you might want to add a search method to the repository.
            // If the API supports search, we should use that. 
            // Looking at the logs, it seems the user is fetching by ID 11 (Rod Flanders).
            // Let's implement a basic filtering or a mock search if the repository doesn't support it.
            
            // If the repository had a search method, we would call it here.
            // Since it only has getCharacters(page), we can fetch all and filter or just keep it simple.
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
