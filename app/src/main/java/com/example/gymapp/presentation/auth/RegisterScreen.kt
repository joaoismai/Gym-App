package com.example.gymapp.presentation.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gymapp.data.firebase.AuthManager
import com.example.gymapp.presentation.navigation.Routes

@Composable
fun RegisterScreen(navController: NavController) {

    val auth = AuthManager()

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }

    var errorMessage by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(false) }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Criar Conta",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(40.dp))

            // EMAIL
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(Modifier.height(12.dp))

            // PASSWORD
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(Modifier.height(12.dp))

            // CONFIRM PASSWORD
            OutlinedTextField(
                value = confirm,
                onValueChange = { confirm = it },
                label = { Text("Confirmar Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // ERRO
            errorMessage?.let {
                Spacer(Modifier.height(10.dp))
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Spacer(Modifier.height(20.dp))

            // BOTÃO REGISTAR
            Button(
                onClick = {
                    errorMessage = null

                    // 🔍 VALIDAÇÕES LOCAIS
                    when {
                        email.isBlank() -> {
                            errorMessage = "Introduza um email."
                            return@Button
                        }
                        !email.contains("@") -> {
                            errorMessage = "Email inválido."
                            return@Button
                        }
                        password.isBlank() -> {
                            errorMessage = "Introduza uma password."
                            return@Button
                        }
                        password.length < 6 -> {
                            errorMessage = "A password deve ter pelo menos 6 caracteres."
                            return@Button
                        }
                        confirm != password -> {
                            errorMessage = "As passwords não coincidem."
                            return@Button
                        }
                    }

                    // 🔥 CHAMADA AO FIREBASE
                    isLoading = true
                    auth.register(email, password) { success, error ->
                        isLoading = false

                        if (success) {
                            navController.navigate(Routes.HOME) {
                                popUpTo(Routes.REGISTER) { inclusive = true }
                            }
                        } else {
                            errorMessage = error ?: "Erro desconhecido."
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                } else {
                    Text("REGISTAR")
                }
            }

            Spacer(Modifier.height(20.dp))

            TextButton(onClick = { navController.navigate(Routes.LOGIN) }) {
                Text("Já tens conta? LOGIN")
            }
        }
    }
}
