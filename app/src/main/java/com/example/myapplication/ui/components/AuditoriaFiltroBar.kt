package com.example.myapplication.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.util.AuditoriaFiltro

@Composable
fun AuditoriaFiltroBar(
    filtroSelecionado: AuditoriaFiltro,
    onFiltroSelecionado: (AuditoriaFiltro) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(bottom = 12.dp)
    ) {
        AuditoriaFiltro.values().forEach { filtro ->
            FilterChip(
                selected = filtro == filtroSelecionado,
                onClick = { onFiltroSelecionado(filtro) },
                label = { Text(filtro.label) },
                colors = FilterChipDefaults.filterChipColors(
                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    }
}
