package com.example.myapplication.ui.screen

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.common.AppScaffold
import com.example.myapplication.ui.viewmodel.InstrutorViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun ListaInstrutoresScreen(
    viewModel: InstrutorViewModel,
    onAbrirDrawer: () -> Unit,
    onNovoInstrutor: () -> Unit,
    onEditarInstrutor: (Long) -> Unit
) {
    // 📋 Coleta do StateFlow
    val instrutoresState = viewModel.instrutores.collectAsState()
    val instrutores = instrutoresState.value

    AppScaffold(
        topBar = {
            TopAppBar(
                title = { Text("Instrutores") },
                navigationIcon = {
                    IconButton(onClick = onAbrirDrawer) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Abrir menu"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNovoInstrutor) {
                Text("+")
            }
        }
    ) { padding, _ ->

        if (instrutores.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("Nenhum instrutor cadastrado")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(
                    items = instrutores,
                    key = { it.id }
                ) { instrutor ->

                    // 🔴 Controle do diálogo de exclusão
                    var mostrarDialog by remember(instrutor.id) {
                        mutableStateOf(false)
                    }

                    // ⚠️ Diálogo de confirmação
                    if (mostrarDialog) {
                        AlertDialog(
                            onDismissRequest = { mostrarDialog = false },
                            title = { Text("Excluir instrutor") },
                            text = {
                                Text(
                                    "Deseja realmente excluir o instrutor ${instrutor.nome}?"
                                )
                            },
                            confirmButton = {
                                TextButton(
                                    onClick = {
                                        viewModel.excluirInstrutor(instrutor)
                                        mostrarDialog = false
                                    }
                                ) {
                                    Text("Excluir")
                                }
                            },
                            dismissButton = {
                                TextButton(
                                    onClick = { mostrarDialog = false }
                                ) {
                                    Text("Cancelar")
                                }
                            }
                        )
                    }

                    // 🧱 Card do instrutor
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .combinedClickable(
                                onClick = {
                                    onEditarInstrutor(instrutor.id)
                                },
                                onLongClick = {
                                    mostrarDialog = true
                                }
                            ),
                        elevation = CardDefaults.cardElevation(2.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = instrutor.nome,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = instrutor.email,
                                style = MaterialTheme.typography.bodySmall
                            )
                            Text(
                                text = "CPF: ${instrutor.cpf}",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }
    }
}
