package com.example.myapplication.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.common.AppScaffold
import com.example.myapplication.ui.viewmodel.InstrutorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroInstrutorScreen(
    viewModel: InstrutorViewModel,
    onSalvar: () -> Unit,
    onCancelar: () -> Unit
) {
    // 🧾 Estados dos campos
    var nome by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var cpf by remember { mutableStateOf("") }
    var telefone by remember { mutableStateOf("") }

    // ❗ Mensagem genérica de erro
    var mensagemErro by remember { mutableStateOf<String?>(null) }

    // 🧹 Limpa os campos
    fun limparCampos() {
        nome = ""
        email = ""
        cpf = ""
        telefone = ""
        mensagemErro = null
    }

    AppScaffold(
        topBar = {
            TopAppBar(title = { Text("Cadastrar Instrutor") })
        }
    ) { paddingValues, _ ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // Campo Nome
            OutlinedTextField(
                value = nome,
                onValueChange = { nome = it },
                label = { Text("Nome") },
                modifier = Modifier.fillMaxWidth()
            )

            // Campo E-mail
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("E-mail") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                )
            )

            // Campo CPF (somente números)
            OutlinedTextField(
                value = cpf,
                onValueChange = { novo ->
                    cpf = novo.filter { it.isDigit() }
                    mensagemErro = null
                },
                label = { Text("CPF") },
                isError = mensagemErro != null,
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )

            // Campo Telefone (somente números)
            OutlinedTextField(
                value = telefone,
                onValueChange = { novo ->
                    telefone = novo.filter { it.isDigit() }
                },
                label = { Text("Telefone") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )

            // Mensagem de erro
            mensagemErro?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Botão Salvar
            Button(
                onClick = {
                    viewModel.cadastrarInstrutor(
                        nome = nome,
                        email = email,
                        cpf = cpf,
                        telefone = telefone,
                        onErro = { mensagemErro = it },
                        onSucesso = {
                            limparCampos()
                            onSalvar()
                        }
                    )

                },
                modifier = Modifier.fillMaxWidth(),
                enabled = nome.isNotBlank()
            ) {
                Text("Salvar")
            }

            // Botão Cancelar
            OutlinedButton(
                onClick = {
                    limparCampos()
                    onCancelar()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cancelar")
            }
        }
    }
}
