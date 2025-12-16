package com.example.myapplication.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication.data.local.entity.InstrutorEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface InstrutorDao {

    @Query("SELECT * FROM instrutores WHERE ativo = 1 ORDER BY nome")
    fun listarAtivos(): Flow<List<InstrutorEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(instrutor: InstrutorEntity)

    @Query("SELECT * FROM instrutores WHERE id = :id")
    suspend fun buscarPorId(id: Long): InstrutorEntity?

}
