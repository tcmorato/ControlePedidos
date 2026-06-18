package com.example.controlepedidos.data.repository

import com.example.controlepedidos.data.dao.ProdutoDao
import com.example.controlepedidos.data.entity.Produto
import kotlinx.coroutines.flow.Flow

class ProdutoRepository(private val produtoDao: ProdutoDao) {

    suspend fun inserir(produto: Produto) = produtoDao.inserir(produto)

    suspend fun atualizar(produto: Produto) = produtoDao.atualizar(produto)

    suspend fun deletar(produto: Produto) = produtoDao.deletar(produto)

    fun listarTodos(): Flow<List<Produto>> = produtoDao.listarTodos()

    suspend fun buscarPorId(id: Long): Produto? = produtoDao.buscarPorId(id)
}