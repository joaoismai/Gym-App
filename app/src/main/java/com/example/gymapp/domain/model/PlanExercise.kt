package com.example.gymapp.domain.model

data class PlanExercise(
    val apiId: Int = 0,        // ID do exercício na Wger
    val name: String = "",
    val sets: Int = 3,
    val reps: Int = 10,
    val weight: Int = 0
)