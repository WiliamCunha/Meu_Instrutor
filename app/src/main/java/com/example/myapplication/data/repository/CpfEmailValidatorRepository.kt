package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.ClienteDao
import com.example.myapplication.data.local.dao.InstrutorDao
import com.example.myapplication.data.local.dao.UsuarioDao
import com.example.myapplication.domain.TipoRegistro

/**
 * 🔐 Validador GLOBAL
 *
 * CPF   → Cliente + Instrutor
 * Email → Cliente + Instrutor + Usuário
 */
class CpfEmailValidatorRepository(
    private val clienteDao: ClienteDao,
    private val instrutorDao: InstrutorDao,
    private val usuarioDao: UsuarioDao
) {

    /* ===================== CPF ===================== */

    suspend fun cpfJaExiste(cpf: String): Boolean {
        return clienteDao.existeCpf(cpf)
                || instrutorDao.existeCpf(cpf)
    }

    suspend fun cpfJaExisteEmOutroRegistro(
        cpf: String,
        idAtual: Long,
        tipo: TipoRegistro
    ): Boolean {
        return when (tipo) {
            TipoRegistro.CLIENTE ->
                instrutorDao.existeCpf(cpf)
                        || (clienteDao.buscarPorCpf(cpf)?.id ?: -1L) != idAtual

            TipoRegistro.INSTRUTOR ->
                clienteDao.existeCpf(cpf)
                        || (instrutorDao.buscarPorCpf(cpf)?.id ?: -1L) != idAtual

            TipoRegistro.USUARIO -> false
        }
    }

    /* ===================== EMAIL ===================== */

    suspend fun emailJaExiste(email: String): Boolean {
        return clienteDao.contarPorEmail(email) > 0
                || instrutorDao.contarPorEmail(email) > 0
                || usuarioDao.contarPorEmail(email) > 0
    }

    suspend fun emailJaExisteEmOutroRegistro(
        email: String,
        idAtual: Long,
        tipo: TipoRegistro
    ): Boolean {
        return when (tipo) {
            TipoRegistro.CLIENTE ->
                instrutorDao.contarPorEmail(email) > 0
                        || usuarioDao.contarPorEmail(email) > 0
                        || (clienteDao.buscarPorEmail(email)?.id ?: -1L) != idAtual

            TipoRegistro.INSTRUTOR ->
                clienteDao.contarPorEmail(email) > 0
                        || usuarioDao.contarPorEmail(email) > 0
                        || (instrutorDao.buscarPorEmail(email)?.id ?: -1L) != idAtual

            TipoRegistro.USUARIO ->
                clienteDao.contarPorEmail(email) > 0
                        || instrutorDao.contarPorEmail(email) > 0
                        || (usuarioDao.buscarPorEmail(email)?.id ?: -1L) != idAtual
        }
    }
}
