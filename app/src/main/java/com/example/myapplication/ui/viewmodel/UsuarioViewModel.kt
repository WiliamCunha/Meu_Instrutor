package com.example.myapplication.ui.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.entity.UsuarioEntity
import com.example.myapplication.data.repository.UsuarioRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class UsuarioViewModel(
    private val repository: UsuarioRepository
) : ViewModel() {

    val usuarios: StateFlow<List<UsuarioEntity>> =
        repository.listarTodos()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5_000),
                initialValue = emptyList()
            )

    fun inserirUsuario(nome: String, email: String) {
        viewModelScope.launch {
            repository.inserir(
                UsuarioEntity(
                    nome = nome,
                    email = email
                )
            )
        }
    }
}
