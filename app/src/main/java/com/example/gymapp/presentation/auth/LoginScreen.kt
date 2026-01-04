package com.example.gymapp.presentation.auth

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gymapp.data.firebase.AuthManager
import com.example.gymapp.presentation.navigation.Routes

@Composable
fun LoginScreen(navController: NavController) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var errorMessage by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(false) }

    val auth = AuthManager()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text("Login", style = MaterialTheme.typography.headlineMedium)

        // Campo Email
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        // Campo Password
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            visualTransformation = PasswordVisualTransformation()
        )

        // Mensagem de erro
        errorMessage?.let {
            Text(
                text = it,
                color = MaterialTheme.colorScheme.error
            )
        }

        // Botão Login
        Button(
            onClick = {
                errorMessage = null

                // 🔍 Validação local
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
                        errorMessage = "Introduza a password."
                        return@Button
                    }
                    password.length < 6 -> {
                        errorMessage = "A password deve ter pelo menos 6 caracteres."
                        return@Button
                    }
                }

                // 🔥 Chamada Firebase
                isLoading = true
                auth.login(email, password) { success, error ->
                    isLoading = false

                    if (success) {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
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
                Text("Login")
            }
        }

        // Navegar para registar
        TextButton(
            onClick = { navController.navigate(Routes.REGISTER) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Não tens conta? Criar conta")
        }
    }
}
