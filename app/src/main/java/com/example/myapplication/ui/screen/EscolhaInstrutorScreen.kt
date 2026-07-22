@file:OptIn(ExperimentalMaterial3Api::class)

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

/* ===================================================== */
/* FUNÇÃO AUXILIAR                                       */
/* ===================================================== */

private fun categoriaValida(
    atual: String,
    desejada: String
): Boolean {

    val ordem = listOf("A", "B", "C", "D", "E")

    val atualNormalizada = atual.trim().uppercase()
    val desejadaNormalizada = desejada.trim().uppercase()

    val indexAtual = ordem.indexOf(atualNormalizada)
    val indexDesejada = ordem.indexOf(desejadaNormalizada)

    if (indexAtual == -1 || indexDesejada == -1) return false

    // Apenas progressão (não existe rebaixamento formal)
    return indexDesejada > indexAtual
}

/* ===================================================== */
/* TELA PRINCIPAL                                       */
/* ===================================================== */

@Composable
fun EscolhaInstrutorScreen(
    clienteId: Long,
    instrutores: List<InstrutorEntity>,
    viewModel: ProcessoCNHViewModel,
    onConfirmar: () -> Unit
) {

    var instrutorSelecionado by remember { mutableStateOf<InstrutorEntity?>(null) }
    var tipoProcesso by remember { mutableStateOf(TipoProcessoCNH.PRIMEIRA_HABILITACAO) }
    var expanded by remember { mutableStateOf(false) }

    var categoriaAtual by remember { mutableStateOf("") }
    var categoriaDesejada by remember { mutableStateOf("") }

    val exigeCategorias = when (tipoProcesso) {
        TipoProcessoCNH.ADICAO_CATEGORIA,
        TipoProcessoCNH.MUDANCA_CATEGORIA -> true
        else -> false
    }

    val categoriasValidas =
        !exigeCategorias || categoriaValida(categoriaAtual, categoriaDesejada)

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

        /* ================= LISTA DE INSTRUTORES ================= */

        LazyColumn {
            items(
                items = instrutores,
                key = { it.id }
            ) { instrutor ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable { instrutorSelecionado = instrutor },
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
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        /* ================= TIPO DE PROCESSO ================= */

        Text("Tipo de Processo")

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {

            OutlinedTextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor(),
                readOnly = true,
                value = tipoProcesso.label,
                onValueChange = {},
                label = { Text("Tipo de CNH") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                }
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                TipoProcessoCNH.todas().forEach { tipo ->
                    DropdownMenuItem(
                        text = { Text(tipo.label) },
                        onClick = {
                            tipoProcesso = tipo
                            categoriaAtual = ""
                            categoriaDesejada = ""
                            expanded = false
                        }
                    )
                }
            }
        }

        /* ================= CATEGORIAS ================= */

        if (exigeCategorias) {

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = categoriaAtual,
                onValueChange = { categoriaAtual = it },
                label = { Text("Categoria atual (A–E)") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = categoriaDesejada,
                onValueChange = { categoriaDesejada = it },
                label = { Text("Categoria desejada (A–E)") },
                modifier = Modifier.fillMaxWidth()
            )

            if (categoriaAtual.isNotBlank() && categoriaDesejada.isNotBlank() && !categoriasValidas) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Combinação de categorias inválida",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        /* ================= CONFIRMAR ================= */

        Button(
            onClick = {
                instrutorSelecionado?.let { instrutor ->
                    viewModel.criarProcesso(
                        clienteId = clienteId,
                        instrutorId = instrutor.id,
                        tipoProcesso = tipoProcesso,
                        categoriaAtual = if (exigeCategorias) categoriaAtual.trim().uppercase() else null,
                        categoriaDesejada = if (exigeCategorias) categoriaDesejada.trim().uppercase() else null
                    )
                    onConfirmar()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = instrutorSelecionado != null
        ) {
            Text("Confirmar Processo")
        }

    }
}
