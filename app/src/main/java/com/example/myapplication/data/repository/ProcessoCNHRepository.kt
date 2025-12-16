package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.InstrutorDao
import com.example.myapplication.data.local.dao.ProcessoCNHDao
import com.example.myapplication.data.local.entity.InstrutorEntity
import com.example.myapplication.data.local.entity.ProcessoCNHEntity
import com.example.myapplication.data.local.entity.StatusProcessoCNH
import com.example.myapplication.data.local.entity.TipoProcessoCNH
import kotlinx.coroutines.flow.Flow

/**
 * TIPO: Repository
 * FINALIDADE: Centralizar regras de acesso aos dados CNH
 */
class ProcessoCNHRepository(
    private val instrutorDao: InstrutorDao,
    private val processoCNHDao: ProcessoCNHDao
) {

    /* ================= INSTRUTORES ================= */

    fun listarInstrutoresAtivos(): Flow<List<InstrutorEntity>> {
        return instrutorDao.listarAtivos()
    }

    /* ================= PROCESSOS ================= */

    suspend fun criarProcesso(
        clienteId: Long,
        instrutorId: Long,
        tipoProcesso: TipoProcessoCNH,
        categoriaAtual: String?,
        categoriaDesejada: String?
    ) {
        val processo = ProcessoCNHEntity(
            clienteId = clienteId,
            instrutorId = instrutorId,
            tipoProcesso = tipoProcesso,
            categoriaAtual = categoriaAtual,
            categoriaDesejada = categoriaDesejada
        )
        processoCNHDao.inserir(processo)
    }

    fun listarPorCliente(clienteId: Long): Flow<List<ProcessoCNHEntity>> {
        return processoCNHDao.listarPorCliente(clienteId)
    }

    fun listarTodos(): Flow<List<ProcessoCNHEntity>> {
        return processoCNHDao.listarTodos()
    }

    suspend fun atualizarStatusProcesso(
        processoId: Long,
        novoStatus: StatusProcessoCNH
    ) {
        processoCNHDao.atualizarStatus(
            processoId = processoId,
            novoStatus = novoStatus
        )
    }
}
