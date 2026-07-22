package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.ClienteDao
import com.example.myapplication.data.local.entity.ClienteEntity
import kotlinx.coroutines.flow.Flow

class ClienteRepository(
    private val clienteDao: ClienteDao
) {

    fun listarTodos(): Flow<List<ClienteEntity>> =
        clienteDao.listarTodos()

    suspend fun buscarPorId(id: Long): ClienteEntity? =
        clienteDao.buscarPorId(id)

    suspend fun inserir(cliente: ClienteEntity): Long =
        clienteDao.inserir(cliente)

    suspend fun atualizar(cliente: ClienteEntity) =
        clienteDao.atualizar(cliente)

    suspend fun deletar(cliente: ClienteEntity) =
        clienteDao.deletar(cliente)

}
