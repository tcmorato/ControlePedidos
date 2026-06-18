package com.example.controlepedidos.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.controlepedidos.data.entity.Usuario
import kotlinx.coroutines.flow.Flow

@Dao
interface UsuarioDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun inserir(usuario: Usuario): Long

    @Query("SELECT * FROM usuarios WHERE username = :username AND senha = :senha LIMIT 1")
    suspend fun autenticar(username: String, senha: String): Usuario?

    @Query("SELECT * FROM usuarios")
    fun listarTodos(): Flow<List<Usuario>>
}