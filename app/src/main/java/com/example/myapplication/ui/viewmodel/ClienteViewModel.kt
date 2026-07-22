package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.entity.AuditoriaClienteEntity
import com.example.myapplication.data.local.entity.ClienteEntity
import com.example.myapplication.data.repository.AuditoriaClienteRepository
import com.example.myapplication.data.repository.ClienteRepository
import com.example.myapplication.data.repository.CpfEmailValidatorRepository
import com.example.myapplication.data.repository.ProcessoCNHRepository
import com.example.myapplication.domain.TipoRegistro
import com.example.myapplication.domain.validation.PessoaValidator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * 📌 ViewModel responsável por TODA a regra de negócio do Cliente.
 *
 * Responsabilidades:
 * - Validar CPF (formato e duplicidade)
 * - Validar e-mail (duplicidade)
 * - Coordenar cadastro, edição e exclusão
 * - Registrar auditoria
 * - Expor estados reativos para a UI
 *
 * ❗ A UI NÃO valida regras de negócio
 */
class ClienteViewModel(
    private val clienteRepository: ClienteRepository,
    private val auditoriaRepository: AuditoriaClienteRepository,
    private val processoCNHRepository: ProcessoCNHRepository,
    cpfEmailValidator: CpfEmailValidatorRepository
) : ViewModel() {

    /* =========================================================
       🔎 VALIDADOR CENTRALIZADO
       ========================================================= */

    /**
     * Classe de domínio responsável por:
     * - Validar formato do CPF
     * - Verificar duplicidade de CPF e e-mail
     * - Regras compartilhadas entre Cliente e Instrutor
     */
    private val validator = PessoaValidator(cpfEmailValidator)

    /* =========================================================
       🧠 ESTADOS INTERNOS
       ========================================================= */

    /**
     * Cliente atualmente carregado para edição.
     * Usado na tela de edição.
     */
    private val _clienteEditando = MutableStateFlow<ClienteEntity?>(null)
    val clienteEditando: StateFlow<ClienteEntity?> =
        _clienteEditando.asStateFlow()

    /**
     * Mensagem de erro global observada pela UI.
     * Ex: CPF inválido, CPF duplicado, e-mail duplicado.
     */
    private val _erro = MutableStateFlow<String?>(null)
    val erro: StateFlow<String?> = _erro.asStateFlow()

    /**
     * Indica se a operação foi concluída com sucesso.
     * Usado para navegação automática após cadastro.
     */
    private val _sucesso = MutableStateFlow(false)
    val sucesso: StateFlow<Boolean> = _sucesso.asStateFlow()

    /* =========================================================
       📋 LISTAGEM
       ========================================================= */

    /**
     * Fluxo contínuo da lista de clientes.
     * Sempre reflete o estado atual do banco.
     */
    val clientes: Flow<List<ClienteEntity>> =
        clienteRepository.listarTodos()

    /**
     * Alias para manter compatibilidade com a UI.
     */
    fun listarClientes(): Flow<List<ClienteEntity>> = clientes

    /* =========================================================
       🧹 CONTROLE DE ESTADO
       ========================================================= */

    /**
     * Limpa a mensagem de erro.
     * Chamado pela UI ao digitar novamente.
     */
    fun limparErro() {
        _erro.value = null
    }

    /**
     * Carrega um cliente específico para edição.
     */
    fun carregarCliente(clienteId: Long) {
        viewModelScope.launch {
            _clienteEditando.value =
                clienteRepository.buscarPorId(clienteId)
        }
    }

    /**
     * Limpa o estado de edição.
     * Usado após salvar ou cancelar.
     */
    fun limparEdicao() {
        _clienteEditando.value = null
    }

    /* =========================================================
       ➕ CADASTRO DE CLIENTE
       ========================================================= */

    /**
     * Cadastra um novo cliente aplicando TODAS as regras:
     * - Nome obrigatório
     * - E-mail obrigatório
     * - CPF válido (formato)
     * - CPF e e-mail únicos no sistema
     * - Registro de auditoria
     */
    fun cadastrarCliente(
        nome: String,
        email: String,
        cpf: String,
        telefone: String
    ) {
        viewModelScope.launch {

            // 🔹 Normalizações
            val nomeLimpo = nome.trim()
            val emailLimpo = email.trim().lowercase()
            val cpfLimpo = cpf.filter { it.isDigit() }
            val telefoneLimpo = telefone.filter { it.isDigit() }

            // 🔴 Validações básicas
            if (nomeLimpo.isEmpty()) {
                _erro.value = "Informe o nome"
                return@launch
            }

            if (emailLimpo.isEmpty()) {
                _erro.value = "Informe o e-mail"
                return@launch
            }

            // 🔎 Validação de CPF (formato matemático)
            val erroCpf = validator.validarCpfFormato(cpfLimpo)
            if (erroCpf != null) {
                _erro.value = erroCpf
                return@launch
            }

            // 🔒 Validação de duplicidade (CPF + E-mail)
            val erroDuplicidade = validator.validarDuplicidade(
                cpf = cpfLimpo,
                email = emailLimpo,
                tipo = TipoRegistro.CLIENTE
            )

            if (erroDuplicidade != null) {
                _erro.value = erroDuplicidade
                return@launch
            }

            // ✅ Criação da entidade
            val cliente = ClienteEntity(
                nome = nomeLimpo,
                email = emailLimpo,
                cpf = cpfLimpo,
                telefone = telefoneLimpo,
                tipo = "CLIENTE"
            )

            // 💾 Persistência
            val idGerado = clienteRepository.inserir(cliente)

            // 📝 Auditoria
            auditoriaRepository.registrar(
                AuditoriaClienteEntity(
                    clienteId = idGerado,
                    acao = "CRIADO",
                    descricao = "Cliente cadastrado"
                )
            )

            _erro.value = null
            _sucesso.value = true
        }
    }

    /* =========================================================
       ✏️ EDIÇÃO DE CLIENTE
       ========================================================= */

    /**
     * Atualiza um cliente existente.
     *
     * Diferença do cadastro:
     * - Ignora duplicidade do próprio registro
     */
    fun salvarEdicao(
        id: Long,
        nome: String,
        email: String,
        cpf: String,
        telefone: String
    ) {
        viewModelScope.launch {

            val nomeLimpo = nome.trim()
            val emailLimpo = email.trim().lowercase()
            val cpfLimpo = cpf.filter { it.isDigit() }
            val telefoneLimpo = telefone.filter { it.isDigit() }

            // 🔎 CPF válido
            val erroCpf = validator.validarCpfFormato(cpfLimpo)
            if (erroCpf != null) {
                _erro.value = erroCpf
                return@launch
            }

            // 🔒 Duplicidade ignorando o próprio ID
            val erroDuplicidade = validator.validarDuplicidade(
                cpf = cpfLimpo,
                email = emailLimpo,
                idAtual = id,
                tipo = TipoRegistro.CLIENTE
            )

            if (erroDuplicidade != null) {
                _erro.value = erroDuplicidade
                return@launch
            }

            // 💾 Atualização
            clienteRepository.atualizar(
                ClienteEntity(
                    id = id,
                    nome = nomeLimpo,
                    email = emailLimpo,
                    cpf = cpfLimpo,
                    telefone = telefoneLimpo,
                    tipo = "CLIENTE"
                )
            )

            // 📝 Auditoria
            auditoriaRepository.registrar(
                AuditoriaClienteEntity(
                    clienteId = id,
                    acao = "EDITADO",
                    descricao = "Cliente editado"
                )
            )

            limparEdicao()
            _erro.value = null
        }
    }

    /* =========================================================
       🗑️ EXCLUSÃO
       ========================================================= */

    /**
     * Exclui o cliente e registra auditoria.
     */
    fun excluirCliente(cliente: ClienteEntity) {
        viewModelScope.launch {

            clienteRepository.deletar(cliente)

            auditoriaRepository.registrar(
                AuditoriaClienteEntity(
                    clienteId = cliente.id,
                    acao = "EXCLUIDO",
                    descricao = "Cliente excluído"
                )
            )
        }
    }

    /* =========================================================
       📜 CONSULTAS AUXILIARES
       ========================================================= */

    /**
     * Retorna o histórico de auditoria do cliente.
     */
    fun listarHistorico(clienteId: Long): Flow<List<AuditoriaClienteEntity>> =
        auditoriaRepository.listarPorCliente(clienteId)

    /**
     * Retorna os processos CNH vinculados ao cliente.
     */
    fun processosPorCliente(clienteId: Long) =
        processoCNHRepository.listarPorCliente(clienteId)
}
