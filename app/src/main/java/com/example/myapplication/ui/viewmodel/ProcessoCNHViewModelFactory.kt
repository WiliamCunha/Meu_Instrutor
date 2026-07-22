package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.data.repository.AuditoriaProcessoRepository
import com.example.myapplication.data.repository.ProcessoCNHRepository

class ProcessoCNHViewModelFactory(
    private val processoRepository: ProcessoCNHRepository,
    private val auditoriaRepository: AuditoriaProcessoRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProcessoCNHViewModel::class.java)) {
            return ProcessoCNHViewModel(
                processoRepository = processoRepository,
                auditoriaRepository = auditoriaRepository
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
