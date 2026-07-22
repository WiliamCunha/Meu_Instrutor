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
    val categoriaAtual: String?,
    val categoriaDesejada: String?,
    val status: StatusProcessoCNH,
    val etapa: EtapaProcessoCNH = EtapaProcessoCNH.CRIADO,
    val dataCriacao: Long = System.currentTimeMillis()
)
