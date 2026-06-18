package com.example.controlepedidos.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.controlepedidos.data.entity.Produto
import com.example.controlepedidos.data.repository.ProdutoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProdutoViewModel(private val repository: ProdutoRepository) : ViewModel() {

    private val _produtos = MutableStateFlow<List<Produto>>(emptyList())
    val produtos: StateFlow<List<Produto>> = _produtos.asStateFlow()

    private val _produtoAtual = MutableStateFlow<Produto?>(null)
    val produtoAtual: StateFlow<Produto?> = _produtoAtual.asStateFlow()

    private val _mensagem = MutableStateFlow<String?>(null)
    val mensagem: StateFlow<String?> = _mensagem.asStateFlow()

    init {
        carregarProdutos()
    }

    private fun carregarProdutos() {
        viewModelScope.launch {
            repository.listarTodos().collect { lista ->
                _produtos.value = lista
            }
        }
    }

    fun salvar(produto: Produto) {
        viewModelScope.launch {
            if (produto.id == 0L) {
                repository.inserir(produto)
                _mensagem.value = "Produto cadastrado com sucesso!"
            } else {
                repository.atualizar(produto)
                _mensagem.value = "Produto atualizado com sucesso!"
            }
        }
    }

    fun deletar(produto: Produto) {
        viewModelScope.launch {
            repository.deletar(produto)
            _mensagem.value = "Produto excluído com sucesso!"
        }
    }

    fun buscarPorId(id: Long) {
        viewModelScope.launch {
            _produtoAtual.value = repository.buscarPorId(id)
        }
    }

    fun limparMensagem() {
        _mensagem.value = null
    }

    fun limparProdutoAtual() {
        _produtoAtual.value = null
    }
}

class ProdutoViewModelFactory(private val repository: ProdutoRepository) :
    ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProdutoViewModel::class.java)) {
            return ProdutoViewModel(repository) as T
        }
        throw IllegalArgumentException("ViewModel desconhecido")
    }
}