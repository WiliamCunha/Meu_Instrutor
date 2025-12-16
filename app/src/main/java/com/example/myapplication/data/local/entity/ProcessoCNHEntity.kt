package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * TIPO: data class
 * FINALIDADE: Entity do processo CNH
 */
@Entity(tableName = "processo_cnh")
data class ProcessoCNHEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val clienteId: Long,
    val instrutorId: Long,

    val tipoProcesso: TipoProcessoCNH,

    val status: StatusProcessoCNH = StatusProcessoCNH.EM_ANDAMENTO,

    val categoriaAtual: String?,
    val categoriaDesejada: String?,

    val dataCriacao: Long = System.currentTimeMillis()
)
