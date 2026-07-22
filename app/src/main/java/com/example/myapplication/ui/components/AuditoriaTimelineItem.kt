package com.example.myapplication.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.local.entity.AuditoriaProcessoCNHEntity
import com.example.myapplication.domain.AuditoriaAcao
import com.example.myapplication.ui.util.formatarDataHora
import com.example.myapplication.ui.util.visual
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke


@Composable
fun AuditoriaTimelineItem(
    auditoria: AuditoriaProcessoCNHEntity,
    isUltimo: Boolean = false
) {
    val acaoEnum = runCatching {
        AuditoriaAcao.valueOf(auditoria.acao)
    }.getOrNull()

    val visual = acaoEnum?.visual()

    val background =
        if (isUltimo) MaterialTheme.colorScheme.primaryContainer
        else MaterialTheme.colorScheme.surface

    val border =
        if (isUltimo) BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.primary
        ) else null

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = background),
        border = border
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            if (visual != null) {
                Icon(
                    imageVector = visual.icon,
                    contentDescription = visual.label,
                    tint = visual.color,
                    modifier = Modifier.size(24.dp)
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = visual?.label ?: "Ação",
                    style = MaterialTheme.typography.titleSmall
                )

                if (auditoria.etapaAnterior != null && auditoria.etapaNova != null) {
                    Text(
                        text = "${auditoria.etapaAnterior} → ${auditoria.etapaNova}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ResponsavelChip(nome = auditoria.responsavel)

                    Text(
                        text = auditoria.dataHora.formatarDataHora(),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
