package com.example.gymapp.domain.model

data class UserProfile(
    val height: Int = 0,
    val weight: Int = 0,
    val age: Int = 0,
    val gender: String = "" // "male" | "female"
)
