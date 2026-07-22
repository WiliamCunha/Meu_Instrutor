package com.example.myapplication.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.myapplication.ui.common.AppScaffold

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SimpleScreen(titulo: String) {
    AppScaffold(
        topBar = {
            TopAppBar(
                title = { Text(titulo) }
            )
        }
    ) { padding,_ ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            Text(text = titulo)
        }
    }
}
