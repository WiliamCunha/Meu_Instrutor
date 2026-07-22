package com.example.myapplication.data.session

import com.example.myapplication.domain.PerfilUsuario
import kotlinx.coroutines.flow.first

class SessionManager(
    private val storage: SessionStorage
) {

    /* =====================================================
       ⏱️ TEMPO DE SESSÃO (CONFIGURÁVEL + FALLBACK)
       ===================================================== */

    private fun calcularTempoSessao(
        perfil: PerfilUsuario,
        minutosConfigurados: Int?
    ): Long {
        val minutos = minutosConfigurados ?: when (perfil) {
            PerfilUsuario.ADMIN -> 60
            PerfilUsuario.INSTRUTOR -> 45
            PerfilUsuario.ATENDENTE -> 40
            PerfilUsuario.USUARIO -> 30
        }

        return minutos * 60_000L
    }

    /* =====================================================
       🔐 CONTROLE DE SESSÃO
       ===================================================== */

    suspend fun salvarSessao(
        usuarioId: Long,
        email: String,
        perfil: PerfilUsuario,
        minutosConfigurados: Int? = null
    ) {
        val expiraEm =
            System.currentTimeMillis() +
                    calcularTempoSessao(perfil, minutosConfigurados)

        storage.edit(
            userId = usuarioId,
            email = email,
            perfil = perfil.name,
            isLogged = true,
            sessaoExpiraEm = expiraEm
        )
    }

    suspend fun renovarSessao(minutosConfigurados: Int? = null) {
        val state = storage.sessionFlow.first()
        val perfil = PerfilUsuario.valueOf(state.perfil ?: PerfilUsuario.USUARIO.name)

        val novoExpiraEm =
            System.currentTimeMillis() +
                    calcularTempoSessao(perfil, minutosConfigurados)

        storage.edit(sessaoExpiraEm = novoExpiraEm)
    }

    suspend fun usuarioLogado(): Boolean {
        val state = storage.sessionFlow.first()
        return state.userId != null && System.currentTimeMillis() < state.sessaoExpiraEm
    }

    suspend fun sessaoExpirada(): Boolean {
        val state = storage.sessionFlow.first()
        return state.sessaoExpiraEm > 0 && System.currentTimeMillis() >= state.sessaoExpiraEm
    }

    suspend fun tempoRestanteSessaoMillis(): Long {
        val state = storage.sessionFlow.first()
        return (state.sessaoExpiraEm - System.currentTimeMillis()).coerceAtLeast(0)
    }

    suspend fun sessaoExpiraEmAte(segundos: Int): Boolean {
        return tempoRestanteSessaoMillis() in 1..(segundos * 1000L)
    }

    suspend fun limparSessao() {
        storage.edit(clear = true)
    }

    suspend fun obterUsuarioId(): Long? =
        if (usuarioLogado())
            storage.sessionFlow.first().userId
        else null

    suspend fun obterUsuarioEmail(): String? =
        if (usuarioLogado())
            storage.sessionFlow.first().email
        else null

    suspend fun obterPerfil(): PerfilUsuario {
        val state = storage.sessionFlow.first()
        return PerfilUsuario.valueOf(state.perfil ?: PerfilUsuario.USUARIO.name)
    }

    /* =====================================================
       🔕 SILENCIAR ALERTAS
       ===================================================== */

    suspend fun silenciarAlertasPor(minutos: Int) {
        val ate = System.currentTimeMillis() + minutos * 60_000
        storage.edit(silenciarAlertasAte = ate)
    }

    suspend fun alertasSilenciados(): Boolean {
        val state = storage.sessionFlow.first()
        return System.currentTimeMillis() < state.silenciarAlertasAte
    }
}
