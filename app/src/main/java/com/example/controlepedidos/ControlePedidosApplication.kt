package com.example.controlepedidos

import android.app.Application
import com.example.controlepedidos.data.database.AppDatabase
import com.example.controlepedidos.data.repository.ClienteRepository
import com.example.controlepedidos.data.repository.PedidoRepository
import com.example.controlepedidos.data.repository.ProdutoRepository
import com.example.controlepedidos.data.repository.UsuarioRepository
import com.example.controlepedidos.datastore.PreferenciasDataStore

class ControlePedidosApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val usuarioRepository by lazy { UsuarioRepository(database.usuarioDao()) }
    val clienteRepository by lazy { ClienteRepository(database.clienteDao()) }
    val produtoRepository by lazy { ProdutoRepository(database.produtoDao()) }
    val pedidoRepository by lazy { PedidoRepository(database.pedidoDao()) }

    val preferenciasDataStore by lazy { PreferenciasDataStore(this) }
}