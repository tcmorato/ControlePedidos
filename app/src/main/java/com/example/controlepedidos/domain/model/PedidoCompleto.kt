package com.example.controlepedidos.domain.model

import androidx.room.Embedded
import androidx.room.Relation
import com.example.controlepedidos.data.entity.Cliente
import com.example.controlepedidos.data.entity.Pedido
import com.example.controlepedidos.data.entity.Produto

data class PedidoCompleto(
    @Embedded
    val pedido: Pedido,

    @Relation(
        parentColumn = "clienteId",
        entityColumn = "id"
    )
    val cliente: Cliente,

    @Relation(
        parentColumn = "produtoId",
        entityColumn = "id"
    )
    val produto: Produto
)