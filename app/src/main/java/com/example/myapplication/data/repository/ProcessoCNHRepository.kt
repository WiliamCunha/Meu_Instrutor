package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.ProcessoCNHDao
import com.example.myapplication.data.local.entity.EtapaProcessoCNH
import com.example.myapplication.data.local.entity.ProcessoCNHEntity
import com.example.myapplication.data.local.entity.StatusProcessoCNH
import kotlinx.coroutines.flow.Flow

class ProcessoCNHRepository(
    private val processoCNHDao: ProcessoCNHDao
) {

    /* ================= CREATE ================= */

    suspend fun criarProcesso(processo: ProcessoCNHEntity) {
        processoCNHDao.inserir(processo)
    }

    /* ================= READ ================= */

    fun listarPorCliente(clienteId: Long): Flow<List<ProcessoCNHEntity>> {
        return processoCNHDao.listarPorCliente(clienteId)
    }

    /* ================= STATUS ================= */

    suspend fun marcarComoConcluido(processoId: Long) {
        processoCNHDao.atualizarStatus(
            processoId = processoId,
            novoStatus = StatusProcessoCNH.CONCLUIDO
        )
    }

    suspend fun marcarComoCancelado(processoId: Long) {
        processoCNHDao.atualizarStatus(
            processoId = processoId,
            novoStatus = StatusProcessoCNH.CANCELADO
        )
    }

    /* ================= ETAPA ================= */

    suspend fun avancarEtapa(
        processo: ProcessoCNHEntity,
        responsavel: String,
        auditoriaRepository: AuditoriaProcessoRepository
    ) {
        val etapaAnterior = processo.etapa

        val proximaEtapa = when (etapaAnterior) {
            EtapaProcessoCNH.CRIADO -> EtapaProcessoCNH.DOCUMENTACAO
            EtapaProcessoCNH.DOCUMENTACAO -> EtapaProcessoCNH.EXAMES
            EtapaProcessoCNH.EXAMES -> EtapaProcessoCNH.AULAS_PROVAS
            EtapaProcessoCNH.AULAS_PROVAS -> EtapaProcessoCNH.CONCLUIDO
            EtapaProcessoCNH.CONCLUIDO,
            EtapaProcessoCNH.CANCELADO -> etapaAnterior
        }

        // Evita avanço inválido
        if (etapaAnterior == proximaEtapa) return

        // Atualiza etapa
        processoCNHDao.atualizarEtapa(
            processoId = processo.id,
            novaEtapa = proximaEtapa
        )

        // Registra auditoria
        auditoriaRepository.registrarAvancoEtapa(
            processoId = processo.id,
            etapaAnterior = etapaAnterior.name,
            etapaNova = proximaEtapa.name,
            responsavel = responsavel
        )
    }
}
