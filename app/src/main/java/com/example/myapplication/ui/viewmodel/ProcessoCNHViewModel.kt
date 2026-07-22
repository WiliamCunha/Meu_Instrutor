package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.entity.*
import com.example.myapplication.data.repository.AuditoriaProcessoRepository
import com.example.myapplication.data.repository.ProcessoCNHRepository
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.Flow
import com.example.myapplication.data.local.entity.ProcessoCNHEntity

class ProcessoCNHViewModel(
    private val processoRepository: ProcessoCNHRepository,
    private val auditoriaRepository: AuditoriaProcessoRepository
) : ViewModel() {

    /* ================= CRIAR PROCESSO ================= */

    fun criarProcesso(
        clienteId: Long,
        instrutorId: Long,
        tipoProcesso: TipoProcessoCNH,
        categoriaAtual: String?,
        categoriaDesejada: String?,
        responsavel: String = "SISTEMA"
    ) {
        viewModelScope.launch {

            val processo = ProcessoCNHEntity(
                clienteId = clienteId,
                instrutorId = instrutorId,
                tipoProcesso = tipoProcesso,
                categoriaAtual = categoriaAtual,
                categoriaDesejada = categoriaDesejada,
                status = StatusProcessoCNH.EM_ANDAMENTO,
                etapa = EtapaProcessoCNH.CRIADO
            )

            // 1️⃣ Cria o processo
            processoRepository.criarProcesso(processo)

            // 2️⃣ Auditoria automática de criação
            auditoriaRepository.registrarCriacao(
                processoId = processo.id,
                responsavel = responsavel
            )
        }
    }

    /* ================= AVANÇAR ETAPA ================= */

    fun avancarEtapa(
        processo: ProcessoCNHEntity,
        responsavel: String
    ) {
        viewModelScope.launch {
            processoRepository.avancarEtapa(
                processo = processo,
                responsavel = responsavel,
                auditoriaRepository = auditoriaRepository
            )
        }
    }

    /* ================= STATUS ================= */

    fun concluirProcesso(
        processoId: Long,
        responsavel: String
    ) {
        viewModelScope.launch {
            processoRepository.marcarComoConcluido(processoId)

            auditoriaRepository.registrarConclusao(
                processoId = processoId,
                responsavel = responsavel
            )
        }
    }
    fun listarPorCliente(clienteId: Long): Flow<List<ProcessoCNHEntity>> {
        return processoRepository.listarPorCliente(clienteId)
    }
}
