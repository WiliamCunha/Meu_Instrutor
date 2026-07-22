package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.InstrutorDao
import com.example.myapplication.data.local.entity.InstrutorEntity
import kotlinx.coroutines.flow.Flow

/**
 * 🧠 Camada intermediária entre ViewModel e DAO.
 * Centraliza regras de acesso aos dados de Instrutor.
 */
class InstrutorRepository(
    private val dao: InstrutorDao
) {
    // 📋 Fluxo reativo de instrutores
    // Retorna todos os instrutores como Flow para observação reativa
    fun listarTodos(): Flow<List<InstrutorEntity>> = dao.listarTodos()

    // 🔍 Busca um instrutor por ID
    // Faz a busca de um instrutor com base no ID, retornando null caso não exista
    suspend fun buscarPorId(id: Long): InstrutorEntity? =
        dao.buscarPorId(id)

    // ➕ Criação de novo instrutor
    // Insere um novo instrutor no banco de dados
    suspend fun inserir(instrutor: InstrutorEntity) =
        dao.inserir(instrutor)

    // ✏️ Atualização de instrutor
    // Atualiza os dados de um instrutor no banco de dados
    suspend fun atualizar(instrutor: InstrutorEntity) =
        dao.atualizar(instrutor)

    // 🗑️ Exclusão de instrutor
    // Exclui um instrutor do banco de dados
    suspend fun deletar(instrutor: InstrutorEntity) =
        dao.deletar(instrutor)

    suspend fun emailJaExiste(email: String): Boolean {
        return dao.contarPorEmail(email) > 0
    }

}
