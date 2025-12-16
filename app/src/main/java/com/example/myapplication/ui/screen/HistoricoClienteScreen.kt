package com.example.myapplication.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.local.entity.ProcessoCNHEntity
import com.example.myapplication.data.local.entity.StatusProcessoCNH
import com.example.myapplication.data.local.entity.TipoProcessoCNH
import com.example.myapplication.ui.util.DateUtils
import com.example.myapplication.ui.viewmodel.ProcessoCNHViewModel
import androidx.compose.foundation.clickable
import androidx.compose.material3.Button


/**
 * TIPO: Kotlin File
 * FINALIDADE: Exibir o histórico de processos CNH de um cliente
 */
@Composable
fun HistoricoClienteScreen(
    clienteId: Long,
    viewModel: ProcessoCNHViewModel
) {

    val processos: List<ProcessoCNHEntity> by
    viewModel
        .listarPorCliente(clienteId)
        .collectAsState(initial = emptyList())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Histórico de Processos CNH",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (processos.isEmpty()) {

            Text(
                text = "Nenhum processo encontrado.",
                style = MaterialTheme.typography.bodyMedium
            )

        } else {

            LazyColumn {
                items(processos) { processo ->
                    ProcessoItem(
                        processo = processo,
                        viewModel = viewModel
                    )

                }
            }
        }
    }
}

/* ========================================================= */
/* ITEM DA LISTA                                             */
/* ========================================================= */

/**
 * TIPO: @Composable function
 * FINALIDADE: Exibir um processo CNH individual
 */
@Composable
fun ProcessoItem(
    processo: ProcessoCNHEntity,
    viewModel: ProcessoCNHViewModel
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Text(
                text = textoTipoProcesso(processo.tipoProcesso),
                style = MaterialTheme.typography.titleMedium
            )

            processo.categoriaAtual?.let {
                Text(
                    text = "Categoria: ${processo.categoriaAtual} → ${processo.categoriaDesejada}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }

            Text(
                text = "Data: ${DateUtils.format(processo.dataCriacao)}",
                style = MaterialTheme.typography.bodySmall
            )

            Text(
                text = "Status: ${textoStatusProcesso(processo.status)}",
                style = MaterialTheme.typography.bodyMedium
            )

            /* ================= BOTÕES ================= */

            if (processo.status == StatusProcessoCNH.EM_ANDAMENTO) {

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    Button(
                        onClick = {
                            viewModel.concluirProcesso(processo.id)
                        }
                    ) {
                        Text("Concluir")
                    }

                    Button(
                        onClick = {
                            viewModel.cancelarProcesso(processo.id)
                        }
                    ) {
                        Text("Cancelar")
                    }
                }
            }
        }
    }
}



/* ========================================================= */
/* FUNÇÕES AUXILIARES                                        */
/* ========================================================= */

/**
 * TIPO: function
 * FINALIDADE: Converter tipo do processo em texto legível
 */
fun textoTipoProcesso(
    tipo: TipoProcessoCNH
): String =
    when (tipo) {
        TipoProcessoCNH.PRIMEIRA_HABILITACAO ->
            "Primeira habilitação"
        TipoProcessoCNH.RENOVACAO ->
            "Renovação de CNH"
        TipoProcessoCNH.MUDANCA_CATEGORIA ->
            "Mudança de categoria"
    }

/**
 * TIPO: function
 * FINALIDADE: Converter status do processo em texto legível
 */
fun textoStatusProcesso(
    status: StatusProcessoCNH
): String =
    when (status) {
        StatusProcessoCNH.EM_ANDAMENTO -> "Em andamento"
        StatusProcessoCNH.CONCLUIDO -> "Concluído"
        StatusProcessoCNH.CANCELADO -> "Cancelado"
    }
