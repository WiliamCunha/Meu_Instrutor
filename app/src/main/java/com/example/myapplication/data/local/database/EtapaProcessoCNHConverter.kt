package com.example.myapplication.data.local.database

import androidx.room.TypeConverter
import com.example.myapplication.data.local.entity.EtapaProcessoCNH

class EtapaProcessoCNHConverter {

    @TypeConverter
    fun fromEnum(value: EtapaProcessoCNH): String = value.name

    @TypeConverter
    fun toEnum(value: String): EtapaProcessoCNH =
        EtapaProcessoCNH.valueOf(value)
}
