package com.example.controlepedidos.data.repository

import com.example.controlepedidos.data.dao.PedidoDao
import com.example.controlepedidos.data.entity.Pedido
import com.example.controlepedidos.domain.model.PedidoCompleto
import kotlinx.coroutines.flow.Flow

class PedidoRepository(private val pedidoDao: PedidoDao) {

    suspend fun inserir(pedido: Pedido) = pedidoDao.inserir(pedido)

    suspend fun atualizar(pedido: Pedido) = pedidoDao.atualizar(pedido)

    suspend fun deletar(pedido: Pedido) = pedidoDao.deletar(pedido)

    fun listarTodosCompletos(): Flow<List<PedidoCompleto>> = pedidoDao.listarTodosCompletos()

    suspend fun buscarPorId(id: Long): PedidoCompleto? = pedidoDao.buscarPorId(id)
}