package com.example.bigschoolexample.domain.repository

import com.example.bigschoolexample.domain.model.AppResult
import com.example.bigschoolexample.domain.model.Character

interface SimpsonsRepository {
    suspend fun getCharacterById(id: Int): AppResult<Character>
    suspend fun getCharacters(page: Int): AppResult<List<Character>>
}
