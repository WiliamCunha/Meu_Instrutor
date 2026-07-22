package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.data.repository.AuditoriaSegurancaRepository

class AuditoriaSegurancaViewModelFactory(
    private val repository: AuditoriaSegurancaRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuditoriaSegurancaViewModel::class.java)) {
            return AuditoriaSegurancaViewModel(repository) as T
        }
        throw IllegalArgumentException("ViewModel desconhecido")
    }
}
