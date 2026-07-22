package com.example.myapplication.ui.util

import com.example.myapplication.domain.AuditoriaAcao

enum class AuditoriaFiltro(val label: String, val acao: AuditoriaAcao?) {
    TODOS("Todos", null),
    CRIADO("Criado", AuditoriaAcao.CRIADO),
    AVANCO("Avanço", AuditoriaAcao.AVANCO_ETAPA),
    CONCLUIDO("Concluído", AuditoriaAcao.CONCLUIDO),
    ATUALIZADO("Atualizado", AuditoriaAcao.ATUALIZADO),
    EXCLUIDO("Excluído", AuditoriaAcao.EXCLUIDO)
}
