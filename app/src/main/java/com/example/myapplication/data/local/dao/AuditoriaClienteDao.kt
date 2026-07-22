package com.example.myapplication.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication.data.local.entity.AuditoriaClienteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AuditoriaClienteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(auditoria: AuditoriaClienteEntity)

    @Query("""
        SELECT * FROM auditoria_cliente
        WHERE clienteId = :clienteId
        ORDER BY dataHora DESC
    """)
    fun listarPorCliente(clienteId: Long): Flow<List<AuditoriaClienteEntity>>
}
