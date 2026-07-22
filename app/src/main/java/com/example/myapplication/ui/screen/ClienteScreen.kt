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
import com.example.myapplication.ui.viewmodel.ClienteViewModel

@OptIn(
    ExperimentalMaterial3Api::class,
    ExperimentalFoundationApi::class
)
@Composable
fun ClientesScreen(
    navController: NavHostController,
    viewModel: ClienteViewModel
) {
    /* =========================================================
       🔄 OBSERVA LISTA DE CLIENTES
       ========================================================= */
    val clientes by viewModel
        .listarClientes()
        .collectAsState(initial = emptyList())

    AppScaffold(
        topBar = {
            TopAppBar(
                title = { Text("Clientes") }
            )
        },
        /* =====================================================
           ➕ BOTÃO FLUTUANTE (NOVO CLIENTE)
           ===================================================== */
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(Routes.CADASTRO_CLIENTE)
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Cadastrar cliente"
                )
            }
        }
    ) { padding, _ ->

        /* =====================================================
           🕳️ ESTADO VAZIO
           ===================================================== */
        if (clientes.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("Nenhum cliente cadastrado")
            }
        } else {

            /* =====================================================
               📋 LISTA DE CLIENTES
               ===================================================== */
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                items(
                    items = clientes,
                    key = { it.id }
                ) { cliente ->

                    /* =========================
                       🗑️ CONTROLE DO DIÁLOGO
                       ========================= */
                    var mostrarDialog by remember(cliente.id) {
                        mutableStateOf(false)
                    }

                    /* =========================
                       ⚠️ CONFIRMAÇÃO DE EXCLUSÃO
                       ========================= */
                    if (mostrarDialog) {
                        AlertDialog(
                            onDismissRequest = {
                                mostrarDialog = false
                            },
                            title = {
                                Text("Excluir cliente")
                            },
                            text = {
                                Text("Deseja realmente excluir ${cliente.nome}?")
                            },
                            confirmButton = {
                                TextButton(
                                    onClick = {
                                        viewModel.excluirCliente(cliente)
                                        mostrarDialog = false
                                    }
                                ) {
                                    Text("Excluir")
                                }
                            },
                            dismissButton = {
                                TextButton(
                                    onClick = {
                                        mostrarDialog = false
                                    }
                                ) {
                                    Text("Cancelar")
                                }
                            }
                        )
                    }

                    /* =========================
                       🧱 CARD DO CLIENTE
                       ========================= */
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .combinedClickable(
                                // ✏️ Clique simples → editar
                                onClick = {
                                    navController.navigate(
                                        Routes.editarCliente(cliente.id)
                                    )
                                },
                                // 🗑️ Clique longo → excluir
                                onLongClick = {
                                    mostrarDialog = true
                                }
                            ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 2.dp
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Text(
                                text = cliente.nome,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = "E-mail: ${cliente.email}",
                                style = MaterialTheme.typography.bodySmall
                            )

                            Text(
                                text = "CPF: ${cliente.cpf}",
                                style = MaterialTheme.typography.bodySmall
                            )

                            if (cliente.telefone.isNotBlank()) {
                                Text(
                                    text = "Telefone: ${cliente.telefone}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
