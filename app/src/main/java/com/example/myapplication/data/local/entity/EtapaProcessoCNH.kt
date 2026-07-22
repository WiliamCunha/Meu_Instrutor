package com.example.myapplication.data.local.entity

/**
 * TIPO: Enum
 * FINALIDADE: Representar as etapas do processo CNH
 */
enum class EtapaProcessoCNH(val label: String) {

    CRIADO("Processo criado"),
    DOCUMENTACAO("Documentação"),
    EXAMES("Exames"),
    AULAS_PROVAS("Aulas e provas"),
    CONCLUIDO("Concluído"),
    CANCELADO("Cancelado");

    fun proxima(): EtapaProcessoCNH? =
        when (this) {
            CRIADO -> DOCUMENTACAO
            DOCUMENTACAO -> EXAMES
            EXAMES -> AULAS_PROVAS
            AULAS_PROVAS -> CONCLUIDO
            CONCLUIDO, CANCELADO -> null
        }
}
