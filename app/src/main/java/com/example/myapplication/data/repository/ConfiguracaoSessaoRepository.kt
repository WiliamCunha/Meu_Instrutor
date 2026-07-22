package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.ConfiguracaoSessaoDao
import com.example.myapplication.domain.PerfilUsuario

class ConfiguracaoSessaoRepository(
    private val dao: ConfiguracaoSessaoDao
) {
    suspend fun obterMinutosSessao(perfil: PerfilUsuario): Int? {
        return dao.obterMinutosPorPerfil(perfil)
    }
}
