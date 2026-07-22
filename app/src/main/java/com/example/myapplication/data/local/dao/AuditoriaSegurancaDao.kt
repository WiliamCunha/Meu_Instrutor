package com.example.myapplication.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication.data.local.entity.AuditoriaSegurancaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AuditoriaSegurancaDao {

    @Query("SELECT COUNT(*) > 0 FROM auditoria_seguranca")
    fun existeAlertaRecente(): Flow<Boolean>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(alerta: AuditoriaSegurancaEntity)
}
