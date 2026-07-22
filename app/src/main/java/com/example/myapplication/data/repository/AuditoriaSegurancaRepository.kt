package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.AuditoriaSegurancaDao
import kotlinx.coroutines.flow.Flow

class AuditoriaSegurancaRepository(
    private val dao: AuditoriaSegurancaDao
) {

    fun existeAlertaRecente(): Flow<Boolean> =
        dao.existeAlertaRecente()
}
