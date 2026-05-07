package com.example.bigschoolexample.data.remote.mapper

import com.example.bigschoolexample.data.remote.dto.CharacterDto
import com.example.bigschoolexample.domain.model.Character
import com.example.bigschoolexample.domain.model.Gender

fun CharacterDto.toDomain(): Character {
    // La API devuelve rutas como "/character/1.webp"
    // Pero el CDN espera "/500/character/1.webp" para servir la imagen.
    val path = this.portraitPath ?: ""
    val fullPath = if (path.startsWith("/character")) "/500$path" else path
    
    val genderEnum = when(this.gender?.uppercase()) {
        "MALE" -> Gender.MALE
        "FEMALE" -> Gender.FEMALE
        else -> Gender.UNKNOWN
    }
    
    return Character(
        id = this.id,
        name = this.name,
        occupation = this.occupation ?: "Unknown",
        phrases = this.phrases,
        imageUrl = "https://cdn.thesimpsonsapi.com$fullPath",
        status = this.status ?: "Unknown",
        gender = genderEnum
    )
}
