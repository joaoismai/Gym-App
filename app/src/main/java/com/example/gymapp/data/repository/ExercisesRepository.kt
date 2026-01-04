package com.example.gymapp.data.repository

import com.example.gymapp.data.api.RetrofitClient
import com.example.gymapp.data.api.WgerExercise

class ExercisesRepository {

    suspend fun getExercises(): List<WgerExercise> {
        return RetrofitClient.api
            .getExercises()
            .results
            .filter { exercise ->
                exercise.translations.isNotEmpty() &&
                        !exercise.translations.first().name.isNullOrBlank()
            }
    }
}
