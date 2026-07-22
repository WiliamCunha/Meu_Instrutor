package com.example.myapplication.data.local.database

import androidx.room.TypeConverter
import com.example.myapplication.domain.AuditoriaAcao

class AuditoriaAcaoConverter {

    @TypeConverter
    fun fromAuditoriaAcao(value: AuditoriaAcao): String {
        return value.name
    }

    @TypeConverter
    fun toAuditoriaAcao(value: String): AuditoriaAcao {
        return AuditoriaAcao.valueOf(value)
    }
}
