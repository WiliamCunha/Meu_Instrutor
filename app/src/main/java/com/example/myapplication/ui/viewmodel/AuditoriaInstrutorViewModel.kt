package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.entity.AuditoriaInstrutorEntity
import com.example.myapplication.data.repository.AuditoriaInstrutorRepository
import com.example.myapplication.domain.AuditoriaAcao
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDateTime

class AuditoriaInstrutorViewModel(
    private val repository: AuditoriaInstrutorRepository
) : ViewModel() {

    private val _auditorias =
        MutableStateFlow<List<AuditoriaInstrutorEntity>>(emptyList())

    val auditorias: StateFlow<List<AuditoriaInstrutorEntity>> =
        _auditorias.asStateFlow()

    /**
     * 🔹 Carrega a auditoria do instrutor (timeline)
     */
    fun carregarAuditorias(instrutorId: Long) {
        viewModelScope.launch {
            repository.listarPorInstrutor(instrutorId)
                .collect { lista ->
                    _auditorias.value = lista
                }
        }
    }

    /**
     * 🔹 Registra auditoria manual (caso precise)
     */
    fun registrarAuditoria(
        instrutorId: Long,
        acao: AuditoriaAcao,
        descricao: String,
        usuario: String
    ) {
        viewModelScope.launch {
            repository.registrar(
                AuditoriaInstrutorEntity(
                    instrutorId = instrutorId,
                    acao = acao,
                    descricao = descricao,
                    usuario = usuario,
                    dataHora = LocalDateTime.now()
                )
            )
        }
    }
}
