package com.example.controlepedidos.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.controlepedidos.data.entity.Usuario
import com.example.controlepedidos.data.repository.UsuarioRepository
import com.example.controlepedidos.datastore.PreferenciasDataStore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val usuarioRepository: UsuarioRepository,
    private val preferenciasDataStore: PreferenciasDataStore
) : ViewModel() {
    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState: StateFlow<LoginState> = _loginState.asStateFlow()

    private val _erro = MutableStateFlow<String?>(null)
    val erro: StateFlow<String?> = _erro.asStateFlow()

    fun login(username: String, senha: String) {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading

            val usuario = usuarioRepository.autenticar(username, senha)
            if (usuario != null) {
                preferenciasDataStore.setNomeUsuario(usuario.nome)
                _loginState.value = LoginState.Success
            } else {
                _erro.value = "Usuário ou senha inválidos!"
                _loginState.value = LoginState.Error
            }
        }
    }
    fun resetarErro() {
        _erro.value = null
        _loginState.value = LoginState.Idle
    }

    fun inserirUsuarioPadrao() {
        viewModelScope.launch {
            usuarioRepository.inserir(
                Usuario(username = "admin", senha = "123456", nome = "Administrador")
            )
        }
    }

    fun limparErro() {
        _erro.value = null
    }
}

sealed class LoginState {
    object Idle : LoginState()      //primeira tela
    object Loading : LoginState()   //tela carregando
    object Success : LoginState()   //login efetuado
    object Error : LoginState()     //erro
}

class LoginViewModelFactory(
    private val repository: UsuarioRepository,
    private val dataStore: PreferenciasDataStore
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            return LoginViewModel(repository, dataStore) as T
        }
        throw IllegalArgumentException("ViewModel desconhecido")
    }
}