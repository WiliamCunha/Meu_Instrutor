package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.entity.UsuarioEntity
import com.example.myapplication.data.repository.UsuarioRepository
import com.example.myapplication.domain.PerfilUsuario
import com.example.myapplication.util.PasswordUtils
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

/**
 * ViewModel responsável por todas as regras de negócio
 * relacionadas a usuários do sistema.
 */
class UsuarioViewModel(
    private val repository: UsuarioRepository
) : ViewModel() {

    /**
     * Lista reativa de usuários (observada pela UI).
     */
    val usuarios: StateFlow<List<UsuarioEntity>> =
        repository.listarTodos()
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                emptyList()
            )

    /**
     * Realiza login de forma segura.
     * - Valida email e senha com hash
     * - Retorna o usuário autenticado ou null
     */
    fun loginUsuario(
        email: String,
        senha: String,
        onResultado: (UsuarioEntity?) -> Unit
    ) {
        viewModelScope.launch {
            val usuario = withContext(Dispatchers.IO) {
                val emailNormalizado = email.trim().lowercase()
                val usuarioBanco = repository.buscarPorEmail(emailNormalizado)

                if (
                    usuarioBanco != null &&
                    PasswordUtils.verificarSenha(senha, usuarioBanco.senha)
                ) {
                    usuarioBanco
                } else {
                    null
                }
            }

            onResultado(usuario)
        }
    }

    /**
     * Cria um novo usuário.
     * - Valida campos
     * - Impede duplicidade
     * - Define ADMIN para o primeiro usuário
     */
    fun criarUsuario(
        nome: String,
        email: String,
        senha: String,
        onErro: (String) -> Unit,
        onSucesso: () -> Unit
    ) {
        val nomeLimpo = nome.trim()
        val emailNormalizado = email.trim().lowercase()

        if (nomeLimpo.isEmpty()) {
            onErro("Informe o nome")
            return
        }

        if (!PasswordUtils.emailValido(emailNormalizado)) {
            onErro("Email inválido")
            return
        }

        if (!PasswordUtils.senhaValida(senha)) {
            onErro("A senha deve ter ao menos 8 caracteres")
            return
        }

        viewModelScope.launch {
            try {
                val totalUsuarios = withContext(Dispatchers.IO) {
                    repository.contarUsuarios()
                }

                val existente = withContext(Dispatchers.IO) {
                    repository.buscarPorEmail(emailNormalizado)
                }

                if (existente != null) {
                    onErro("Já existe um usuário com este e-mail")
                    return@launch
                }

                val perfilInicial =
                    if (totalUsuarios == 0) PerfilUsuario.ADMIN
                    else PerfilUsuario.USUARIO

                withContext(Dispatchers.IO) {
                    repository.inserir(
                        UsuarioEntity(
                            nome = nomeLimpo,
                            email = emailNormalizado,
                            senha = PasswordUtils.hashSenha(senha),
                            perfil = perfilInicial
                        )
                    )
                }

                onSucesso()

            } catch (e: Exception) {
                onErro("Erro ao criar usuário")
            }
        }
    }

    /**
     * Atualiza os dados de um usuário existente.
     * - Atualiza senha apenas se informada
     */
    fun atualizarUsuarioSeguro(
        usuario: UsuarioEntity,
        novaSenha: String?,
        onErro: (String) -> Unit,
        onSucesso: () -> Unit
    ) {
        viewModelScope.launch {
            try {
                val usuarioAtualizado =
                    if (!novaSenha.isNullOrBlank()) {
                        if (!PasswordUtils.senhaValida(novaSenha)) {
                            onErro("Senha inválida")
                            return@launch
                        }
                        usuario.copy(
                            senha = PasswordUtils.hashSenha(novaSenha)
                        )
                    } else {
                        usuario
                    }

                withContext(Dispatchers.IO) {
                    repository.atualizar(usuarioAtualizado)
                }

                onSucesso()
            } catch (e: Exception) {
                onErro("Erro ao atualizar usuário")
            }
        }
    }

    /**
     * Exclui um usuário do sistema.
     * Usado na tela de gerenciamento de usuários.
     */
    fun excluirUsuario(usuario: UsuarioEntity) {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                repository.excluir(usuario)
            }
        }
    }
}
