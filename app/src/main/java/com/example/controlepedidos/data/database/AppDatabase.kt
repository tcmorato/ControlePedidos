package com.example.controlepedidos.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.controlepedidos.data.dao.ClienteDao
import com.example.controlepedidos.data.dao.PedidoDao
import com.example.controlepedidos.data.dao.ProdutoDao
import com.example.controlepedidos.data.dao.UsuarioDao
import com.example.controlepedidos.data.entity.Cliente
import com.example.controlepedidos.data.entity.Pedido
import com.example.controlepedidos.data.entity.Produto
import com.example.controlepedidos.data.entity.Usuario

@Database(
    entities = [Usuario::class, Cliente::class, Produto::class, Pedido::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun usuarioDao(): UsuarioDao
    abstract fun clienteDao(): ClienteDao
    abstract fun produtoDao(): ProdutoDao
    abstract fun pedidoDao(): PedidoDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: buildDatabase(context).also { INSTANCE = it }
            }
        }

        private fun buildDatabase(context: Context): AppDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "controle_pedidos_database"
            )
                .fallbackToDestructiveMigration()
                .build()
        }
    }
}