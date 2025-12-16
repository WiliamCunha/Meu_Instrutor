package com.example.myapplication.data.local.entity

import com.example.myapplication.data.local.entity.TipoProcessoCNH

data class ProcessoCNHDetalhado(
    val id: Long,
    val tipoProcesso: TipoProcessoCNH,
    val categoriaAtual: String?,
    val categoriaDesejada: String?,
    val dataCriacao: Long, // timestamp
    val nomeInstrutor: String
)
