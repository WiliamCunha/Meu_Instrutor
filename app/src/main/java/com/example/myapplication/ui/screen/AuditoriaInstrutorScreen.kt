package com.example.myapplication.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.myapplication.ui.common.AppScaffold
import com.example.myapplication.ui.components.AuditoriaInstrutorItem
import com.example.myapplication.ui.viewmodel.AuditoriaInstrutorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuditoriaInstrutorScreen(
    navController: NavHostController,
    instrutorId: Long,
    viewModel: AuditoriaInstrutorViewModel
) {
    // 🔹 Carrega auditorias ao entrar na tela
    LaunchedEffect(instrutorId) {
        viewModel.carregarAuditorias(instrutorId)
    }

    val auditorias by viewModel.auditorias.collectAsState()

    AppScaffold(
        topBar = {
            TopAppBar(
                title = { Text("Auditoria do Instrutor") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { padding, _ ->

        if (auditorias.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Text("Nenhuma auditoria registrada")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(auditorias) { auditoria ->
                    AuditoriaInstrutorItem(auditoria = auditoria)
                }
            }
        }
    }
}
