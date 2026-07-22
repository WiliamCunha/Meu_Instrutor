package com.example.myapplication.ui.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.data.repository.AuditoriaProcessoRepository

class AuditoriaProcessoViewModelFactory(
    private val repository: AuditoriaProcessoRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuditoriaProcessoViewModel::class.java)) {
            return AuditoriaProcessoViewModel(repository) as T
        }
        throw IllegalArgumentException("ViewModel desconhecido")
    }
}
