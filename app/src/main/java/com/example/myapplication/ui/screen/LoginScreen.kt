package com.example.myapplication.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.repository.AuditoriaAutenticacaoRepository
import com.example.myapplication.data.session.SessionManager
import com.example.myapplication.data.session.SessionStorage
import com.example.myapplication.ui.common.AppScaffold
import com.example.myapplication.ui.viewmodel.UsuarioViewModel
import kotlinx.coroutines.launch

/**
 * Tela de Login do sistema
 *
 * Responsabilidades:
 * - Capturar e-mail e senha
 * - Solicitar autenticação ao ViewModel
 * - Salvar sessão do usuário autenticado
 * - Registrar auditoria de login
 * - Navegar para Menu ou Criar Conta
 */
@Composable
fun LoginScreen(
    usuarioViewModel: UsuarioViewModel,
    auditoriaRepository: AuditoriaAutenticacaoRepository,
    onLoginSuccess: () -> Unit,
    onCriarConta: () -> Unit
) {
    /* =========================
       🧠 ESTADOS DA TELA
       ========================= */
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var erro by remember { mutableStateOf<String?>(null) }

    /* =========================
       🔁 COROUTINE SCOPE
       ========================= */
    val scope = rememberCoroutineScope()

    /* =========================
       🔐 SESSION MANAGER
       ========================= */
    val context = LocalContext.current
    val sessionManager = remember {
        SessionManager(SessionStorage(context))
    }

    AppScaffold { padding, showMessage ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text("Login", style = MaterialTheme.typography.titleLarge)

            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    erro = null
                },
                label = { Text("E-mail") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = senha,
                onValueChange = {
                    senha = it
                    erro = null
                },
                label = { Text("Senha") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            erro?.let {
                Text(it, color = MaterialTheme.colorScheme.error)
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {

                    erro = null

                    /**
                     * A UI chama o ViewModel.
                     * O ViewModel retorna o usuário via callback.
                     */
                    usuarioViewModel.loginUsuario(
                        email = email,
                        senha = senha
                    ) { usuario ->

                        if (usuario != null) {

                            // ⚠️ AGORA SIM: chamadas suspend dentro de coroutine
                            scope.launch {

                                // Salva sessão
                                sessionManager.salvarSessao(
                                    usuarioId = usuario.id,
                                    email = usuario.email,
                                    perfil = usuario.perfil
                                )

                                // Auditoria
                                runCatching {
                                    auditoriaRepository.registrar(
                                        email = usuario.email,
                                        acao = "LOGIN",
                                        origem = "LoginScreen"
                                    )
                                }

                                showMessage("Login realizado com sucesso")
                                onLoginSuccess()
                            }

                        } else {
                            erro = "E-mail ou senha inválidos"
                        }
                    }
                }
            ) {
                Text("Entrar")
            }

            TextButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = onCriarConta
            ) {
                Text("Criar conta")
            }
        }
    }
}
