package com.example.myapplication.data.local.database

import androidx.room.TypeConverter
import com.example.myapplication.data.local.entity.StatusProcessoCNH

/**
 * TIPO: class
 * FINALIDADE: Converter StatusProcessoCNH para persistência no Room
 */
class StatusProcessoCNHConverter {

    @TypeConverter
    fun fromStatus(status: StatusProcessoCNH): String {
        return status.name
    }

    @TypeConverter
    fun toStatus(valor: String): StatusProcessoCNH {
        return StatusProcessoCNH.valueOf(valor)
    }
}
