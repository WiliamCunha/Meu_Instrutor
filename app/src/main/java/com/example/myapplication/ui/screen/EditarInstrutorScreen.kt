package com.example.myapplication.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.common.AppScaffold
import com.example.myapplication.ui.viewmodel.InstrutorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditarInstrutorScreen(
    instrutorId: Long,
    viewModel: InstrutorViewModel,
    onSalvar: () -> Unit,
    onCancelar: () -> Unit
) {
    // 🧾 Estados editáveis
    var nome by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var telefone by remember { mutableStateOf("") }

    // ❗ Mensagem de erro
    var mensagemErro by remember { mutableStateOf<String?>(null) }

    // 🔄 Carrega instrutor
    LaunchedEffect(instrutorId) {
        viewModel.carregarInstrutor(instrutorId)
    }

    // 🧠 Observa instrutor
    val instrutorEditando by viewModel.instrutorEditando.collectAsState()

    // 🧩 Preenche campos ao carregar
    LaunchedEffect(instrutorEditando) {
        instrutorEditando?.let {
            nome = it.nome
            email = it.email
            telefone = it.telefone
        }
    }

    fun limparEstado() {
        mensagemErro = null
        viewModel.limparEdicao()
    }

    AppScaffold(
        topBar = {
            TopAppBar(
                title = { Text("Editar Instrutor") },
                navigationIcon = {
                    IconButton(onClick = {
                        limparEstado()
                        onCancelar()
                    }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                }
            )
        }
    ) { paddingValues, _ ->

        if (instrutorEditando == null) {
            // ⏳ Loading
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {

            val cpf = instrutorEditando!!.cpf

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                OutlinedTextField(
                    value = nome,
                    onValueChange = {
                        nome = it
                        mensagemErro = null
                    },
                    label = { Text("Nome") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = email,
                    onValueChange = {
                        email = it
                        mensagemErro = null
                    },
                    label = { Text("E-mail") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email
                    )
                )

                // CPF bloqueado
                OutlinedTextField(
                    value = cpf,
                    onValueChange = {},
                    label = { Text("CPF") },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = false
                )

                OutlinedTextField(
                    value = telefone,
                    onValueChange = { novo ->
                        telefone = novo.filter { it.isDigit() }
                        mensagemErro = null
                    },
                    label = { Text("Telefone") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    )
                )

                mensagemErro?.let {
                    Text(
                        text = it,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        viewModel.salvarEdicao(
                            id = instrutorId,
                            nome = nome,
                            email = email,
                            cpf = cpf,
                            telefone = telefone,
                            onErro = { mensagemErro = it },
                            onSucesso = {
                                limparEstado()
                                onSalvar()
                            }
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Salvar alterações")
                }

                OutlinedButton(
                    onClick = {
                        limparEstado()
                        onCancelar()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Cancelar")
                }
            }
        }
    }
}
