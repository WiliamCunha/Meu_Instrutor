package com.example.myapplication.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.common.AppScaffold
import com.example.myapplication.ui.viewmodel.ClienteViewModel

/**
 * 📌 Tela responsável APENAS pela coleta dos dados do cliente.
 *
 * ❗ Importante:
 * - NÃO valida CPF
 * - NÃO acessa banco
 * - NÃO conhece regra de negócio
 *
 * Toda lógica fica no ViewModel.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroClienteScreen(
    viewModel: ClienteViewModel,
    onVoltar: () -> Unit
) {

    /* =========================================================
       🧠 ESTADOS LOCAIS DA UI
       ========================================================= */
    var nome by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var cpf by remember { mutableStateOf("") }
    var telefone by remember { mutableStateOf("") }

    /* =========================================================
       📡 ESTADOS VINDOS DO VIEWMODEL
       ========================================================= */
    val erro by viewModel.erro.collectAsState()
    val sucesso by viewModel.sucesso.collectAsState()

    /* =========================================================
       🔁 EFEITO: AO SALVAR COM SUCESSO → VOLTA
       ========================================================= */
    LaunchedEffect(sucesso) {
        if (sucesso) {
            onVoltar()
        }
    }

    /* =========================================================
       🧱 UI
       ========================================================= */
    AppScaffold(
        topBar = {
            TopAppBar(title = { Text("Cadastrar Cliente") })
        }
    ) { padding, _ ->

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            /* 👤 Nome */
            OutlinedTextField(
                value = nome,
                onValueChange = {
                    nome = it
                    viewModel.limparErro()
                },
                label = { Text("Nome") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            /* 📧 E-mail */
            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    viewModel.limparErro()
                },
                label = { Text("E-mail") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                )
            )

            /* 🆔 CPF (somente números) */
            OutlinedTextField(
                value = cpf,
                onValueChange = {
                    cpf = it.filter { c -> c.isDigit() }
                    viewModel.limparErro()
                },
                label = { Text("CPF") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                )
            )

            /* 📞 Telefone */
            OutlinedTextField(
                value = telefone,
                onValueChange = {
                    telefone = it.filter { c -> c.isDigit() }
                },
                label = { Text("Telefone") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )

            /* ❗ Erro */
            erro?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            /* 💾 Salvar */
            Button(
                onClick = {
                    viewModel.cadastrarCliente(
                        nome = nome,
                        email = email,
                        cpf = cpf,
                        telefone = telefone
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = nome.isNotBlank() && email.isNotBlank()
            ) {
                Text("Salvar")
            }

            /* ↩️ Cancelar */
            OutlinedButton(
                onClick = onVoltar,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Cancelar")
            }
        }
    }
}
