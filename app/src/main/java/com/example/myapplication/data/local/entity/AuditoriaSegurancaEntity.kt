package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "auditoria_seguranca")
data class AuditoriaSegurancaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val dataHora: Long,
    val descricao: String
)
