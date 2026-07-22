package com.example.myapplication.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication.data.local.entity.AuditoriaAutenticacaoEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AuditoriaAutenticacaoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(evento: AuditoriaAutenticacaoEntity)

    @Query("SELECT * FROM auditoria_autenticacao ORDER BY dataHora DESC")
    fun listarTodos(): Flow<List<AuditoriaAutenticacaoEntity>>
}
