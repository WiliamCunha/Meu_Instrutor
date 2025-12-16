package com.example.myapplication.data.local.database

import com.example.myapplication.data.local.entity.ClienteEntity
import com.example.myapplication.data.local.entity.InstrutorEntity
import com.example.myapplication.data.local.entity.TipoProcessoCNH
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object SeedDatabase {

    fun popular(database: AppDatabase) {
        CoroutineScope(Dispatchers.IO).launch {

            // Cliente exemplo
            database.clienteDao().inserir(
                ClienteEntity(
                    nome = "João da Silva",
                    cpf = "12345678900",
                    tipoProcesso = TipoProcessoCNH.PRIMEIRA_HABILITACAO
                )
            )

            // Instrutores exemplo
            database.instrutorDao().inserir(
                InstrutorEntity(
                    nome = "Carlos Instrutor",
                    cpf = "11122233344",
                    credencialDetran = "DET-001",
                    ativo = true
                )
            )

            database.instrutorDao().inserir(
                InstrutorEntity(
                    nome = "Ana Instrutora",
                    cpf = "55566677788",
                    credencialDetran = "DET-002",
                    ativo = true
                )
            )
        }
    }
}
