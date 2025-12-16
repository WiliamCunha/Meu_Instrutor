package com.example.myapplication.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.myapplication.data.local.dao.ClienteDao
import com.example.myapplication.data.local.dao.InstrutorDao
import com.example.myapplication.data.local.dao.ProcessoCNHDao
import com.example.myapplication.data.local.dao.UsuarioDao
import com.example.myapplication.data.local.entity.ClienteEntity
import com.example.myapplication.data.local.entity.InstrutorEntity
import com.example.myapplication.data.local.entity.ProcessoCNHEntity
import com.example.myapplication.data.local.entity.UsuarioEntity
import com.example.myapplication.data.local.database.StatusProcessoCNHConverter


@Database(
    entities = [
        UsuarioEntity::class,
        ClienteEntity::class,
        InstrutorEntity::class,
        ProcessoCNHEntity::class
    ],
    version = 3,
    exportSchema = false
)
@TypeConverters(
    TipoProcessoCNHConverter::class,
    StatusProcessoCNHConverter::class
)

abstract class AppDatabase : RoomDatabase() {

    abstract fun usuarioDao(): UsuarioDao
    abstract fun clienteDao(): ClienteDao
    abstract fun instrutorDao(): InstrutorDao
    abstract fun processoCNHDao(): ProcessoCNHDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "meu_instrutor_db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
    }
}
