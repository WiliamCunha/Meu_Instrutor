package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

@Entity(tableName = "auditoria_autenticacao")
data class AuditoriaAutenticacaoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,

    val email: String,
    val acao: String, // LOGIN_SUCESSO, LOGIN_FALHA, LOGOUT, SESSAO_EXPIRADA
    val origem: String, // Ex: "LoginScreen", "StartScreen", "MenuScreen"
    val dataHora: Long = System.currentTimeMillis()
)
