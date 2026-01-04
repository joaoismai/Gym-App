package com.example.gymapp.domain.model

data class TrainingPlan(
    val id: String = "",          // ⚠️ NÃO é guardado no Firestore
    val name: String = "",
    val exercises: List<PlanExercise> = emptyList()
)
