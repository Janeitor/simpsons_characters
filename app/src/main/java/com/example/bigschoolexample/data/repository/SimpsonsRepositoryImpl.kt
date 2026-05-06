package com.example.bigschoolexample.data.repository


import com.example.bigschoolexample.data.connectivity.NetworkMonitor
import com.example.bigschoolexample.data.remote.api.SimpsonsApiClient
import com.example.bigschoolexample.data.remote.api.SimpsonsApiService
import com.example.bigschoolexample.data.remote.mapper.toDomain
import com.example.bigschoolexample.domain.model.AppResult
import com.example.bigschoolexample.domain.model.Character
import com.example.bigschoolexample.domain.repository.SimpsonsRepository

class SimpsonsRepositoryImpl(
    private val api: SimpsonsApiService = SimpsonsApiClient.api,
    private val networkMonitor: NetworkMonitor
) : SimpsonsRepository {

    override suspend fun getCharacterById(id: Int): AppResult<Character> {
        if(!networkMonitor.isConnected()){
            return AppResult.Error("No hay conexión a internet.")
        }
        return try {
            val response = api.getCharacterById(id)
            AppResult.Success(response.toDomain())
        } catch (e: Exception) {
            AppResult.Error("Error al obtener personaje: ${e.message}", e)
        }
    }

    override suspend fun getCharacters(page: Int): AppResult<List<Character>> {
        if(!networkMonitor.isConnected()){
            return AppResult.Error("No hay conexión a internet.")
        }
        return try {
            val response = api.getCharacters(page)
            AppResult.Success(response.results.map { it.toDomain() })
        } catch (e: Exception) {
            AppResult.Error("Error al obtener personajes: ${e.message}", e)
        }
    }
}
