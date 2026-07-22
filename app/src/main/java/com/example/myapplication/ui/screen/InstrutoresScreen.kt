package com.example.myapplication.ui.screen

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.myapplication.ui.common.AppScaffold
import com.example.myapplication.ui.navigation.Routes
import com.example.myapplication.ui.viewmodel.InstrutorViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun InstrutoresScreen(
    navController: NavHostController,
    viewModel: InstrutorViewModel
) {
    // 🔄 Observa a lista de instrutores
    val instrutores by viewModel.instrutores.collectAsState()

    // Scaffold para gerenciar a estrutura da tela
    AppScaffold(
        topBar = {
            TopAppBar(
                title = { Text("Instrutores") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(Routes.CADASTRO_INSTRUTOR) // Navega para a tela de cadastro
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Cadastrar instrutor"
                )
            }
        }
    ) { padding, _ ->

        // Se a lista estiver vazia, exibe uma mensagem
        if (instrutores.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("Nenhum instrutor cadastrado") // Mensagem informando que não há instrutores
            }
        } else {
            // Lista de instrutores com LazyColumn
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(
                    items = instrutores,
                    key = { it.id } // Usa o id do instrutor como chave para cada item
                ) { instrutor ->

                    // Estado para controle da exibição do diálogo de exclusão
                    var mostrarDialog by remember(instrutor.id) {
                        mutableStateOf(false)
                    }

                    // 🗑️ Diálogo de exclusão
                    if (mostrarDialog) {
                        AlertDialog(
                            onDismissRequest = { mostrarDialog = false },
                            title = { Text("Excluir instrutor") },
                            text = {
                                Text("Deseja realmente excluir ${instrutor.nome}?") // Confirmação de exclusão
                            },
                            confirmButton = {
                                TextButton(
                                    onClick = {
                                        viewModel.excluirInstrutor(instrutor) // Exclui o instrutor
                                        mostrarDialog = false
                                    }
                                ) {
                                    Text("Excluir") // Botão para confirmar a exclusão
                                }
                            },
                            dismissButton = {
                                TextButton(
                                    onClick = { mostrarDialog = false } // Botão para cancelar a exclusão
                                ) {
                                    Text("Cancelar")
                                }
                            }
                        )
                    }

                    // Exibe cada instrutor dentro de um Card
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .combinedClickable(
                                onClick = {
                                    // Se futuramente existir edição:
                                    // navController.navigate(Routes.editarInstrutor(instrutor.id)) // Navega para edição
                                },
                                onLongClick = {
                                    mostrarDialog = true // Exibe o diálogo de exclusão no long click
                                }
                            ),
                        elevation = CardDefaults.cardElevation(2.dp) // Elevação do card
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Text(
                                text = instrutor.nome,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = "CPF: ${instrutor.cpf}",
                                style = MaterialTheme.typography.bodySmall
                            )

                            Text(
                                text = "E-mail: ${instrutor.email}",
                                style = MaterialTheme.typography.bodySmall
                            )

                            Text(
                                text = "Telefone: ${instrutor.telefone}", // Adicionando o telefone no card
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }
    }
}
