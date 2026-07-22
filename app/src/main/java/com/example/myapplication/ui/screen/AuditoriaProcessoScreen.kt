package com.example.myapplication.ui.screen

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.PictureAsPdf
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.session.SessionManager
import com.example.myapplication.data.session.SessionStorage
import com.example.myapplication.domain.PerfilUsuario
import com.example.myapplication.ui.common.AppScaffold
import com.example.myapplication.ui.components.AuditoriaFiltroBar
import com.example.myapplication.ui.components.AuditoriaTimelineItem
import com.example.myapplication.ui.util.AuditoriaFiltro
import com.example.myapplication.ui.util.exportarAuditoriaCsv
import com.example.myapplication.ui.util.exportarAuditoriaPdf
import com.example.myapplication.ui.util.formatarData
import com.example.myapplication.ui.viewmodel.AuditoriaProcessoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuditoriaProcessoScreen(
    processoId: Long,
    viewModel: AuditoriaProcessoViewModel
) {
    // 🔐 CONTROLE DE ACESSO (DataStore + suspend)
    val context = LocalContext.current
    val sessionManager = remember {
        SessionManager(SessionStorage(context))
    }

    var perfil by remember { mutableStateOf<PerfilUsuario?>(null) }

    LaunchedEffect(Unit) {
        perfil = sessionManager.obterPerfil()
    }

    // Enquanto carrega a sessão, não renderiza nada
    if (perfil == null) return

    if (perfil != PerfilUsuario.ADMIN) {
        AppScaffold(
            topBar = {
                TopAppBar(title = { Text("Auditoria") })
            }
        ) { padding, _ ->

        Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Acesso não autorizado",
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
        return
    }

    // 🔹 fluxo base (SEGURO: só ADMIN chega aqui)
    val auditorias by viewModel
        .auditoriasPorProcesso(processoId)
        .collectAsState()

    var filtroSelecionado by remember {
        mutableStateOf(AuditoriaFiltro.TODOS)
    }

    var textoBusca by remember {
        mutableStateOf("")
    }

    var menuExportarAberto by remember {
        mutableStateOf(false)
    }

    val auditoriasFiltradas = auditorias.filter { auditoria ->
        val acaoFiltro = filtroSelecionado.acao
        val passaFiltroAcao =
            acaoFiltro == null || auditoria.acao == acaoFiltro.name

        val passaBusca =
            auditoria.responsavel.contains(textoBusca, ignoreCase = true)

        passaFiltroAcao && passaBusca
    }

    val auditoriasPorData = auditoriasFiltradas.groupBy {
        it.dataHora.toLocalDate()
    }

    val ultimoEvento = auditoriasFiltradas
        .maxByOrNull { it.dataHora }

    AppScaffold(
        topBar = {
            TopAppBar(
                title = { Text("Auditoria do Processo") },
                actions = {

                    IconButton(onClick = {
                        menuExportarAberto = true
                    }) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "Exportar"
                        )
                    }

                    DropdownMenu(
                        expanded = menuExportarAberto,
                        onDismissRequest = { menuExportarAberto = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Exportar CSV (Planilha)") },
                            leadingIcon = {
                                Icon(Icons.Default.TableChart, contentDescription = null)
                            },
                            onClick = {
                                menuExportarAberto = false
                                exportarAuditoriaCsv(context, auditoriasFiltradas)
                            }
                        )

                        DropdownMenuItem(
                            text = { Text("Exportar PDF (Relatório)") },
                            leadingIcon = {
                                Icon(Icons.Default.PictureAsPdf, contentDescription = null)
                            },
                            onClick = {
                                menuExportarAberto = false
                                exportarAuditoriaPdf(context, auditoriasFiltradas)
                            }
                        )
                    }
                }
            )
        }
    ) { paddingValues,_ ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            AuditoriaFiltroBar(
                filtroSelecionado = filtroSelecionado,
                onFiltroSelecionado = { filtroSelecionado = it }
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = textoBusca,
                onValueChange = { textoBusca = it },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Buscar por responsável") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = null
                    )
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(
                modifier = Modifier.animateContentSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                auditoriasPorData.forEach { (data, lista) ->

                    item {
                        Text(
                            text = data.formatarData(),
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }

                    items(lista) { auditoria ->
                        AuditoriaTimelineItem(
                            auditoria = auditoria,
                            isUltimo = auditoria == ultimoEvento
                        )
                    }
                }
            }
        }
    }
}
