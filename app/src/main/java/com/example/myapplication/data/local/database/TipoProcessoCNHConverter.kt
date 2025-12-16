package com.example.myapplication.data.local.database

import androidx.room.TypeConverter
import com.example.myapplication.data.local.entity.TipoProcessoCNH

class TipoProcessoCNHConverter {

    @TypeConverter
    fun fromTipoProcesso(tipo: TipoProcessoCNH): String {
        return tipo.name
    }

    @TypeConverter
    fun toTipoProcesso(valor: String): TipoProcessoCNH {
        return TipoProcessoCNH.valueOf(valor)
    }
}
