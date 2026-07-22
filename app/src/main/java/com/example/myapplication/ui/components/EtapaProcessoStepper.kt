package com.example.myapplication.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.local.entity.EtapaProcessoCNH

/**
 * TIPO: Composable
 * FINALIDADE: Exibir timeline visual das etapas do processo CNH
 */
@Composable
fun EtapaProcessoStepper(
    etapaAtual: EtapaProcessoCNH
) {

    val etapas = EtapaProcessoCNH.values().filter {
        it != EtapaProcessoCNH.CANCELADO
    }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        etapas.forEachIndexed { index, etapa ->

            val concluida = etapa.ordinal < etapaAtual.ordinal
            val atual = etapa == etapaAtual

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Box(
                    modifier = Modifier
                        .size(16.dp)
                        .clip(CircleShape)
                        .background(
                            when {
                                atual -> MaterialTheme.colorScheme.primary
                                concluida -> MaterialTheme.colorScheme.primaryContainer
                                else -> MaterialTheme.colorScheme.surfaceVariant
                            }
                        )
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = etapa.label,
                    style = MaterialTheme.typography.bodyMedium,
                    color =
                        if (atual) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.onSurface
                )
            }

            if (index < etapas.lastIndex) {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}
