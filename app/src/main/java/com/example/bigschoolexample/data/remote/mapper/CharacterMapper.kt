package com.example.bigschoolexample.data.remote.mapper

import com.example.bigschoolexample.data.remote.dto.CharacterDto
import com.example.bigschoolexample.domain.model.Character

fun CharacterDto.toDomain(): Character {
    return Character(
        id = this.id,
        name = this.name,
        occupation = this.occupation ?: "Unknown",
        phrase = this.phrases.firstOrNull() ?: "No phrase available",
        imageUrl = "https://thesimpsonsapi.com/api${this.portraitPath}",
        status = this.status ?: "Unknown"
    )
}
