package com.example.myapplication.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.common.AppScaffold
import com.example.myapplication.ui.viewmodel.AuditoriaSegurancaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuditoriaSegurancaScreen(
    viewModel: AuditoriaSegurancaViewModel,
    onVoltar: () -> Unit
) {
    // 🔔 Observa se existe alerta ativo
    val alertaAtivo by viewModel.alertaAtivo.collectAsState()

    AppScaffold(
        topBar = {
            TopAppBar(
                title = { Text("Auditoria de Segurança") },
                // 🔙 Botão de voltar desacoplado da navegação
                navigationIcon = {
                    IconButton(onClick = onVoltar) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                }
            )
        }
    ) { padding, _ ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // ⚠ Exibe alerta visual quando houver risco detectado
            if (alertaAtivo) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "⚠ Alerta Ativo",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = "Foram detectadas tentativas suspeitas de acesso recentemente."
                        )
                    }
                }
            } else {
                // ℹ Estado normal sem incidentes
                Text(
                    text = "Nenhum alerta de segurança ativo no momento.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
