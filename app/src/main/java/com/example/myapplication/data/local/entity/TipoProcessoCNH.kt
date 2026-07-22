package com.example.myapplication.data.local.entity

/**
 * TIPO: Enum
 * FINALIDADE: Representar os tipos reais de processo CNH
 */
enum class TipoProcessoCNH(val label: String) {

    PRIMEIRA_HABILITACAO("Primeira habilitação"),

    ADICAO_CATEGORIA("Adição de categoria"),

    MUDANCA_CATEGORIA("Mudança de categoria"),

    RENOVACAO("Renovação"),

    RENOVACAO_SEM_EXERCICIO_PROFISSIONAL(
        "Renovação sem exercício de categoria C/D/E"
    ),

    SEGUNDA_VIA("Segunda via");

    companion object {
        fun todas(): List<TipoProcessoCNH> = values().toList()
    }
}
