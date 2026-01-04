package com.example.gymapp.presentation.exercises

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gymapp.data.api.WgerExercise
import com.example.gymapp.data.repository.ExercisesRepository
import com.example.gymapp.data.repository.FirestorePlansRepository
import com.example.gymapp.domain.model.PlanExercise
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class ExercisesUiState(
    val isLoading: Boolean = false,
    val exercises: List<WgerExercise> = emptyList(),
    val error: String? = null
)

class ExercisesViewModel(
    private val repository: ExercisesRepository = ExercisesRepository(),
    private val plansRepository: FirestorePlansRepository = FirestorePlansRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExercisesUiState(isLoading = true))
    val uiState: StateFlow<ExercisesUiState> = _uiState

    init {
        loadExercises()
    }

    private fun loadExercises() {
        viewModelScope.launch {
            try {
                _uiState.value = ExercisesUiState(isLoading = true)
                val exercises = repository.getExercises()
                _uiState.value = ExercisesUiState(exercises = exercises)
            } catch (e: Exception) {
                _uiState.value = ExercisesUiState(
                    error = e.message ?: "Erro ao carregar exercícios"
                )
            }
        }
    }

    fun addExerciseToPlan(
        planId: String,
        exercise: WgerExercise
    ) {
        viewModelScope.launch {
            plansRepository.addExerciseToPlan(
                planId = planId,
                exercise = PlanExercise(
                    apiId = exercise.id,
                    name = exercise.displayName(),
                    sets = 3,
                    reps = 10,
                    weight = 0
                )
            )
        }
    }
}
