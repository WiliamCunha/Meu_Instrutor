package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "clientes",
    indices = [
        Index(value = ["cpf"], unique = true),
        Index(value = ["email"], unique = true)
    ]
)
data class ClienteEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val nome: String,

    val cpf: String,

    val email: String,

    val telefone: String,

    val tipo: String = "CLIENTE"
)
