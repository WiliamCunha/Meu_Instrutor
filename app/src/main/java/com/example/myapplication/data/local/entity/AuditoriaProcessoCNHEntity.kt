package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(
    tableName = "auditoria_processo_cnh",
    indices = [
        Index(value = ["acao", "dataHora"]),
        Index(value = ["responsavel"])
    ]
)
data class AuditoriaProcessoCNHEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val processoId: Long,
    val acao: String,
    val etapaAnterior: String?,
    val etapaNova: String?,
    val responsavel: String,
    val dataHora: LocalDateTime
)
