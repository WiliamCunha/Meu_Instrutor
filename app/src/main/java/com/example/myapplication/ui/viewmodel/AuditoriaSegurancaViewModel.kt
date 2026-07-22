package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.repository.AuditoriaSegurancaRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuditoriaSegurancaViewModel(
    private val repository: AuditoriaSegurancaRepository
) : ViewModel() {

    // 🔔 Estado do alerta visual
    private val _alertaAtivo = MutableStateFlow(false)
    val alertaAtivo: StateFlow<Boolean> = _alertaAtivo

    // 🔔 Evento único para notificação do sistema
    private val _dispararNotificacao =
        MutableSharedFlow<Unit>(extraBufferCapacity = 1)

    val dispararNotificacao: SharedFlow<Unit> = _dispararNotificacao

    // 🔕 Controle de silêncio
    private val _alertasSilenciados = MutableStateFlow(false)
    val alertasSilenciados: StateFlow<Boolean> = _alertasSilenciados

    // 🔐 Controle para não repetir notificação
    private var notificacaoDisparada = false

    init {
        observarAlertas()
    }

    fun atualizarEstadoSilencio(ativo: Boolean) {
        _alertasSilenciados.value = ativo

        if (ativo) {
            _alertaAtivo.value = false
            notificacaoDisparada = false
        }
    }

    private fun observarAlertas() {
        viewModelScope.launch {
            repository.existeAlertaRecente()
                .collect { existe ->
                    _alertaAtivo.value = existe

                    if (existe && !notificacaoDisparada && !_alertasSilenciados.value) {
                        notificacaoDisparada = true
                        _dispararNotificacao.tryEmit(Unit)
                    }

                    if (!existe) {
                        notificacaoDisparada = false
                    }
                }
        }
    }
}
