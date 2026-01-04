package com.example.gymapp.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gymapp.data.repository.UserRepository
import com.example.gymapp.domain.model.UserProfile
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val repository: UserRepository = UserRepository()
) : ViewModel() {

    private val _profile = MutableStateFlow(UserProfile())
    val profile: StateFlow<UserProfile> = _profile

    private val _plansCount = MutableStateFlow(0)
    val plansCount: StateFlow<Int> = _plansCount

    private val _uiEvent = MutableSharedFlow<String>()
    val uiEvent: SharedFlow<String> = _uiEvent

    init {
        loadProfile()
    }

    fun loadProfile() {
        viewModelScope.launch {
            _profile.value = repository.getProfile()
            _plansCount.value = repository.getPlansCount()
        }
    }

    fun saveProfile(
        height: Int,
        weight: Int,
        age: Int,
        gender: String
    ) {
        viewModelScope.launch {
            val updated = UserProfile(
                height = height,
                weight = weight,
                age = age,
                gender = gender
            )
            repository.saveProfile(updated)
            _profile.value = updated
            _uiEvent.emit("Perfil guardado com sucesso")
        }
    }

    fun deleteAccount(onDone: () -> Unit) {
        viewModelScope.launch {
            repository.deleteAccount()
            onDone()
        }
    }
}
