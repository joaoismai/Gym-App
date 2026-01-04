package com.example.gymapp.presentation.plans

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.gymapp.domain.model.TrainingPlan
import com.example.gymapp.presentation.navigation.Routes
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreatePlanScreen(
    navController: NavController,
    viewModel: PlansViewModel = viewModel()
) {
    var planName by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Criar novo plano 💪") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null)
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            /* 🏷️ TÍTULO */
            Text(
                text = "Dá um nome ao teu treino",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold
            )

            /* ✏️ NOME DO PLANO */
            OutlinedTextField(
                value = planName,
                onValueChange = { planName = it },
                label = { Text("Nome do plano") },
                placeholder = { Text("Ex: Peito & Tríceps") },
                supportingText = {
                    Text("Podes alterar o nome mais tarde")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(Modifier.weight(1f))

            /* ℹ️ INFO */
            Text(
                text = "Vais poder adicionar exercícios a seguir",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.secondary
            )

            /* 🚀 BOTÃO PRINCIPAL */
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                enabled = planName.isNotBlank(),
                onClick = {
                    scope.launch {
                        val planId = viewModel.addPlanAndReturnId(
                            TrainingPlan(name = planName.trim())
                        )
                        navController.navigate(
                            Routes.exercisesAddToPlan(planId)
                        )
                    }
                }
            ) {
                Icon(Icons.Default.FitnessCenter, contentDescription = null)
                Spacer(Modifier.width(12.dp))
                Text(
                    text = "Adicionar exercícios",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}
