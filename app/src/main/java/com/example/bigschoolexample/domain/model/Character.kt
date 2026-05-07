package com.example.bigschoolexample.domain.model

data class Character(
    val id: Int,
    val name: String,
    val occupation: String,
    val phrases: List<String>,
    val imageUrl: String,
    val status: String,
    val gender: Gender
)
