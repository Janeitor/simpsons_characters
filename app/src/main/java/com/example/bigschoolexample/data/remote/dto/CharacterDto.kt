package com.example.bigschoolexample.data.remote.dto

import com.google.gson.annotations.SerializedName

data class CharacterDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("age") val age: Int?,
    @SerializedName("birthdate") val birthdate: String?,
    @SerializedName("description") val description: String?,
    @SerializedName("first_appearance_ep_id") val firstAppearanceEpId: Int?,
    @SerializedName("first_appearance_sh_id") val firstAppearanceShId: Int?,
    @SerializedName("gender") val gender: String?,
    @SerializedName("occupation") val occupation: String?,
    @SerializedName("phrases") val phrases: List<String>,
    @SerializedName("portrait_path") val portraitPath: String?,
    @SerializedName("status") val status: String?
)
