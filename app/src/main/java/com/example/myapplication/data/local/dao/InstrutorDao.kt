package com.example.myapplication.data.local.dao

import androidx.room.*
import com.example.myapplication.data.local.entity.InstrutorEntity
import kotlinx.coroutines.flow.Flow

/**
 * 🗂️ DAO responsável por todas as operações de banco
 * relacionadas aos instrutores.
 */
@Dao
interface InstrutorDao {

    // 📋 Lista todos os instrutores em ordem alfabética
    @Query("SELECT * FROM instrutores ORDER BY nome ASC")
    fun listarTodos(): Flow<List<InstrutorEntity>>

    // 🔍 Busca um instrutor pelo ID
    @Query("SELECT * FROM instrutores WHERE id = :id LIMIT 1")
    suspend fun buscarPorId(id: Long): InstrutorEntity?

    // 🔍 Busca instrutor pelo CPF
    @Query("SELECT * FROM instrutores WHERE cpf = :cpf LIMIT 1")
    suspend fun buscarPorCpf(cpf: String): InstrutorEntity?

    // 🔍 Busca instrutor pelo e-mail
    @Query("SELECT * FROM instrutores WHERE email = :email LIMIT 1")
    suspend fun buscarPorEmail(email: String): InstrutorEntity?

    // 📍 Verifica se o CPF já existe no banco
    @Query("SELECT EXISTS(SELECT 1 FROM instrutores WHERE cpf = :cpf)")
    suspend fun existeCpf(cpf: String): Boolean

    // 📧 Conta e-mails iguais
    @Query("SELECT COUNT(*) FROM instrutores WHERE email = :email")
    suspend fun contarPorEmail(email: String): Int

    // ➕ Insere um novo instrutor (sem sobrescrita silenciosa)
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun inserir(instrutor: InstrutorEntity)

    // ✏️ Atualiza dados do instrutor
    @Update
    suspend fun atualizar(instrutor: InstrutorEntity)

    // 🗑️ Remove o instrutor
    @Delete
    suspend fun deletar(instrutor: InstrutorEntity)
}
