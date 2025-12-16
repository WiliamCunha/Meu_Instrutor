package com.example.myapplication.data.local.entity


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuarios")
data class UsuarioEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val nome: String,
    val email: String
)
