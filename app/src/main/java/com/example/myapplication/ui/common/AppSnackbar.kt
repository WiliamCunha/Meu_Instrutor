package com.example.myapplication.ui.common

import androidx.compose.material3.SnackbarHostState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

object AppSnackbar {

    private var hostState: SnackbarHostState? = null
    private var scope: CoroutineScope? = null

    fun bind(
        snackbarHostState: SnackbarHostState,
        coroutineScope: CoroutineScope
    ) {
        hostState = snackbarHostState
        scope = coroutineScope
    }

    fun show(message: String) {
        val state = hostState ?: return
        val sc = scope ?: return

        sc.launch {
            state.showSnackbar(message)
        }
    }
}
