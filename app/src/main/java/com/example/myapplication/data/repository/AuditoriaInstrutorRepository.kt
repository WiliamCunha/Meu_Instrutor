package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.AuditoriaInstrutorDao
import com.example.myapplication.data.local.entity.AuditoriaInstrutorEntity
import kotlinx.coroutines.flow.Flow

class AuditoriaInstrutorRepository(
    private val dao: AuditoriaInstrutorDao
) {
    fun listarPorInstrutor(instrutorId: Long): Flow<List<AuditoriaInstrutorEntity>> {
        return dao.listarPorInstrutor(instrutorId)
    }

    suspend fun registrar(entity: AuditoriaInstrutorEntity) {
        dao.inserir(entity)
    }
}
