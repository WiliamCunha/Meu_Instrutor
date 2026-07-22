package com.example.myapplication.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.viewmodel.ClienteViewModel

@Composable
fun HistoricoClienteScreen(
    clienteId: Long,
    viewModel: ClienteViewModel
) {
    // Este método precisa existir no ClienteViewModel
    val processos by viewModel
        .processosPorCliente(clienteId)
        .collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        if (processos.isEmpty()) {
            Text("Nenhum processo encontrado para este cliente.")
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(processos) { processo ->
                    Text(text = "Processo: ${processo.id}")
                }
            }
        }
    }
}
