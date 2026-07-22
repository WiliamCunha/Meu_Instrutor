package com.example.myapplication.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.local.entity.AuditoriaInstrutorEntity
import com.example.myapplication.domain.AuditoriaAcao
import com.example.myapplication.ui.util.formatarDataHora

@Composable
fun AuditoriaInstrutorItem(
    auditoria: AuditoriaInstrutorEntity
) {
    val (icone, cor) = when (auditoria.acao) {
        AuditoriaAcao.CRIADO ->
            Icons.Default.CheckCircle to Color(0xFF2E7D32)

        AuditoriaAcao.ATUALIZADO ->
            Icons.Default.Edit to Color(0xFF1565C0)

        AuditoriaAcao.EXCLUIDO ->
            Icons.Default.Delete to Color(0xFFC62828)

        else ->
            Icons.Default.Info to MaterialTheme.colorScheme.primary
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {

            Icon(
                imageVector = icone,
                contentDescription = null,
                tint = cor,
                modifier = Modifier
                    .size(32.dp)
                    .padding(end = 8.dp)
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = auditoria.descricao,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Usuário: ${auditoria.usuario}",
                    style = MaterialTheme.typography.bodySmall
                )

                Text(
                    text = auditoria.dataHora.formatarDataHora(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.outline
                )
            }
        }
    }
}
