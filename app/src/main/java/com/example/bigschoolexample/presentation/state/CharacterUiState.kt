package com.example.bigschoolexample.presentation.state

import com.example.bigschoolexample.domain.model.Character
import com.example.bigschoolexample.domain.model.Gender

data class CharacterUiState(
    val isLoading: Boolean = false,
    val characters: List<Character> = emptyList(),
    val error: String? = null,
    val currentPage: Int = 1,
    val endReached: Boolean = false,
    val selectedGender: Gender = Gender.ALL
)
