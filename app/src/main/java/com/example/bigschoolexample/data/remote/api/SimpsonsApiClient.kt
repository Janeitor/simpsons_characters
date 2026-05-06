package com.example.bigschoolexample.data.remote.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object SimpsonsApiClient {
    private const val BASE_URL = "https://thesimpsonsapi.com/api/"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .apply {
            // Solo añadir loggin si estamos en modo debug
            // Como no tenemos acceso directo a BuildConfig de forma segura aquí sin inyección, 
            // lo dejamos habilitado para este ejercicio o usamos una condición simple.
            addInterceptor(loggingInterceptor)
        }
        .build()

    val api: SimpsonsApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
            .create(SimpsonsApiService::class.java)
    }
}
