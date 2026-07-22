package com.example.myapplication.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.local.entity.AuditoriaProcessoCNHEntity
import com.example.myapplication.domain.AuditoriaAcao
import com.example.myapplication.ui.util.formatarDataHora

@Composable
fun AuditoriaItem(
    auditoria: AuditoriaProcessoCNHEntity
) {
    val descricao = when (auditoria.acao) {
        AuditoriaAcao.CRIADO.name ->
            "Processo criado"

        AuditoriaAcao.AVANCO_ETAPA.name ->
            "Avanço de etapa"

        AuditoriaAcao.CONCLUIDO.name ->
            "Processo concluído"

        else ->
            "Ação desconhecida"
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                text = descricao,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Responsável: ${auditoria.responsavel}",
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
