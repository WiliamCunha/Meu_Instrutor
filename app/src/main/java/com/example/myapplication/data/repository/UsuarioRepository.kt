package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.UsuarioDao
import com.example.myapplication.data.local.entity.UsuarioEntity
import kotlinx.coroutines.flow.Flow

class UsuarioRepository(
    private val usuarioDao: UsuarioDao
) {

    suspend fun inserir(usuario: UsuarioEntity) {
        usuarioDao.inserir(usuario)
    }

    fun listarTodos(): Flow<List<UsuarioEntity>> {
        return usuarioDao.listarTodos()
    }
}
