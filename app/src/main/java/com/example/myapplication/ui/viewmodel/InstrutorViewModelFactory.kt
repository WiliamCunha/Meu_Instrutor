package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.data.repository.AuditoriaInstrutorRepository
import com.example.myapplication.data.repository.CpfEmailValidatorRepository
import com.example.myapplication.data.repository.InstrutorRepository

class InstrutorViewModelFactory(
    private val repository: InstrutorRepository,
    private val auditoriaRepository: AuditoriaInstrutorRepository,
    private val cpfEmailValidator: CpfEmailValidatorRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(InstrutorViewModel::class.java)) {
            return InstrutorViewModel(
                repository = repository,
                auditoriaRepository = auditoriaRepository,
                cpfEmailValidator = cpfEmailValidator
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
