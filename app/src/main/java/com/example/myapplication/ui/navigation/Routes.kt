package com.example.myapplication.ui.navigation

import com.example.myapplication.data.local.entity.TipoProcessoCNH

sealed class Routes(val route: String) {

    object EscolhaInstrutor : Routes(
        "escolha_instrutor/{clienteId}/{tipoProcesso}"
    ) {
        fun criarRota(
            clienteId: Long,
            tipoProcesso: TipoProcessoCNH
        ): String {
            return "escolha_instrutor/$clienteId/${tipoProcesso.name}"
        }
    }

    object HistoricoCliente : Routes(
        "historico_cliente/{clienteId}"
    ) {
        fun criarRota(clienteId: Long): String {
            return "historico_cliente/$clienteId"
        }
    }
}
