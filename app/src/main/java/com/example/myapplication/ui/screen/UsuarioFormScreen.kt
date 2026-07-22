package com.example.myapplication.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.local.entity.UsuarioEntity
import com.example.myapplication.ui.common.AppScaffold
import com.example.myapplication.ui.viewmodel.UsuarioViewModel

@Composable
fun UsuarioFormScreen(
    viewModel: UsuarioViewModel,
    onUsuarioCriado: () -> Unit,
    onVoltar: () -> Unit
) {
    var nome by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var erro by remember { mutableStateOf<String?>(null) }

    AppScaffold { padding, showMessage ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text("Criar Conta", style = MaterialTheme.typography.titleLarge)

            OutlinedTextField(
                value = nome,
                onValueChange = { nome = it },
                label = { Text("Nome") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = senha,
                onValueChange = { senha = it },
                label = { Text("Senha") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )

            erro?.let {
                Text(it, color = MaterialTheme.colorScheme.error)
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                enabled = nome.isNotBlank() && email.isNotBlank() && senha.isNotBlank(),
                onClick = {
                    viewModel.criarUsuario(
                        nome = nome,
                        email = email,
                        senha = senha,
                        onErro = { erro = it },
                        onSucesso = {
                            showMessage("Conta criada com sucesso")
                            onUsuarioCriado()
                        }
                    )
                }
            ) {
                Text("Criar Conta")
            }
        }
    }
}
