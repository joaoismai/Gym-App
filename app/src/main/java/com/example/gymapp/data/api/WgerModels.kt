package com.example.gymapp.data.api

import com.google.gson.annotations.SerializedName

data class WgerExercise(
    val id: Int,

    @SerializedName("translations")
    val translations: List<WgerTranslation>
)

data class WgerTranslation(
    val language: Int,
    val name: String
)
