package com.example.myapplication.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.repository.AuditoriaAutenticacaoRepository
import com.example.myapplication.ui.common.AppScaffold
import com.example.myapplication.ui.viewmodel.UsuarioViewModel
import kotlinx.coroutines.launch

@Composable
fun CadastroUsuarioScreen(
    viewModel: UsuarioViewModel,
    auditoriaAutenticacaoRepository: AuditoriaAutenticacaoRepository,
    onSalvar: () -> Unit,
    onCancelar: () -> Unit
) {
    var nome by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }

    // ❗ Erros individuais por campo
    var erroNome by remember { mutableStateOf<String?>(null) }
    var erroEmail by remember { mutableStateOf<String?>(null) }
    var erroSenha by remember { mutableStateOf<String?>(null) }
    var erroGeral by remember { mutableStateOf<String?>(null) }

    var carregando by remember { mutableStateOf(false) }

    // 🔁 Escopo de coroutine da tela
    val scope = rememberCoroutineScope()

    // 🔎 Validação local antes de enviar ao ViewModel
    fun validarCampos(): Boolean {
        erroNome = if (nome.isBlank()) "Informe o nome" else null
        erroEmail = if (email.isBlank()) "Informe o e-mail" else null
        erroSenha = if (senha.trim().length < 8) "Mínimo 8 caracteres" else null
        return erroNome == null && erroEmail == null && erroSenha == null
    }

    AppScaffold { padding, showMessage ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            OutlinedTextField(
                value = nome,
                onValueChange = {
                    nome = it
                    erroNome = null
                    erroGeral = null
                },
                label = { Text("Nome") },
                isError = erroNome != null,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            erroNome?.let { Text(it, color = MaterialTheme.colorScheme.error) }

            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    erroEmail = null
                    erroGeral = null
                },
                label = { Text("E-mail") },
                isError = erroEmail != null,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            erroEmail?.let { Text(it, color = MaterialTheme.colorScheme.error) }

            OutlinedTextField(
                value = senha,
                onValueChange = {
                    senha = it
                    erroSenha = null
                    erroGeral = null
                },
                label = { Text("Senha") },
                visualTransformation = PasswordVisualTransformation(),
                isError = erroSenha != null,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            erroSenha?.let { Text(it, color = MaterialTheme.colorScheme.error) }

            // ❌ Erro retornado pelo ViewModel
            erroGeral?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Button(
                modifier = Modifier.fillMaxWidth(),
                enabled = !carregando,
                onClick = {
                    if (!validarCampos()) return@Button

                    carregando = true
                    erroGeral = null

                    val emailNormalizado = email.trim().lowercase()

                    viewModel.criarUsuario(
                        nome = nome.trim(),
                        email = emailNormalizado,
                        senha = senha,
                        onErro = { erro ->
                            erroGeral = erro
                            carregando = false
                        },
                        onSucesso = {
                            carregando = false

                            // 📋 Auditoria da criação de usuário
                            scope.launch {
                                runCatching {
                                    auditoriaAutenticacaoRepository.registrar(
                                        email = emailNormalizado,
                                        acao = "CADASTRO_USUARIO",
                                        origem = "CadastroUsuarioScreen"
                                    )
                                }

                                // ✅ Feedback visual de sucesso
                                showMessage("Usuário criado com sucesso!")

                                onSalvar()
                            }
                        }
                    )
                }
            ) {
                if (carregando) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp
                    )
                } else {
                    Text("Salvar")
                }
            }

            OutlinedButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = onCancelar
            ) {
                Text("Cancelar")
            }
        }
    }
}
