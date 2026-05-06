package com.example.bigschoolexample.data.remote.api

import com.example.bigschoolexample.data.remote.dto.CharacterDto
import com.example.bigschoolexample.data.remote.dto.CharacterPageResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface SimpsonsApiService {
    @GET("characters/{id}")
    suspend fun getCharacterById(@Path("id") id: Int): CharacterDto

    @GET("characters")
    suspend fun getCharacters(@Query("page") page: Int = 1): CharacterPageResponse
}
