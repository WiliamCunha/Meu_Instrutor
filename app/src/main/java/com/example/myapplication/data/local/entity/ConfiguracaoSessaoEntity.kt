package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.myapplication.domain.PerfilUsuario

@Entity(tableName = "configuracao_sessao")
data class ConfiguracaoSessaoEntity(
    @PrimaryKey
    val perfil: PerfilUsuario,
    val minutosSessao: Int
)
