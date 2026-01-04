package com.example.gymapp.presentation.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gymapp.presentation.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("GymApp 💪") }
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

            /* 🔥 HEADER MOTIVACIONAL */
            Column {
                Text(
                    text = "Treina hoje.",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Evolui amanhã 🚀",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            /* 🏆 BOTÃO PRINCIPAL */
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                shape = RoundedCornerShape(20.dp),
                onClick = { navController.navigate(Routes.PLANS) }
            ) {
                Icon(
                    imageVector = Icons.Default.FitnessCenter,
                    contentDescription = null
                )
                Spacer(Modifier.width(12.dp))
                Text(
                    text = "Meus Planos",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            /* 📦 CARDS DE AÇÃO */
            HomeCard(
                icon = Icons.Default.FitnessCenter,
                title = "Explorar Exercícios",
                subtitle = "Vê todos os exercícios disponíveis",
                onClick = { navController.navigate(Routes.EXERCISES) }
            )

            HomeCard(
                icon = Icons.Default.Add,
                title = "Criar Novo Plano",
                subtitle = "Constrói o teu treino personalizado",
                onClick = { navController.navigate(Routes.CREATE_PLAN) }
            )

            HomeCard(
                icon = Icons.Default.Person,
                title = "Perfil",
                subtitle = "Dados pessoais e estatísticas",
                onClick = { navController.navigate(Routes.PROFILE) }
            )
        }
    }
}

@Composable
private fun HomeCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(32.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(Modifier.width(16.dp))

            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}
