package com.example.controlepedidos.data.repository

import com.example.controlepedidos.data.dao.UsuarioDao
import com.example.controlepedidos.data.entity.Usuario
import kotlinx.coroutines.flow.Flow

class UsuarioRepository(private val usuarioDao: UsuarioDao) {

    suspend fun inserir(usuario: Usuario) = usuarioDao.inserir(usuario)

    suspend fun autenticar(username: String, senha: String): Usuario? {
        return usuarioDao.autenticar(username, senha)
    }

    fun listarTodos(): Flow<List<Usuario>> = usuarioDao.listarTodos()
}