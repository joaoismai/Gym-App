package com.example.gymapp.presentation.plans

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PlayArrow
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
fun PlanDetailsScreen(
    navController: NavController,
    planId: String,
    viewModel: PlansViewModel = viewModel()
) {
    val plans by viewModel.plans.collectAsState()

    LaunchedEffect(planId) {
        viewModel.loadPlans()
    }

    val plan = plans?.firstOrNull { it.id == planId }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(plan?.name ?: "Plano") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                    }
                }
            )
        },

        // ⭐ BOTÕES DE AÇÃO
        bottomBar = {
            if (plan != null) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    // ➕ ADICIONAR EXERCÍCIOS
                    OutlinedButton(
                        onClick = {
                            navController.navigate(
                                Routes.exercisesAddToPlan(planId)
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Adicionar exercícios")
                    }

                    // ▶️ INICIAR TREINO
                    Button(
                        onClick = {
                            navController.navigate(
                                Routes.START_WORKOUT.replace("{planId}", planId)
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(56.dp),
                        enabled = plan.exercises.isNotEmpty()
                    ) {
                        Icon(Icons.Default.PlayArrow, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Iniciar")
                    }
                }
            }
        }
    ) { padding ->

        when {
            plans == null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            plan == null -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Plano não encontrado")
                }
            }

            plan.exercises.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Este plano ainda não tem exercícios")
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp)
                ) {
                    itemsIndexed(
                        items = plan.exercises,
                        key = { index, exercise ->
                            "${exercise.apiId}-$index"
                        }
                    ) { index, exercise ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 6.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalAlignment = Alignment.Bottom
                            ) {

                                // 📄 INFO DO EXERCÍCIO
                                Column(
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(
                                        text = exercise.name,
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        "${exercise.sets} x ${exercise.reps} • ${exercise.weight} kg",
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }

                                // 🗑️ REMOVER EXERCÍCIO
                                IconButton(
                                    onClick = {
                                        viewModel.removeExerciseFromPlan(planId, index)
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Delete,
                                        contentDescription = "Remover exercício",
                                        tint = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
