package com.example.myapplication.data.session

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "session_prefs")

class SessionStorage(private val context: Context) {

    companion object {
        // 👤 Identidade
        val USER_ID = longPreferencesKey("user_id")
        val EMAIL = stringPreferencesKey("email")
        val PERFIL = stringPreferencesKey("perfil")
        val IS_LOGGED = booleanPreferencesKey("is_logged")

        // ⏱️ Sessão
        val SESSAO_EXPIRA_EM = longPreferencesKey("sessao_expira_em")

        // 🔕 Alertas
        val SILENCIAR_ALERTAS_ATE = longPreferencesKey("silenciar_alertas_ate")
    }

    /**
     * Edita o estado da sessão de forma segura.
     * - Parâmetros nulos não alteram o valor atual
     * - clear = true apaga toda a sessão
     */
    suspend fun edit(
        userId: Long? = null,
        email: String? = null,
        perfil: String? = null,
        isLogged: Boolean? = null,
        sessaoExpiraEm: Long? = null,
        silenciarAlertasAte: Long? = null,
        clear: Boolean = false
    ) {
        context.dataStore.edit { prefs ->
            if (clear) {
                prefs.clear()
                return@edit
            }

            userId?.let { prefs[USER_ID] = it }
            email?.let { prefs[EMAIL] = it }
            perfil?.let { prefs[PERFIL] = it }
            isLogged?.let { prefs[IS_LOGGED] = it }
            sessaoExpiraEm?.let { prefs[SESSAO_EXPIRA_EM] = it }
            silenciarAlertasAte?.let { prefs[SILENCIAR_ALERTAS_ATE] = it }
        }
    }

    /**
     * Fluxo reativo do estado atual da sessão
     */
    val sessionFlow: Flow<SessionState> = context.dataStore.data.map { prefs ->
        SessionState(
            userId = prefs[USER_ID],
            email = prefs[EMAIL],
            perfil = prefs[PERFIL],
            isLogged = prefs[IS_LOGGED] ?: false,
            sessaoExpiraEm = prefs[SESSAO_EXPIRA_EM] ?: 0L,
            silenciarAlertasAte = prefs[SILENCIAR_ALERTAS_ATE] ?: 0L
        )
    }
}

/**
 * Estado imutável da sessão em memória
 */
data class SessionState(
    val userId: Long?,
    val email: String?,
    val perfil: String?,
    val isLogged: Boolean,
    val sessaoExpiraEm: Long,
    val silenciarAlertasAte: Long
)
