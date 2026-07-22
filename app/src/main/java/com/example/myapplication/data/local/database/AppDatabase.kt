package com.example.myapplication.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.myapplication.data.local.dao.*
import com.example.myapplication.data.local.database.converter.*
import com.example.myapplication.data.local.entity.*

@Database(
    entities = [
        // 👤 Usuários
        UsuarioEntity::class,

        // 👥 Domínio principal
        ClienteEntity::class,
        InstrutorEntity::class,
        ProcessoCNHEntity::class,

        // 📋 Auditorias
        AuditoriaClienteEntity::class,
        AuditoriaInstrutorEntity::class,
        AuditoriaProcessoCNHEntity::class,
        AuditoriaSegurancaEntity::class,
        AuditoriaAutenticacaoEntity::class,

        // ⏱️ Configuração de sessão (NOVO)
        ConfiguracaoSessaoEntity::class
    ],
    version = 2, // 🔴 AUMENTAR SEMPRE QUE ADICIONAR ENTIDADE
    exportSchema = false
)
@TypeConverters(
    // 🕒 Datas
    LocalDateTimeConverter::class,

    // 🚗 Processo CNH
    EtapaProcessoCNHConverter::class,
    StatusProcessoCNHConverter::class,
    TipoProcessoCNHConverter::class,

    // 📋 Auditoria
    AuditoriaAcaoConverter::class,

    // 👤 Perfil do usuário
    PerfilUsuarioConverter::class
)
abstract class AppDatabase : RoomDatabase() {

    // 👤 Usuários
    abstract fun usuarioDao(): UsuarioDao

    // 👥 Domínio principal
    abstract fun clienteDao(): ClienteDao
    abstract fun instrutorDao(): InstrutorDao
    abstract fun processoCNHDao(): ProcessoCNHDao

    // 📋 Auditorias
    abstract fun auditoriaClienteDao(): AuditoriaClienteDao
    abstract fun auditoriaInstrutorDao(): AuditoriaInstrutorDao
    abstract fun auditoriaProcessoCNHDao(): AuditoriaProcessoCNHDao
    abstract fun auditoriaSegurancaDao(): AuditoriaSegurancaDao
    abstract fun auditoriaAutenticacaoDao(): AuditoriaAutenticacaoDao

    // ⏱️ Configuração de sessão (NOVO)
    abstract fun configuracaoSessaoDao(): ConfiguracaoSessaoDao



    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "meu_instrutor"
                )
                    // ⚠️ DEV ONLY
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
