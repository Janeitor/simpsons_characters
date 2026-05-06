package com.example.bigschoolexample.domain.model

sealed class AppResult<out T> {
    data class Success<out T>(val data: T) : AppResult<T>()
    data class Error(val message: String, val exception: Throwable? = null) : AppResult<Nothing>()
    object Loading : AppResult<Nothing>()
}
