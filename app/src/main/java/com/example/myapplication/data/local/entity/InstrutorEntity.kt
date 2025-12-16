package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "instrutores")
data class InstrutorEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val nome: String,

    val cpf: String,

    val credencialDetran: String,

    val ativo: Boolean = true
)
