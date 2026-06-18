package com.example.controlepedidos.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.controlepedidos.data.entity.Pedido
import com.example.controlepedidos.domain.model.PedidoCompleto
import kotlinx.coroutines.flow.Flow

@Dao
interface PedidoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(pedido: Pedido): Long

    @Update
    suspend fun atualizar(pedido: Pedido)

    @Delete
    suspend fun deletar(pedido: Pedido)

    @Transaction
    @Query("SELECT * FROM pedidos ORDER BY id DESC")
    fun listarTodosCompletos(): Flow<List<PedidoCompleto>>

    @Transaction
    @Query("SELECT * FROM pedidos WHERE id = :id")
    suspend fun buscarPorId(id: Long): PedidoCompleto?
}