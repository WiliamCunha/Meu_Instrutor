package com.example.myapplication.data.local.database.converter

import androidx.room.TypeConverter
import com.example.myapplication.domain.PerfilUsuario

class PerfilUsuarioConverter {

    @TypeConverter
    fun fromPerfil(perfil: PerfilUsuario): String {
        return perfil.name
    }

    @TypeConverter
    fun toPerfil(valor: String): PerfilUsuario {
        return PerfilUsuario.valueOf(valor)
    }
}
