package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.AuditoriaClienteDao
import com.example.myapplication.data.local.entity.AuditoriaClienteEntity
import kotlinx.coroutines.flow.Flow

class AuditoriaClienteRepository(
    private val dao: AuditoriaClienteDao
) {

    suspend fun registrar(auditoria: AuditoriaClienteEntity) =
        dao.inserir(auditoria)

    fun listarPorCliente(clienteId: Long): Flow<List<AuditoriaClienteEntity>> =
        dao.listarPorCliente(clienteId)
}
