package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.data.repository.ProcessoCNHRepository

class ProcessoCNHViewModelFactory(
    private val repository: ProcessoCNHRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProcessoCNHViewModel::class.java)) {
            return ProcessoCNHViewModel(repository) as T
        }
        throw IllegalArgumentException("ViewModel desconhecido")
    }
}
