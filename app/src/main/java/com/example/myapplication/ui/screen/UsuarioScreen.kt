package com.example.myapplication.ui.screen

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.myapplication.data.local.entity.UsuarioEntity
import com.example.myapplication.data.session.SessionManager
import com.example.myapplication.data.session.SessionStorage
import com.example.myapplication.domain.PerfilUsuario
import com.example.myapplication.ui.common.AppScaffold
import com.example.myapplication.ui.viewmodel.UsuarioViewModel

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun UsuarioScreen(
    viewModel: UsuarioViewModel,
    onNovoUsuario: () -> Unit,
    onEditarUsuario: (UsuarioEntity) -> Unit
) {
    // 📋 Lista reativa de usuários
    val usuarios = viewModel.usuarios.collectAsState().value

    // 🗑️ Usuário selecionado para exclusão
    var usuarioParaExcluir by remember { mutableStateOf<UsuarioEntity?>(null) }

    // 🔐 Usuário logado (carregado de forma segura)
    val context = LocalContext.current
    val sessionManager = remember { SessionManager(SessionStorage(context)) }

    var usuarioLogadoId by remember { mutableStateOf<Long?>(null) }
    var perfilLogado by remember { mutableStateOf<PerfilUsuario?>(null) }

    // Carrega dados da sessão dentro de coroutine
    LaunchedEffect(Unit) {
        usuarioLogadoId = sessionManager.obterUsuarioId()
        perfilLogado = sessionManager.obterPerfil()
    }

    AppScaffold(
        // ➕ Botão flutuante para criar novo usuário (apenas ADMIN)
        floatingActionButton = {
            if (perfilLogado == PerfilUsuario.ADMIN) {
                FloatingActionButton(onClick = onNovoUsuario) {
                    Text("+")
                }
            }
        }
    ) { paddingValues,_ ->

        if (usuarios.isEmpty()) {
            // 📭 Estado vazio
            Box(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Nenhum usuário cadastrado",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
            ) {
                items(usuarios) { usuario ->

                    // 🔒 Regras de permissão
                    val isSelf = usuario.id == usuarioLogadoId
                    val isAdmin = usuario.perfil == PerfilUsuario.ADMIN
                    val podeGerenciar =
                        perfilLogado == PerfilUsuario.ADMIN && !isSelf

                    ListItem(
                        modifier = if (podeGerenciar) {
                            Modifier.combinedClickable(
                                onClick = { onEditarUsuario(usuario) },
                                onLongClick = { usuarioParaExcluir = usuario }
                            )
                        } else {
                            Modifier
                        },
                        headlineContent = {
                            Text(text = usuario.nome)
                        },
                        supportingContent = {
                            Text("${usuario.email} • ${usuario.perfil}")
                        }
                    )
                    Divider()
                }
            }
        }

        // ⚠️ Diálogo de confirmação de exclusão
        usuarioParaExcluir?.let { usuario ->
            AlertDialog(
                onDismissRequest = { usuarioParaExcluir = null },
                title = { Text("Excluir usuário") },
                text = {
                    Text("Deseja realmente excluir o usuário \"${usuario.nome}\"?")
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            viewModel.excluirUsuario(usuario)
                            usuarioParaExcluir = null
                        }
                    ) {
                        Text("Excluir")
                    }
                },
                dismissButton = {
                    TextButton(
                        onClick = { usuarioParaExcluir = null }
                    ) {
                        Text("Cancelar")
                    }
                }
            )
        }
    }
}
