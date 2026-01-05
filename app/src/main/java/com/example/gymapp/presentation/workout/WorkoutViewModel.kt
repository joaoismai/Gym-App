package com.example.gymapp.presentation.workout


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gymapp.data.repository.FirestorePlansRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch


class WorkoutViewModel(
    private val repository: FirestorePlansRepository = FirestorePlansRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(WorkoutUiState())
    val uiState: StateFlow<WorkoutUiState> = _uiState

    fun startWorkout(planId: String) {
        viewModelScope.launch {
            _uiState.value = WorkoutUiState(isLoading = true)

            val plan = repository.getPlanById(planId)

            _uiState.value = if (plan == null) {
                WorkoutUiState(error = "Plano não encontrado")
            } else if (plan.exercises.isEmpty()) {
                WorkoutUiState(error = "Este plano não tem exercícios")
            } else {
                WorkoutUiState(
                    exercises = plan.exercises,
                    isLoading = false
                )
            }
        }
    }

    fun nextExercise() {
        val state = _uiState.value
        val nextIndex = state.currentIndex + 1

        if (nextIndex >= state.exercises.size) {
            _uiState.value = state.copy(finished = true)
        } else {
            _uiState.value = state.copy(currentIndex = nextIndex)
        }
    }
    //currentIndex=0, exercises.size=2
    //nextIndex=1
    //1 >= 2 ? não
    //→ currentIndex passa a 1

    //currentIndex=1, exercises.size=2
    //nextIndex=2
    //2 >= 2 ? sim
    //→ finished=true
}
