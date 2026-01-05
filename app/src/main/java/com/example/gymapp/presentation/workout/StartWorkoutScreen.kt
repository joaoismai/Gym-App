package com.example.gymapp.presentation.workout

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.NavigateNext
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.gymapp.presentation.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StartWorkoutScreen(
    navController: NavController,
    planId: String
) {
    val viewModel: WorkoutViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    LaunchedEffect(planId) {
        viewModel.startWorkout(planId)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Treino") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                    }
                }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp)
        ) {

            when {
                uiState.isLoading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                uiState.error != null -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(uiState.error!!)
                    }
                }

                // 🎉 TREINO CONCLUÍDO
                uiState.finished -> {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(72.dp)
                        )
                        Spacer(Modifier.height(16.dp))
                        Text(
                            "Treino concluído!",
                            style = MaterialTheme.typography.headlineMedium
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "Bom trabalho 💪",
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Spacer(Modifier.height(32.dp))

                        Button(
                            onClick = {
                                navController.popBackStack(
                                    route = Routes.PLANS,
                                    inclusive = false
                                )
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                        ) {
                            Text("Voltar aos Planos")
                        }
                    }
                }

                uiState.exercises.isEmpty() -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Este plano não tem exercícios")
                    }
                }

                // 🏋️ EXERCÍCIO ATUAL
                else -> {
                    val ex = uiState.exercises[uiState.currentIndex] // ex = exercises[1] = "Squat", exemplo

                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {

                        Column {
                            // progresso
                            Text(
                                "Exercício ${uiState.currentIndex + 1} de ${uiState.exercises.size}", // Exercício 1 de 2 -> Exemplo de como fica
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )

                            Spacer(Modifier.height(12.dp))

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                elevation = CardDefaults.cardElevation(4.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(20.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        ex.name,
                                        style = MaterialTheme.typography.headlineSmall
                                    )
                                    Text(
                                        "${ex.sets} x ${ex.reps}",
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                    Text(
                                        "${ex.weight} kg",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }
                        }

                        Button(
                            onClick = { viewModel.nextExercise() },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp)
                        ) {
                            Icon(Icons.Default.NavigateNext, contentDescription = null)
                            Spacer(Modifier.width(8.dp))
                            Text(
                                if (uiState.currentIndex == uiState.exercises.lastIndex)
                                    "Concluir treino"
                                else
                                    "Próximo exercício"
                            )
                        }
                    }
                }
            }
        }
    }
}
