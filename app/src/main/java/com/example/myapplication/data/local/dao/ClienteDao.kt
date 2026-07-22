package com.example.myapplication.data.local.dao

import androidx.room.*
import com.example.myapplication.data.local.entity.ClienteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ClienteDao {

    @Query("SELECT * FROM clientes ORDER BY nome ASC")
    fun listarTodos(): Flow<List<ClienteEntity>>

    @Query("SELECT * FROM clientes WHERE id = :id LIMIT 1")
    suspend fun buscarPorId(id: Long): ClienteEntity?

    // 🔍 Busca cliente pelo CPF
    @Query("SELECT * FROM clientes WHERE cpf = :cpf LIMIT 1")
    suspend fun buscarPorCpf(cpf: String): ClienteEntity?

    // 🔍 Busca cliente pelo e-mail
    @Query("SELECT * FROM clientes WHERE email = :email LIMIT 1")
    suspend fun buscarPorEmail(email: String): ClienteEntity?

    // 🔎 Verifica se o CPF já existe
    @Query("SELECT EXISTS(SELECT 1 FROM clientes WHERE cpf = :cpf)")
    suspend fun existeCpf(cpf: String): Boolean

    // 📧 Conta e-mails iguais
    @Query("SELECT COUNT(*) FROM clientes WHERE email = :email")
    suspend fun contarPorEmail(email: String): Int

    // 🚫 Impede sobrescrita silenciosa
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun inserir(cliente: ClienteEntity): Long

    @Update
    suspend fun atualizar(cliente: ClienteEntity)

    @Delete
    suspend fun deletar(cliente: ClienteEntity)
}
