package com.example.myapplication.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.myapplication.data.repository.AuditoriaAutenticacaoRepository
import com.example.myapplication.data.session.SessionManager
import com.example.myapplication.domain.PerfilUsuario
import com.example.myapplication.ui.common.AppScaffold
import com.example.myapplication.ui.navigation.Routes
import com.example.myapplication.ui.util.NotificacaoSessao
import com.example.myapplication.ui.viewmodel.AuditoriaSegurancaViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    navController: NavHostController,
    sessionManager: SessionManager,
    auditoriaSegurancaViewModel: AuditoriaSegurancaViewModel,
    auditoriaAutenticacaoRepository: AuditoriaAutenticacaoRepository
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var perfil by remember { mutableStateOf<PerfilUsuario?>(null) }
    var alertasSilenciados by remember { mutableStateOf(false) }

    // 🔄 Carrega dados da sessão
    LaunchedEffect(Unit) {
        sessionManager.renovarSessao()
        perfil = sessionManager.obterPerfil()
        alertasSilenciados = sessionManager.alertasSilenciados()
    }

    // Enquanto carrega
    if (perfil == null) return

    // 🔔 Alerta de segurança
    val alertaAtivo by auditoriaSegurancaViewModel
        .alertaAtivo
        .collectAsState()

    // 🔁 Sincroniza silêncio com ViewModel
    LaunchedEffect(alertasSilenciados) {
        auditoriaSegurancaViewModel.atualizarEstadoSilencio(alertasSilenciados)
    }

    // ⏱️ Aviso “sessão expira em 1 minuto”
    var avisoMostrado by remember { mutableStateOf(false) }

    AppScaffold(
        topBar = {
            TopAppBar(
                title = { Text("Meu Instrutor") }
            )
        }
    ) { padding, showMessage ->

        // ⏱️ Loop de monitoramento da sessão
        LaunchedEffect(Unit) {
            while (true) {
                delay(10_000)

                if (!avisoMostrado && sessionManager.sessaoExpiraEmAte(60)) {
                    avisoMostrado = true

                    NotificacaoSessao.avisarSessaoExpirando(context)

                    // 🔔 Snackbar simples (sem ação)
                    showMessage("Sua sessão expira em 1 minuto.")
                }

                if (sessionManager.tempoRestanteSessaoMillis() > 60_000) {
                    avisoMostrado = false
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // ⚠ ALERTA VISUAL (somente ADMIN)
            if (perfil == PerfilUsuario.ADMIN && alertaAtivo && !alertasSilenciados) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "⚠ Alerta de Segurança",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "Múltiplas tentativas de acesso negado detectadas recentemente."
                        )

                        Spacer(Modifier.height(8.dp))

                        Button(
                            onClick = {
                                alertasSilenciados = true
                                scope.launch {
                                    sessionManager.silenciarAlertasPor(30)
                                }
                            },
                            modifier = Modifier.align(Alignment.End)
                        ) {
                            Text("🔕 Silenciar por 30 min")
                        }
                    }
                }
            }

            MenuItem(
                titulo = "Clientes",
                descricao = "Gerenciar clientes",
                onClick = { navController.navigate(Routes.CLIENTES) }
            )

            MenuItem(
                titulo = "Instrutores",
                descricao = "Gerenciar instrutores",
                onClick = { navController.navigate(Routes.INSTRUTORES) }
            )

            MenuItem(
                titulo = "Histórico",
                descricao = "Consultar histórico",
                onClick = {
                    navController.navigate(Routes.historico(clienteId = 1L))
                }
            )

            if (perfil == PerfilUsuario.ADMIN) {
                MenuItem(
                    titulo = "Auditoria de Segurança",
                    descricao = "Tentativas de acesso negado",
                    onClick = { navController.navigate(Routes.AUDITORIA_SEGURANCA) }
                )

                MenuItem(
                    titulo = "Usuários",
                    descricao = "Gerenciar usuários",
                    onClick = { navController.navigate(Routes.USUARIOS) }
                )
            }

            MenuItem(
                titulo = "Sair",
                descricao = "Encerrar sessão",
                onClick = {
                    scope.launch {
                        val email = sessionManager.obterUsuarioEmail() ?: "desconhecido"

                        runCatching {
                            auditoriaAutenticacaoRepository.registrar(
                                email = email,
                                acao = "LOGOUT",
                                origem = "MenuScreen"
                            )
                        }

                        sessionManager.limparSessao()

                        navController.navigate(Routes.LOGIN) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                }
            )
        }
    }
}

@Composable
private fun MenuItem(
    titulo: String,
    descricao: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = titulo,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = descricao,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
