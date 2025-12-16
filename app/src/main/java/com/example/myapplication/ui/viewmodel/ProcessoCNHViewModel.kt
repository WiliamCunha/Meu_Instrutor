package com.example.myapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.entity.InstrutorEntity
import com.example.myapplication.data.local.entity.ProcessoCNHEntity
import com.example.myapplication.data.local.entity.StatusProcessoCNH
import com.example.myapplication.data.local.entity.TipoProcessoCNH
import com.example.myapplication.data.repository.ProcessoCNHRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

/**
 * TIPO: ViewModel
 * FINALIDADE: Orquestrar regras de UI do processo CNH
 */
class ProcessoCNHViewModel(
    private val repository: ProcessoCNHRepository
) : ViewModel() {

    /* ================= INSTRUTORES ================= */

    fun listarInstrutoresAtivos(): Flow<List<InstrutorEntity>> {
        return repository.listarInstrutoresAtivos()
    }

    /* ================= PROCESSOS ================= */

    fun criarProcesso(
        clienteId: Long,
        instrutorId: Long,
        tipoProcesso: TipoProcessoCNH,
        categoriaAtual: String? = null,
        categoriaDesejada: String? = null
    ) {
        viewModelScope.launch {
            repository.criarProcesso(
                clienteId = clienteId,
                instrutorId = instrutorId,
                tipoProcesso = tipoProcesso,
                categoriaAtual = categoriaAtual,
                categoriaDesejada = categoriaDesejada
            )
        }
    }

    fun listarPorCliente(clienteId: Long): Flow<List<ProcessoCNHEntity>> {
        return repository.listarPorCliente(clienteId)
    }

    fun listarTodos(): Flow<List<ProcessoCNHEntity>> {
        return repository.listarTodos()
    }

    fun concluirProcesso(processoId: Long) {
        viewModelScope.launch {
            repository.atualizarStatusProcesso(
                processoId = processoId,
                novoStatus = StatusProcessoCNH.CONCLUIDO
            )
        }
    }

    fun cancelarProcesso(processoId: Long) {
        viewModelScope.launch {
            repository.atualizarStatusProcesso(
                processoId = processoId,
                novoStatus = StatusProcessoCNH.CANCELADO
            )
        }
    }
}
