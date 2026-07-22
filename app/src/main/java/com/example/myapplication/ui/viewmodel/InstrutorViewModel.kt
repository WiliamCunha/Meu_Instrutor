package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.entity.AuditoriaInstrutorEntity
import com.example.myapplication.data.local.entity.InstrutorEntity
import com.example.myapplication.data.repository.AuditoriaInstrutorRepository
import com.example.myapplication.data.repository.CpfEmailValidatorRepository
import com.example.myapplication.data.repository.InstrutorRepository
import com.example.myapplication.domain.AuditoriaAcao
import com.example.myapplication.domain.TipoRegistro
import com.example.myapplication.domain.validation.PessoaValidator
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDateTime

class InstrutorViewModel(
    private val repository: InstrutorRepository,
    private val auditoriaRepository: AuditoriaInstrutorRepository,
    cpfEmailValidator: CpfEmailValidatorRepository
) : ViewModel() {

    // 🔎 Validador centralizado de CPF e E-mail (usado em todo o app)
    private val validator = PessoaValidator(cpfEmailValidator)

    // 🧠 Instrutor atualmente em edição
    private val _instrutorEditando = MutableStateFlow<InstrutorEntity?>(null)
    val instrutorEditando: StateFlow<InstrutorEntity?> =
        _instrutorEditando.asStateFlow()

    // 📋 Lista reativa de instrutores
    val instrutores: StateFlow<List<InstrutorEntity>> =
        repository.listarTodos()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    /* =========================================================
       🔍 CARREGAMENTO / ESTADO
       ========================================================= */

    // 🔍 Carrega um instrutor para edição
    fun carregarInstrutor(instrutorId: Long) {
        viewModelScope.launch {
            _instrutorEditando.value = repository.buscarPorId(instrutorId)
        }
    }

    // 🧹 Limpa o estado de edição
    fun limparEdicao() {
        _instrutorEditando.value = null
    }

    /* =========================================================
       🗑️ EXCLUSÃO
       ========================================================= */

    fun excluirInstrutor(instrutor: InstrutorEntity) {
        viewModelScope.launch {
            repository.deletar(instrutor)

            // 🛡️ Auditoria de exclusão
            auditoriaRepository.registrar(
                AuditoriaInstrutorEntity(
                    instrutorId = instrutor.id,
                    acao = AuditoriaAcao.EXCLUIDO,
                    descricao = "Instrutor excluído",
                    usuario = "SISTEMA",
                    dataHora = LocalDateTime.now()
                )
            )
        }
    }

    /* =========================================================
       ➕ CADASTRO
       ========================================================= */

    fun cadastrarInstrutor(
        nome: String,
        email: String,
        cpf: String,
        telefone: String,
        onErro: (String) -> Unit,
        onSucesso: () -> Unit = {}
    ) {
        viewModelScope.launch {

            val nomeLimpo = nome.trim()
            val emailLimpo = email.trim().lowercase()
            val cpfLimpo = cpf.filter { it.isDigit() }
            val telefoneLimpo = telefone.filter { it.isDigit() }

            // 🔴 Validações básicas
            if (nomeLimpo.isEmpty()) {
                onErro("Informe o nome do instrutor")
                return@launch
            }

            if (emailLimpo.isEmpty()) {
                onErro("Informe o e-mail")
                return@launch
            }

            // 🔎 Validação de CPF (formato)
            validator.validarCpfFormato(cpfLimpo)?.let {
                onErro(it)
                return@launch
            }

            // 🔒 Validação de duplicidade
            validator.validarDuplicidade(
                cpf = cpfLimpo,
                email = emailLimpo,
                tipo = TipoRegistro.INSTRUTOR
            )?.let {
                onErro(it)
                return@launch
            }

            try {
                val instrutor = InstrutorEntity(
                    nome = nomeLimpo,
                    email = emailLimpo,
                    cpf = cpfLimpo,
                    telefone = telefoneLimpo
                )

                repository.inserir(instrutor)

                // 🛡️ Auditoria de criação
                auditoriaRepository.registrar(
                    AuditoriaInstrutorEntity(
                        instrutorId = instrutor.id,
                        acao = AuditoriaAcao.CRIADO,
                        descricao = "Instrutor cadastrado",
                        usuario = "SISTEMA",
                        dataHora = LocalDateTime.now()
                    )
                )

                onSucesso()
            } catch (e: Exception) {
                onErro("Erro ao salvar instrutor")
            }
        }
    }

    /* =========================================================
       ✏️ EDIÇÃO
       ========================================================= */

    fun salvarEdicao(
        id: Long,
        nome: String,
        email: String,
        cpf: String,
        telefone: String,
        onErro: (String) -> Unit,
        onSucesso: () -> Unit = {}
    ) {
        viewModelScope.launch {

            val nomeLimpo = nome.trim()
            val emailLimpo = email.trim().lowercase()
            val cpfLimpo = cpf.filter { it.isDigit() }
            val telefoneLimpo = telefone.filter { it.isDigit() }

            // 🔴 Validações básicas
            if (nomeLimpo.isEmpty()) {
                onErro("Informe o nome do instrutor")
                return@launch
            }

            if (emailLimpo.isEmpty()) {
                onErro("Informe o e-mail")
                return@launch
            }

            // 🔎 Validação de CPF
            validator.validarCpfFormato(cpfLimpo)?.let {
                onErro(it)
                return@launch
            }

            // 🔒 Validação de duplicidade (ignora o próprio registro)
            validator.validarDuplicidade(
                cpf = cpfLimpo,
                email = emailLimpo,
                idAtual = id,
                tipo = TipoRegistro.INSTRUTOR
            )?.let {
                onErro(it)
                return@launch
            }

            try {
                repository.atualizar(
                    InstrutorEntity(
                        id = id,
                        nome = nomeLimpo,
                        email = emailLimpo,
                        cpf = cpfLimpo,
                        telefone = telefoneLimpo
                    )
                )

                // 🛡️ Auditoria de atualização
                auditoriaRepository.registrar(
                    AuditoriaInstrutorEntity(
                        instrutorId = id,
                        acao = AuditoriaAcao.ATUALIZADO,
                        descricao = "Instrutor atualizado",
                        usuario = "SISTEMA",
                        dataHora = LocalDateTime.now()
                    )
                )

                limparEdicao()
                onSucesso()
            } catch (e: Exception) {
                onErro("Erro ao atualizar instrutor")
            }
        }
    }
}
