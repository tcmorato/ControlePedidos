package com.example.controlepedidos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.controlepedidos.data.entity.Cliente
import com.example.controlepedidos.ui.viewmodel.ClienteViewModel
import androidx.compose.material.icons.automirrored.filled.ArrowBack

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClientesScreen(
    viewModel: ClienteViewModel,
    onNavigateBack: () -> Unit,
    onAddCliente: () -> Unit,
    onEditCliente: (Long) -> Unit
) {
    val clientes by viewModel.clientes.collectAsState()
    val mensagem by viewModel.mensagem.collectAsState()

    var clienteParaExcluir by remember { mutableStateOf<Cliente?>(null) }

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(mensagem) {
        mensagem?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.limparMensagem()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Clientes") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddCliente) {
                Icon(Icons.Default.Add, contentDescription = "Adicionar")
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        if (clientes.isEmpty()) {
            // Tela vazia
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Nenhum cliente cadastrado", style = MaterialTheme.typography.bodyLarge)
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(
                    items = clientes,
                    key = { it.id }  // Chave única para otimizar recomposição
                ) { cliente ->
                    ClienteItem(
                        cliente = cliente,
                        onEdit = { onEditCliente(cliente.id) },
                        onDelete = { clienteParaExcluir = cliente }
                    )
                }
            }
        }
    }

    // AlertDialog para confirmação de exclusão
    clienteParaExcluir?.let { cliente ->
        AlertDialog(
            onDismissRequest = { clienteParaExcluir = null },
            title = { Text("Confirmar Exclusão") },
            text = { Text("Deseja realmente excluir ${cliente.nome}?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deletar(cliente)
                        clienteParaExcluir = null
                    }
                ) {
                    Text("Excluir", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { clienteParaExcluir = null }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
private fun ClienteItem(
    cliente: Cliente,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = cliente.nome, style = MaterialTheme.typography.titleMedium)
                Text(text = cliente.telefone, style = MaterialTheme.typography.bodyMedium)
                Text(text = cliente.cidade, style = MaterialTheme.typography.bodySmall)
            }
            Row {
                IconButton(onClick = onEdit) {
                    Icon(Icons.Default.Edit, contentDescription = "Editar")
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = "Excluir",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}