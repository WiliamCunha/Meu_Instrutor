package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * 📌 Representa um instrutor no banco local (Room)
 * - email e cpf são únicos
 * - id é gerado automaticamente
 */
@Entity(
    tableName = "instrutores",
    indices = [
        Index(value = ["cpf"], unique = true),
        Index(value = ["email"], unique = true)
    ]
)
data class InstrutorEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val nome: String,

    val cpf: String,

    val email: String,

    val telefone: String
)
