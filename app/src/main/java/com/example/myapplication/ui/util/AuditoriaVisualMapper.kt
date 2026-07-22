package com.example.myapplication.ui.util

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Delete
import androidx.compose.ui.graphics.Color
import com.example.myapplication.domain.AuditoriaAcao

data class AuditoriaVisual(
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val color: Color,
    val label: String
)

fun AuditoriaAcao.visual(): AuditoriaVisual =
    when (this) {

        AuditoriaAcao.CRIADO ->
            AuditoriaVisual(
                icon = Icons.Filled.PlayArrow,
                color = Color(0xFF2E7D32), // verde
                label = "Processo criado"
            )

        AuditoriaAcao.AVANCO_ETAPA ->
            AuditoriaVisual(
                icon = Icons.Filled.Flag,
                color = Color(0xFF1565C0), // azul
                label = "Avanço de etapa"
            )

        AuditoriaAcao.ATUALIZADO ->
            AuditoriaVisual(
                icon = Icons.Filled.Edit,
                color = Color(0xFFF9A825), // amarelo
                label = "Processo atualizado"
            )

        AuditoriaAcao.CONCLUIDO ->
            AuditoriaVisual(
                icon = Icons.Filled.CheckCircle,
                color = Color(0xFF2E7D32), // verde
                label = "Processo concluído"
            )

        AuditoriaAcao.EXCLUIDO ->
            AuditoriaVisual(
                icon = Icons.Filled.Delete,
                color = Color(0xFFC62828), // vermelho
                label = "Processo excluído"
            )

        // 🔐 NOVO – SEGURANÇA
        AuditoriaAcao.ACESSO_NEGADO ->
            AuditoriaVisual(
                icon = Icons.Filled.Block,
                color = Color(0xFF6A1B9A), // roxo
                label = "Acesso negado"
            )
    }
