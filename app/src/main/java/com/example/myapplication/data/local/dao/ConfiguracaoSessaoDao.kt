package com.example.myapplication.data.local.dao

import androidx.room.Dao
import androidx.room.Query
import com.example.myapplication.domain.PerfilUsuario
import kotlinx.coroutines.flow.Flow

@Dao
interface ConfiguracaoSessaoDao {

    @Query("""
        SELECT minutosSessao
        FROM configuracao_sessao
        WHERE perfil = :perfil
    """)
    suspend fun obterMinutosPorPerfil(perfil: PerfilUsuario): Int?
}
