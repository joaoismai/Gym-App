package com.example.gymapp.presentation.plans

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gymapp.data.repository.FirestorePlansRepository
import com.example.gymapp.domain.model.PlanExercise
import com.example.gymapp.domain.model.TrainingPlan
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PlansViewModel(
    private val repository: FirestorePlansRepository = FirestorePlansRepository()
) : ViewModel() {

    private val _plans = MutableStateFlow<List<TrainingPlan>?>(null)
    val plans: StateFlow<List<TrainingPlan>?> = _plans

    init {
        loadPlans()
    }

    fun loadPlans() {
        viewModelScope.launch {
            _plans.value = repository.getPlans()
        }
    }

    suspend fun addPlanAndReturnId(plan: TrainingPlan): String {
        return repository.addPlan(plan)
    }

    fun deletePlan(planId: String) {
        if (planId.isBlank()) return

        viewModelScope.launch {
            repository.deletePlan(planId)
            loadPlans()
        }
    }

    // 🗑️ remover exercício (NOVO)
    fun removeExerciseFromPlan(planId: String, index: Int) {
        viewModelScope.launch {
            repository.removeExerciseFromPlan(planId, index)
            loadPlans()
        }
    }
}
