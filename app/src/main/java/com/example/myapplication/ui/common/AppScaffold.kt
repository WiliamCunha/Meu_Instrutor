package com.example.myapplication.ui.common

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.LayoutDirection
import kotlinx.coroutines.launch

@Composable
fun AppScaffold(
    modifier: Modifier = Modifier,
    topBar: @Composable (() -> Unit)? = null,
    bottomBar: @Composable (() -> Unit)? = null,
    floatingActionButton: @Composable (() -> Unit)? = null,

    // Conteúdo agora recebe também a função de exibir mensagens
    content: @Composable (PaddingValues, (String) -> Unit) -> Unit
) {
    // 🔔 Estado único do Snackbar para a tela
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        modifier = modifier,
        topBar = { topBar?.invoke() },
        bottomBar = { bottomBar?.invoke() },
        floatingActionButton = { floatingActionButton?.invoke() },

        // 🔔 Host padrão centralizado para todas as telas
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->

        // Função que as telas usarão para exibir mensagens
        val showMessage: (String) -> Unit = { mensagem ->
            scope.launch {
                snackbarHostState.showSnackbar(mensagem)
            }
        }

        // Repassa corretamente os paddings para o conteúdo da tela
        content(
            PaddingValues(
                start = padding.calculateStartPadding(LayoutDirection.Ltr),
                top = padding.calculateTopPadding(),
                end = padding.calculateEndPadding(LayoutDirection.Ltr),
                bottom = padding.calculateBottomPadding()
            ),
            showMessage
        )
    }
}
