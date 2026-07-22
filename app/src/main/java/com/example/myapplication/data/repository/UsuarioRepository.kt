package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.UsuarioDao
import com.example.myapplication.data.local.entity.UsuarioEntity
import kotlinx.coroutines.flow.Flow

class UsuarioRepository(
    private val usuarioDao: UsuarioDao
) {

    fun listarTodos(): Flow<List<UsuarioEntity>> =
        usuarioDao.listarTodos()

    suspend fun buscarPorEmail(email: String): UsuarioEntity? {
        return usuarioDao.buscarPorEmail(email)
    }

    suspend fun inserir(usuario: UsuarioEntity) {
        usuarioDao.inserir(usuario)
    }

    suspend fun atualizar(usuario: UsuarioEntity) {
        usuarioDao.atualizar(usuario)
    }

    suspend fun excluir(usuario: UsuarioEntity) {
        usuarioDao.excluir(usuario)
    }
    suspend fun contarUsuarios(): Int {
        return usuarioDao.contarUsuarios()
    }

}
