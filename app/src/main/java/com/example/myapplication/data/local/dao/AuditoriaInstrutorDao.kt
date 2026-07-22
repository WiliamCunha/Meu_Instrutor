package com.example.myapplication.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.myapplication.data.local.entity.AuditoriaInstrutorEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AuditoriaInstrutorDao {

    @Insert
    suspend fun inserir(auditoria: AuditoriaInstrutorEntity)

    @Query("""
        SELECT * FROM auditoria_instrutor
        WHERE instrutorId = :instrutorId
        ORDER BY dataHora DESC
    """)
    fun listarPorInstrutor(instrutorId: Long): Flow<List<AuditoriaInstrutorEntity>>
}
