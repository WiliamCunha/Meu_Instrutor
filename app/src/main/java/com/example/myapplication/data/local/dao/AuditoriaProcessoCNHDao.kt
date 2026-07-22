package com.example.myapplication.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication.data.local.entity.AuditoriaProcessoCNHEntity
import com.example.myapplication.domain.TentativaSuspeita
import kotlinx.coroutines.flow.Flow
import java.time.LocalDateTime

@Dao
interface AuditoriaProcessoCNHDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(log: AuditoriaProcessoCNHEntity)

    @Query("""
        SELECT * FROM auditoria_processo_cnh
        WHERE processoId = :processoId
        ORDER BY dataHora DESC
    """)
    fun listarPorProcesso(processoId: Long): Flow<List<AuditoriaProcessoCNHEntity>>

    @Query("""
    SELECT * FROM auditoria_processo_cnh
    WHERE acao = :acao
    ORDER BY dataHora DESC
""")
    fun listarPorAcao(acao: String): Flow<List<AuditoriaProcessoCNHEntity>>

    @Query("""
    SELECT responsavel, COUNT(*) as total
    FROM auditoria_processo_cnh
    WHERE acao = 'ACESSO_NEGADO'
      AND dataHora >= :inicio
    GROUP BY responsavel
    HAVING total >= :limite
""")
    suspend fun detectarTentativasSuspeitas(
        inicio: LocalDateTime,
        limite: Int
    ): List<TentativaSuspeita>


}
