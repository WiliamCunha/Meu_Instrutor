package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.AuditoriaProcessoCNHDao
import com.example.myapplication.data.local.entity.AuditoriaProcessoCNHEntity
import com.example.myapplication.data.local.entity.EtapaProcessoCNH
import com.example.myapplication.domain.AuditoriaAcao
import java.time.LocalDateTime
import kotlinx.coroutines.flow.Flow

class AuditoriaProcessoRepository(
    private val dao: AuditoriaProcessoCNHDao
) {

    /* ================= CRIAÇÃO ================= */

    suspend fun registrarCriacao(
        processoId: Long,
        responsavel: String
    ) {
        dao.inserir(
            AuditoriaProcessoCNHEntity(
                processoId = processoId,
                acao = AuditoriaAcao.CRIADO.name,
                etapaAnterior = null,
                etapaNova = EtapaProcessoCNH.CRIADO.name,
                responsavel = responsavel,
                dataHora = LocalDateTime.now()
            )
        )
    }

    /* ================= AVANÇO DE ETAPA ================= */

    suspend fun registrarAvancoEtapa(
        processoId: Long,
        etapaAnterior: String,
        etapaNova: String,
        responsavel: String
    ) {
        dao.inserir(
            AuditoriaProcessoCNHEntity(
                processoId = processoId,
                acao = AuditoriaAcao.AVANCO_ETAPA.name,
                etapaAnterior = etapaAnterior,
                etapaNova = etapaNova,
                responsavel = responsavel,
                dataHora = LocalDateTime.now()
            )
        )
    }

    /* ================= CONCLUSÃO ================= */

    suspend fun registrarConclusao(
        processoId: Long,
        responsavel: String
    ) {
        dao.inserir(
            AuditoriaProcessoCNHEntity(
                processoId = processoId,
                acao = AuditoriaAcao.CONCLUIDO.name,
                etapaAnterior = EtapaProcessoCNH.AULAS_PROVAS.name,
                etapaNova = EtapaProcessoCNH.CONCLUIDO.name,
                responsavel = responsavel,
                dataHora = LocalDateTime.now()
            )
        )
    }
    fun listarPorProcesso(
        processoId: Long
    ): Flow<List<AuditoriaProcessoCNHEntity>> {
        return dao.listarPorProcesso(processoId)
    }
    fun auditoriaSeguranca(): Flow<List<AuditoriaProcessoCNHEntity>> {
        return dao.listarPorAcao(AuditoriaAcao.ACESSO_NEGADO.name)
    }

}
