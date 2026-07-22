package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "auditoria_cliente")
data class AuditoriaClienteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val clienteId: Long,
    val acao: String,
    val descricao: String,
    val dataHora: LocalDateTime = LocalDateTime.now()

)
