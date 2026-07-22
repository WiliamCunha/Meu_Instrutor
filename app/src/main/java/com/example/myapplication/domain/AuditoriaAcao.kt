package com.example.myapplication.domain

/**
 * Enum central de auditoria do sistema.
 * Usado por Cliente, Instrutor, Usuário e Processos.
 */
enum class AuditoriaAcao {

    // 📌 CRUD
    CRIADO,
    ATUALIZADO,
    EXCLUIDO,

    // 🔄 Fluxos de processo
    AVANCO_ETAPA,
    CONCLUIDO,

    // 🔐 Segurança
    ACESSO_NEGADO
}
