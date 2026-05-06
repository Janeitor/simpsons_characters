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

class SimpsonViewModel(
    application: Application,
    private val repository: SimpsonsRepository = SimpsonsRepositoryImpl(
        networkMonitor = NetworkMonitor(application)
    )
) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(CharacterUiState())
    val uiState: StateFlow<CharacterUiState> = _uiState.asStateFlow()

    init {
        getHomer()
    }

    fun getHomer() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            when (val result = repository.getCharacterById(1)) {
                is AppResult.Success -> {
                    _uiState.update { it.copy(isLoading = false, character = result.data) }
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
