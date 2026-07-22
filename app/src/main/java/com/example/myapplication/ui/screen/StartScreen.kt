package com.example.myapplication.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.session.SessionManager
import com.example.myapplication.data.session.SessionStorage
import com.example.myapplication.ui.common.AppScaffold

@Composable
fun StartScreen(
    onLogin: () -> Unit,
    onCadastrar: () -> Unit,
    onHome: () -> Unit
) {
    val context = LocalContext.current
    val sessionManager = remember {
        SessionManager(SessionStorage(context))
    }

    // 🔐 DECISÃO AUTOMÁTICA DE ROTA
    AppScaffold { padding, showMessage ->

        LaunchedEffect(Unit) {
            val logado = sessionManager.usuarioLogado()
            val expirou = sessionManager.sessaoExpirada()

            when {
                // ✅ Sessão válida
                logado -> {
                    onHome()
                }

                // ⏱️ Sessão expirada
                expirou -> {
                    sessionManager.limparSessao()

                    // 🔔 Feedback visual
                    showMessage("Sessão expirada. Faça login novamente.")

                    onLogin()
                }

                // ❌ Nunca logado
                else -> {
                    onLogin()
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Meu Instrutor",
                    style = MaterialTheme.typography.headlineMedium
                )

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onLogin
                ) {
                    Text("Entrar")
                }

                OutlinedButton(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onCadastrar
                ) {
                    Text("Criar conta")
                }
            }
        }
    }
}
