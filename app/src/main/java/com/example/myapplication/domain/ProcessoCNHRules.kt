package com.example.myapplication.domain

import com.example.myapplication.data.local.entity.EtapaProcessoCNH
import com.example.myapplication.data.local.entity.TipoProcessoCNH

/**
 * TIPO: Object
 * FINALIDADE: Centralizar regras do workflow CNH
 */
object ProcessoCNHRules {

    fun podeAvancar(
        tipo: TipoProcessoCNH,
        etapaAtual: EtapaProcessoCNH
    ): Boolean {

        if (etapaAtual == EtapaProcessoCNH.CANCELADO ||
            etapaAtual == EtapaProcessoCNH.CONCLUIDO
        ) return false

        return when (tipo) {

            TipoProcessoCNH.PRIMEIRA_HABILITACAO,
            TipoProcessoCNH.ADICAO_CATEGORIA,
            TipoProcessoCNH.MUDANCA_CATEGORIA ->
                etapaAtual.proxima() != null

            TipoProcessoCNH.RENOVACAO,
            TipoProcessoCNH.RENOVACAO_SEM_EXERCICIO_PROFISSIONAL,
            TipoProcessoCNH.SEGUNDA_VIA ->
                etapaAtual == EtapaProcessoCNH.CRIADO ||
                        etapaAtual == EtapaProcessoCNH.DOCUMENTACAO
        }
    }

    fun proximaEtapaPermitida(
        tipo: TipoProcessoCNH,
        etapaAtual: EtapaProcessoCNH
    ): EtapaProcessoCNH? {

        if (!podeAvancar(tipo, etapaAtual)) return null

        return when (tipo) {

            TipoProcessoCNH.RENOVACAO,
            TipoProcessoCNH.RENOVACAO_SEM_EXERCICIO_PROFISSIONAL,
            TipoProcessoCNH.SEGUNDA_VIA ->

                if (etapaAtual == EtapaProcessoCNH.DOCUMENTACAO)
                    EtapaProcessoCNH.CONCLUIDO
                else
                    EtapaProcessoCNH.DOCUMENTACAO

            else -> etapaAtual.proxima()
        }
    }
}
