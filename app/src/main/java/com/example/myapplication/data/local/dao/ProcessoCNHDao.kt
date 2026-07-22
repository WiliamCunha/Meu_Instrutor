package com.example.myapplication.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication.data.local.entity.EtapaProcessoCNH
import com.example.myapplication.data.local.entity.ProcessoCNHEntity
import com.example.myapplication.data.local.entity.StatusProcessoCNH
import kotlinx.coroutines.flow.Flow

@Dao
interface ProcessoCNHDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(processo: ProcessoCNHEntity)

    @Query("""
    SELECT *
    FROM processo_cnh
    WHERE clienteId = :clienteId
    ORDER BY dataCriacao DESC
""")
    fun listarPorCliente(clienteId: Long): Flow<List<ProcessoCNHEntity>>


    @Query("""
        UPDATE processo_cnh
        SET status = :novoStatus
        WHERE id = :processoId
    """)
    suspend fun atualizarStatus(
        processoId: Long,
        novoStatus: StatusProcessoCNH
    )

    @Query("""
        UPDATE processo_cnh
        SET etapa = :novaEtapa
        WHERE id = :processoId
    """)
    suspend fun atualizarEtapa(
        processoId: Long,
        novaEtapa: EtapaProcessoCNH
    )
}
