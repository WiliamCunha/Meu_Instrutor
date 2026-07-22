package com.example.myapplication.ui.navigation

object Routes {

    // 🔑 Fluxo inicial
    const val MENU = "menu"
    const val START = "start"
    const val LOGIN = "login"
    const val HOME = "home"

    // =========================
    // 👥 CLIENTES
    // =========================
    const val CLIENTES = "clientes"
    const val CADASTRO_CLIENTE = "cadastro_cliente"
    const val EDITAR_CLIENTE = "editar_cliente/{clienteId}"

    // Gera a rota dinâmica para editar um cliente
    fun editarCliente(clienteId: Long): String =
        "editar_cliente/$clienteId"

    // Histórico do cliente
    const val HISTORICO = "historico/{clienteId}"

    fun historico(clienteId: Long): String =
        "historico/$clienteId"

    // =========================
    // 🧑‍🏫 INSTRUTORES
    // =========================
    const val INSTRUTORES = "instrutores"
    const val CADASTRO_INSTRUTOR = "cadastro_instrutor"
    const val EDITAR_INSTRUTOR = "editar_instrutor/{instrutorId}"

    // Gera a rota dinâmica para editar um instrutor
    fun editarInstrutor(instrutorId: Long): String =
        "editar_instrutor/$instrutorId"

    // =========================
    // 🔐 USUÁRIOS (CRUD interno)
    // =========================
    const val USUARIOS = "usuarios"
    const val USUARIO_FORM = "usuario_form"
    const val USUARIO_EDITAR = "usuario_form/{usuarioId}"

    // Gera a rota dinâmica para editar um usuário
    fun editarUsuario(usuarioId: Long): String =
        "usuario_form/$usuarioId"

    // =========================
    // 🛡️ AUDITORIA
    // =========================
    const val AUDITORIA_SEGURANCA = "auditoria_seguranca"
}
