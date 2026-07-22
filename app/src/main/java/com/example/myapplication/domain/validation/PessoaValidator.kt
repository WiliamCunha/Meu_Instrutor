package com.example.myapplication.domain.validation

import com.example.myapplication.data.repository.CpfEmailValidatorRepository
import com.example.myapplication.domain.TipoRegistro

/**
 * 📌 PessoaValidator
 *
 * Classe de domínio responsável por validar regras comuns
 * a qualquer tipo de pessoa do sistema:
 * - Cliente
 * - Instrutor
 *
 * Centraliza:
 * - Validação de CPF (formato e cálculo)
 * - Validação de duplicidade de CPF e e-mail
 *
 * ❗ Não acessa UI
 * ❗ Não acessa banco diretamente
 * ❗ Depende apenas de Repository
 */
class PessoaValidator(
    private val cpfEmailValidator: CpfEmailValidatorRepository
) {

    /* =========================================================
       🔎 VALIDAÇÃO DE FORMATO DO CPF
       ========================================================= */

    /**
     * Valida se o CPF é matematicamente válido.
     *
     * Regras aplicadas:
     * - Deve conter exatamente 11 dígitos
     * - Não pode ser sequência repetida (ex: 00000000000)
     * - Dígitos verificadores devem ser válidos
     *
     * @param cpf CPF informado (com ou sem máscara)
     * @return
     *  - null → CPF válido
     *  - String → Mensagem de erro
     */
    fun validarCpfFormato(cpf: String): String? {

        // 🔹 Remove qualquer caractere não numérico
        val cpfLimpo = cpf.filter { it.isDigit() }

        // ❌ Deve ter exatamente 11 dígitos
        if (cpfLimpo.length != 11) return "CPF inválido"

        // ❌ Bloqueia CPFs com todos os dígitos iguais
        if (cpfLimpo.all { it == cpfLimpo[0] }) return "CPF inválido"

        /**
         * Calcula um dígito verificador do CPF
         *
         * @param base Parte do CPF usada no cálculo
         * @param pesos Sequência de pesos
         */
        fun calcularDigito(base: String, pesos: IntProgression): Int {
            val soma = base.indices.sumOf {
                (base[it] - '0') * pesos.elementAt(it)
            }
            val resto = soma % 11
            return if (resto < 2) 0 else 11 - resto
        }

        // 🔢 Cálculo dos dígitos verificadores
        val digito1 = calcularDigito(cpfLimpo.substring(0, 9), 10 downTo 2)
        val digito2 = calcularDigito(cpfLimpo.substring(0, 10), 11 downTo 2)

        // ✅ Confere se os dígitos calculados batem com os informados
        return if (
            cpfLimpo[9].digitToInt() == digito1 &&
            cpfLimpo[10].digitToInt() == digito2
        ) {
            null // CPF válido
        } else {
            "CPF inválido"
        }
    }

    /* =========================================================
       🔒 VALIDAÇÃO DE DUPLICIDADE (CPF + E-MAIL)
       ========================================================= */

    /**
     * Verifica se CPF ou e-mail já existem no sistema.
     *
     * Funciona tanto para:
     * - Cadastro (idAtual = null)
     * - Edição (idAtual informado)
     *
     * @param cpf CPF informado
     * @param email E-mail informado
     * @param idAtual ID do registro atual (null para cadastro)
     * @param tipo Tipo de registro (CLIENTE ou INSTRUTOR)
     *
     * @return
     *  - null → Nenhuma duplicidade encontrada
     *  - String → Mensagem de erro
     */
    suspend fun validarDuplicidade(
        cpf: String,
        email: String,
        idAtual: Long? = null,
        tipo: TipoRegistro
    ): String? {

        // 🔹 Normalização defensiva
        val cpfLimpo = cpf.filter { it.isDigit() }
        val emailLimpo = email.trim().lowercase()

        // =====================================================
        // 🆕 CADASTRO
        // =====================================================
        if (idAtual == null) {

            // ❌ CPF já existe em qualquer cadastro
            if (cpfEmailValidator.cpfJaExiste(cpfLimpo)) {
                return "CPF já cadastrado no sistema"
            }

            // ❌ E-mail já existe em qualquer cadastro
            if (cpfEmailValidator.emailJaExiste(emailLimpo)) {
                return "E-mail já cadastrado no sistema"
            }

        } else {
            // =================================================
            // ✏️ EDIÇÃO (ignora o próprio registro)
            // =================================================

            if (
                cpfEmailValidator.cpfJaExisteEmOutroRegistro(
                    cpf = cpfLimpo,
                    idAtual = idAtual,
                    tipo = tipo
                )
            ) {
                return "CPF já cadastrado no sistema"
            }

            if (
                cpfEmailValidator.emailJaExisteEmOutroRegistro(
                    email = emailLimpo,
                    idAtual = idAtual,
                    tipo = tipo
                )
            ) {
                return "E-mail já cadastrado no sistema"
            }
        }

        // ✅ Nenhuma duplicidade encontrada
        return null
    }
}
