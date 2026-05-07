package com.example.bigschoolexample.data.remote.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object SimpsonsApiClient {
    private const val BASE_URL = "https://thesimpsonsapi.com/api/"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS) // Tiempo para establecer conexión
        .readTimeout(30, TimeUnit.SECONDS)    // Tiempo para recibir datos
        .writeTimeout(30, TimeUnit.SECONDS)   // Tiempo para enviar datos
        .addInterceptor(loggingInterceptor)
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
