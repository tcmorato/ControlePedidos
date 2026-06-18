package com.example.controlepedidos.data.repository

import com.example.controlepedidos.data.dao.ClienteDao
import com.example.controlepedidos.data.entity.Cliente
import kotlinx.coroutines.flow.Flow

class ClienteRepository(private val clienteDao: ClienteDao) {

    suspend fun inserir(cliente: Cliente) = clienteDao.inserir(cliente)

    suspend fun atualizar(cliente: Cliente) = clienteDao.atualizar(cliente)

    suspend fun deletar(cliente: Cliente) = clienteDao.deletar(cliente)

    fun listarTodos(): Flow<List<Cliente>> = clienteDao.listarTodos()

    suspend fun buscarPorId(id: Long): Cliente? = clienteDao.buscarPorId(id)
}