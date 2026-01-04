package com.example.gymapp.presentation.exercises

import com.example.gymapp.data.api.WgerExercise

fun WgerExercise.displayName(): String {
    return translations
        .firstOrNull { it.language == 10 } // Português
        ?.name
        ?: translations.firstOrNull { it.language == 2 } // Inglês
            ?.name
        ?: "Exercício $id"
}
