package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.AuditoriaAutenticacaoDao
import com.example.myapplication.data.local.entity.AuditoriaAutenticacaoEntity

class AuditoriaAutenticacaoRepository(
    private val dao: AuditoriaAutenticacaoDao
) {

    suspend fun registrar(
        email: String,
        acao: String,
        origem: String
    ) {
        dao.inserir(
            AuditoriaAutenticacaoEntity(
                email = email,
                acao = acao,
                origem = origem
            )
        )
    }

    fun listarTodos() = dao.listarTodos()
}
