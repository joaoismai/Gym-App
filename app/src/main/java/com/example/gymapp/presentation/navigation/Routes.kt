package com.example.gymapp.presentation.navigation

object Routes {

    const val HOME = "home"
    const val LOGIN = "login"
    const val REGISTER = "register"

    const val PLANS = "plans"
    const val CREATE_PLAN = "create_plan"
    const val PLAN_DETAILS = "planDetails/{planId}"
    const val PROFILE = "profile"
    const val EXERCISES = "exercises"
    const val EXERCISES_ADD_TO_PLAN = "exercises/add/{planId}"

    const val START_WORKOUT = "startWorkout/{planId}"

    fun exercisesAddToPlan(planId: String) =
        "exercises/add/$planId"
}
