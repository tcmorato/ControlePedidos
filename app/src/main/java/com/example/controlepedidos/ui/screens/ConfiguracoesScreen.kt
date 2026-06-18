package com.example.controlepedidos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.controlepedidos.ui.viewmodel.ConfiguracoesViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfiguracoesScreen(
    viewModel: ConfiguracoesViewModel,
    onNavigateBack: () -> Unit
) {
    // Observa os valores do DataStore (Flow convertido para State)
    // collectAsState(initial = ...): coleta o Flow com valor inicial
    val temaEscuro by viewModel.temaEscuro.collectAsState(initial = false)
    val nomeUsuario by viewModel.nomeUsuario.collectAsState(initial = "")

    // Estado local para edição do nome (antes de salvar no DataStore)
    var nomeEditavel by remember { mutableStateOf(nomeUsuario) }

    // Sincroniza nomeEditavel quando nomeUsuario muda do DataStore
    LaunchedEffect(nomeUsuario) {
        nomeEditavel = nomeUsuario
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Configurações") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            //tema escuro
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Tema Escuro", style = MaterialTheme.typography.bodyLarge)
                    // Switch: componente toggle (liga/desliga)
                    Switch(
                        checked = temaEscuro,
                        onCheckedChange = { viewModel.setTemaEscuro(it) }
                    )
                }
            }

            //nome do usuario
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Nome do Usuário", style = MaterialTheme.typography.bodyLarge)
                    OutlinedTextField(
                        value = nomeEditavel,
                        onValueChange = { nomeEditavel = it },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = { viewModel.setNomeUsuario(nomeEditavel) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Salvar Nome")
                    }
                }
            }
        }
    }
}