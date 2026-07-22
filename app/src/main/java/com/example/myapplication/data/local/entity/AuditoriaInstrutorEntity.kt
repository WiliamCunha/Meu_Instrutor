package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.myapplication.domain.AuditoriaAcao
import java.time.LocalDateTime

@Entity(tableName = "auditoria_instrutor")
data class AuditoriaInstrutorEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val instrutorId: Long,

    // ✅ Padronizado com o resto do app
    val acao: AuditoriaAcao,

    val descricao: String,

    // ✅ Correto: USUÁRIO (não responsável)
    val usuario: String,

    val dataHora: LocalDateTime = LocalDateTime.now()
)
