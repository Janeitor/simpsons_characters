package com.example.bigschoolexample.data.remote.mapper

import com.example.bigschoolexample.data.remote.dto.CharacterDto
import com.example.bigschoolexample.domain.model.Character

fun CharacterDto.toDomain(): Character {
    // La API devuelve rutas como "/character/1.webp"
    // Pero el CDN espera "/500/character/1.webp" para servir la imagen.
    val path = this.portraitPath ?: ""
    val fullPath = if (path.startsWith("/character")) "/500$path" else path
    
    return Character(
        id = this.id,
        name = this.name,
        occupation = this.occupation ?: "Unknown",
        phrase = this.phrases.firstOrNull() ?: "No phrase available",
        imageUrl = "https://cdn.thesimpsonsapi.com$fullPath",
        status = this.status ?: "Unknown"
    )
}
