package com.example.controlepedidos.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.controlepedidos.datastore.PreferenciasDataStore
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ConfiguracoesViewModel(private val dataStore: PreferenciasDataStore) : ViewModel() {

    val temaEscuro: StateFlow<Boolean> = dataStore.temaEscuro
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = false
        )

    val nomeUsuario: StateFlow<String> = dataStore.nomeUsuario
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = ""
        )

    fun setTemaEscuro(escuro: Boolean) {
        viewModelScope.launch {
            dataStore.setTemaEscuro(escuro)
        }
    }

    fun setNomeUsuario(nome: String) {
        viewModelScope.launch {
            dataStore.setNomeUsuario(nome)
        }
    }
}

class ConfiguracoesViewModelFactory(private val dataStore: PreferenciasDataStore) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ConfiguracoesViewModel::class.java)) {
            return ConfiguracoesViewModel(dataStore) as T
        }
        throw IllegalArgumentException("ViewModel desconhecido")
    }
}