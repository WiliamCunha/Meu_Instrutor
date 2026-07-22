package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.myapplication.domain.PerfilUsuario

@Entity(
    tableName = "usuarios",
    indices = [
        Index(value = ["email"], unique = true)
    ]
)
data class UsuarioEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    val nome: String,

    val email: String, // deve ser salvo normalizado: trim().lowercase()

    val senha: String, // 🔐 idealmente armazenar hash futuramente

    // 🔐 Perfil de acesso (RBAC)
    val perfil: PerfilUsuario = PerfilUsuario.USUARIO
)
