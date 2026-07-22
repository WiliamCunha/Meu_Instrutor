package com.example.myapplication.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.domain.PerfilUsuario

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfiguracaoSessaoScreen(
    onSalvar: (PerfilUsuario, Int) -> Unit
) {
    var perfil by remember { mutableStateOf(PerfilUsuario.USUARIO) }
    var minutosTexto by remember { mutableStateOf("30") }
    var erro by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Tempo de Sessão por Perfil",
            style = MaterialTheme.typography.titleLarge
        )

        // 🔽 Seletor de perfil
        DropdownMenuPerfil(
            perfilSelecionado = perfil,
            onSelecionar = { perfil = it }
        )

        // ⏱️ Minutos
        OutlinedTextField(
            value = minutosTexto,
            onValueChange = { minutosTexto = it },
            label = { Text("Minutos de sessão") },
            isError = erro != null,
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        if (erro != null) {
            Text(
                text = erro!!,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                val minutos = minutosTexto.toIntOrNull()

                if (minutos == null || minutos <= 0) {
                    erro = "Informe um valor válido em minutos"
                    return@Button
                }

                erro = null
                onSalvar(perfil, minutos)
            }
        ) {
            Text("Salvar")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownMenuPerfil(
    perfilSelecionado: PerfilUsuario,
    onSelecionar: (PerfilUsuario) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Column {
        OutlinedTextField(
            value = perfilSelecionado.name,
            onValueChange = {},
            readOnly = true,
            label = { Text("Perfil") },
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = null
                )
            }
        )

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            PerfilUsuario.values().forEach { perfil ->
                DropdownMenuItem(
                    text = { Text(perfil.name) },
                    onClick = {
                        onSelecionar(perfil)
                        expanded = false
                    }
                )
            }
        }
    }
}
