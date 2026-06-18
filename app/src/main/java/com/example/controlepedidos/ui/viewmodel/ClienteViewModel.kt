package com.example.controlepedidos.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.controlepedidos.data.entity.Cliente
import com.example.controlepedidos.data.repository.ClienteRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ClienteViewModel(private val repository: ClienteRepository) : ViewModel() {

    // Lista de clientes - observada pela UI via collectAsState()
    private val _clientes = MutableStateFlow<List<Cliente>>(emptyList())
    val clientes: StateFlow<List<Cliente>> = _clientes.asStateFlow()

    private val _clienteAtual = MutableStateFlow<Cliente?>(null)
    val clienteAtual: StateFlow<Cliente?> = _clienteAtual.asStateFlow()

    private val _mensagem = MutableStateFlow<String?>(null)
    val mensagem: StateFlow<String?> = _mensagem.asStateFlow()

    init {
        carregarClientes()
    }

    private fun carregarClientes() {
        viewModelScope.launch {
            repository.listarTodos().collect { lista ->
                _clientes.value = lista
            }
        }
    }

    fun salvar(cliente: Cliente) {
        viewModelScope.launch {
            if (cliente.id == 0L) {
                repository.inserir(cliente)
                _mensagem.value = "Cliente cadastrado com sucesso!"
            } else {
                repository.atualizar(cliente)
                _mensagem.value = "Cliente atualizado com sucesso!"
            }
        }
    }

    fun deletar(cliente: Cliente) {
        viewModelScope.launch {
            repository.deletar(cliente)
            _mensagem.value = "Cliente excluído com sucesso!"
        }
    }

    fun buscarPorId(id: Long) {
        viewModelScope.launch {
            _clienteAtual.value = repository.buscarPorId(id)
        }
    }

    fun limparMensagem() {
        _mensagem.value = null
    }

    fun limparClienteAtual() {
        _clienteAtual.value = null
    }
}

class ClienteViewModelFactory(private val repository: ClienteRepository) :
    ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ClienteViewModel::class.java)) {
            return ClienteViewModel(repository) as T
        }
        throw IllegalArgumentException("ViewModel desconhecido")
    }
}