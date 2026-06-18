package com.example.controlepedidos.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.controlepedidos.data.entity.Cliente
import com.example.controlepedidos.data.entity.Pedido
import com.example.controlepedidos.data.entity.Produto
import com.example.controlepedidos.data.repository.ClienteRepository
import com.example.controlepedidos.data.repository.PedidoRepository
import com.example.controlepedidos.data.repository.ProdutoRepository
import com.example.controlepedidos.domain.model.PedidoCompleto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PedidoViewModel(
    private val pedidoRepository: PedidoRepository,
    private val clienteRepository: ClienteRepository,
    private val produtoRepository: ProdutoRepository
) : ViewModel() {

    private val _pedidos = MutableStateFlow<List<PedidoCompleto>>(emptyList())
    val pedidos: StateFlow<List<PedidoCompleto>> = _pedidos.asStateFlow()

    private val _clientes = MutableStateFlow<List<Cliente>>(emptyList())
    val clientes: StateFlow<List<Cliente>> = _clientes.asStateFlow()

    private val _produtos = MutableStateFlow<List<Produto>>(emptyList())
    val produtos: StateFlow<List<Produto>> = _produtos.asStateFlow()

    private val _pedidoAtual = MutableStateFlow<PedidoCompleto?>(null)
    val pedidoAtual: StateFlow<PedidoCompleto?> = _pedidoAtual.asStateFlow()

    private val _mensagem = MutableStateFlow<String?>(null)
    val mensagem: StateFlow<String?> = _mensagem.asStateFlow()

    init {
        carregarPedidos()
        carregarClientesEProdutos()
    }

    private fun carregarPedidos() {
        viewModelScope.launch {
            pedidoRepository.listarTodosCompletos().collect { lista ->
                _pedidos.value = lista
            }
        }
    }

    private fun carregarClientesEProdutos() {
        viewModelScope.launch {
            clienteRepository.listarTodos().collect { _clientes.value = it }
        }
        viewModelScope.launch {
            produtoRepository.listarTodos().collect { _produtos.value = it }
        }
    }

    fun salvar(pedido: Pedido) {
        viewModelScope.launch {
            if (pedido.id == 0L) {
                pedidoRepository.inserir(pedido)
                _mensagem.value = "Pedido cadastrado com sucesso!"
            } else {
                pedidoRepository.atualizar(pedido)
                _mensagem.value = "Pedido atualizado com sucesso!"
            }
        }
    }

    fun deletar(pedido: Pedido) {
        viewModelScope.launch {
            pedidoRepository.deletar(pedido)
            _mensagem.value = "Pedido excluído com sucesso!"
        }
    }

    fun buscarPorId(id: Long) {
        viewModelScope.launch {
            _pedidoAtual.value = pedidoRepository.buscarPorId(id)
        }
    }

    fun limparMensagem() {
        _mensagem.value = null
    }

    fun limparPedidoAtual() {
        _pedidoAtual.value = null
    }
}

class PedidoViewModelFactory(
    private val pedidoRepository: PedidoRepository,
    private val clienteRepository: ClienteRepository,
    private val produtoRepository: ProdutoRepository
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PedidoViewModel::class.java)) {
            return PedidoViewModel(pedidoRepository, clienteRepository, produtoRepository) as T
        }
        throw IllegalArgumentException("ViewModel desconhecido")
    }
}