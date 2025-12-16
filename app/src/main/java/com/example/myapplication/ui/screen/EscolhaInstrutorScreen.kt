package com.example.myapplication.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.local.entity.InstrutorEntity
import com.example.myapplication.data.local.entity.TipoProcessoCNH
import com.example.myapplication.ui.viewmodel.ProcessoCNHViewModel

/**
 * TIPO: Composable Screen
 * FINALIDADE: Selecionar instrutor e criar processo CNH
 */
@Composable
fun EscolhaInstrutorScreen(
    clienteId: Long,
    instrutores: List<InstrutorEntity>,
    tipoProcesso: TipoProcessoCNH,
    viewModel: ProcessoCNHViewModel,
    onConfirmar: () -> Unit
) {

    var instrutorSelecionado by remember {
        mutableStateOf<InstrutorEntity?>(null)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Escolha o Instrutor",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        /* =============================
           LISTA DE INSTRUTORES
           ============================= */
        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(instrutores) { instrutor ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable {
                            instrutorSelecionado = instrutor
                        },
                    colors = CardDefaults.cardColors(
                        containerColor =
                            if (instrutorSelecionado?.id == instrutor.id)
                                MaterialTheme.colorScheme.primaryContainer
                            else
                                MaterialTheme.colorScheme.surface
                    )
                ) {
                    Text(
                        text = instrutor.nome,
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        /* =============================
           BOTÃO CONFIRMAR
           ============================= */
        Button(
            modifier = Modifier.fillMaxWidth(),
            enabled = instrutorSelecionado != null,
            onClick = {
                instrutorSelecionado?.let { instrutor ->

                    viewModel.criarProcesso(
                        clienteId = clienteId,
                        instrutorId = instrutor.id,
                        tipoProcesso = tipoProcesso
                    )

                    onConfirmar()
                }
            }
        ) {
            Text("Confirmar")
        }
    }
}
