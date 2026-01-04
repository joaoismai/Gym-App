package com.example.gymapp.presentation.workout

import com.example.gymapp.domain.model.PlanExercise

data class WorkoutUiState(
    val exercises: List<PlanExercise> = emptyList(),
    val currentIndex: Int = 0,
    val finished: Boolean = false,
    val isLoading: Boolean = false,
    val error: String? = null
)
