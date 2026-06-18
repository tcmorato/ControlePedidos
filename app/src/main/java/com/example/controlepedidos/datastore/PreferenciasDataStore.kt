package com.example.controlepedidos.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "preferencias")

class PreferenciasDataStore(private val context: Context) {

    companion object {
        // Chaves das preferências. Cada chave tem um nome único e um tipo.
        val TEMA_ESCURO = booleanPreferencesKey("tema_escuro")
        val NOME_USUARIO = stringPreferencesKey("nome_usuario")
        val NOTIFICACOES = booleanPreferencesKey("notificacoes")
    }

    val temaEscuro: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[TEMA_ESCURO] ?: false
    }
    val nomeUsuario: Flow<String> = context.dataStore.data.map { preferences ->
        preferences[NOME_USUARIO] ?: ""
    }
    val notificacoes: Flow<Boolean> = context.dataStore.data.map { preferences ->
        preferences[NOTIFICACOES] ?: true
    }

    suspend fun setTemaEscuro(escuro: Boolean) {
        context.dataStore.edit { preferences ->
            preferences[TEMA_ESCURO] = escuro
        }
    }

    suspend fun setNomeUsuario(nome: String) {
        context.dataStore.edit { preferences ->
            preferences[NOME_USUARIO] = nome
        }
    }
}
