package com.example.bigschoolexample.presentation.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.bigschoolexample.data.connectivity.NetworkMonitor
import com.example.bigschoolexample.data.repository.SimpsonsRepositoryImpl
import com.example.bigschoolexample.domain.model.AppResult
import com.example.bigschoolexample.domain.model.Gender
import com.example.bigschoolexample.domain.model.Character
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

    // Para el filtrado combinado, necesitamos guardar la lista original o realizar peticiones limpias
    private var allCharacters = mutableListOf<Character>()
    private var currentQuery = ""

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
                    allCharacters.addAll(result.data)
                    updateFilteredList()
                    _uiState.update { 
                        it.copy(
                            isLoading = false, 
                            currentPage = nextPage + 1,
                            endReached = result.data.isEmpty()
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
        currentQuery = query
        
        // Si no tenemos datos y el usuario busca, intentamos cargar.
        // Pero no borramos el error manualmente; dejamos que getCharacters lo maneje.
        if (allCharacters.isEmpty()) {
            getCharacters()
        } else {
            // Si ya hay datos, simplemente filtramos lo que tenemos.
            updateFilteredList()
        }
    }

    fun filterByGender(gender: Gender) {
        _uiState.update { it.copy(selectedGender = gender) }
        updateFilteredList()
    }

    private fun updateFilteredList() {
        var filtered = allCharacters.toList()
        
        // Filtro por género
        if (_uiState.value.selectedGender != Gender.ALL) {
            filtered = filtered.filter { it.gender == _uiState.value.selectedGender }
        }
        
        // Filtro por texto
        if (currentQuery.isNotBlank()) {
            filtered = filtered.filter { it.name.contains(currentQuery, ignoreCase = true) }
        }
        
        _uiState.update { it.copy(characters = filtered) }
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
