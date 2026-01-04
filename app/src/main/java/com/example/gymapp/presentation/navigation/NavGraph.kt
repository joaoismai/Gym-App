package com.example.gymapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.gymapp.presentation.auth.LoginScreen
import com.example.gymapp.presentation.auth.RegisterScreen
import com.example.gymapp.presentation.exercises.ExercisesMode
import com.example.gymapp.presentation.exercises.ExercisesScreen
import com.example.gymapp.presentation.home.HomeScreen
import com.example.gymapp.presentation.plans.CreatePlanScreen
import com.example.gymapp.presentation.plans.PlanDetailsScreen
import com.example.gymapp.presentation.plans.PlansScreen
import com.example.gymapp.presentation.profile.ProfileScreen
import com.example.gymapp.presentation.workout.StartWorkoutScreen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    val startDestination =
        if (FirebaseAuth.getInstance().currentUser != null)
            Routes.HOME
        else
            Routes.LOGIN

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {

        composable(Routes.LOGIN) { LoginScreen(navController) }
        composable(Routes.REGISTER) { RegisterScreen(navController) }

        composable(Routes.HOME) { HomeScreen(navController) }

        composable(Routes.PLANS) { PlansScreen(navController) }
        composable(Routes.CREATE_PLAN) { CreatePlanScreen(navController) }

        composable(Routes.PROFILE) { ProfileScreen(navController) }

        // Explorar exercícios
        composable(Routes.EXERCISES) {
            ExercisesScreen(
                navController = navController,
                mode = ExercisesMode.EXPLORE
            )
        }

// ➕ Adicionar exercícios ao plano
        composable(
            route = Routes.EXERCISES_ADD_TO_PLAN,
            arguments = listOf(navArgument("planId") { type = NavType.StringType })
        ) { entry ->
            val planId = entry.arguments?.getString("planId") ?: return@composable

            ExercisesScreen(
                navController = navController,
                mode = ExercisesMode.ADD_TO_PLAN,
                planId = planId
            )
        }
        composable(
            route = Routes.PLAN_DETAILS,
            arguments = listOf(navArgument("planId") { type = NavType.StringType })
        ) { entry ->
            val planId = entry.arguments?.getString("planId") ?: return@composable
            PlanDetailsScreen(navController = navController, planId = planId)
        }
        composable(
            route = Routes.START_WORKOUT,
            arguments = listOf(navArgument("planId") { type = NavType.StringType })
        ) { entry ->
            val planId = entry.arguments?.getString("planId") ?: return@composable

            StartWorkoutScreen(
                navController = navController,
                planId = planId
            )
        }
    }
}
