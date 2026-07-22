package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.entity.AuditoriaProcessoCNHEntity
import com.example.myapplication.data.repository.AuditoriaProcessoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class AuditoriaProcessoViewModel(
    private val repository: AuditoriaProcessoRepository
) : ViewModel() {

    fun auditoriasPorProcesso(processoId: Long): StateFlow<List<AuditoriaProcessoCNHEntity>> {
        return repository
            .listarPorProcesso(processoId)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )
    }
}
