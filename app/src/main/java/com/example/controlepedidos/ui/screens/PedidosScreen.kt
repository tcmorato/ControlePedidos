package com.example.controlepedidos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.controlepedidos.domain.model.PedidoCompleto
import com.example.controlepedidos.ui.viewmodel.PedidoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PedidosScreen(
    viewModel: PedidoViewModel,
    onNavigateBack: () -> Unit,
    onAddPedido: () -> Unit,
    onEditPedido: (Long) -> Unit
) {
    // Observa a lista de pedidos do ViewModel (com relacionamentos)
    val pedidos by viewModel.pedidos.collectAsState()
    val mensagem by viewModel.mensagem.collectAsState()

    // Estado para controlar o AlertDialog de exclusão
    var pedidoParaExcluir by remember { mutableStateOf<PedidoCompleto?>(null) }

    val snackbarHostState = remember { SnackbarHostState() }

    // Mostra Snackbar quando há mensagem de sucesso/erro
    LaunchedEffect(mensagem) {
        mensagem?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.limparMensagem()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pedidos") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddPedido) {
                Icon(Icons.Default.Add, contentDescription = "Adicionar Pedido")
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        if (pedidos.isEmpty()) {
            // Estado vazio: nenhum pedido cadastrado
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Nenhum pedido cadastrado", style = MaterialTheme.typography.bodyLarge)
            }
        } else {
            // LazyColumn: lista eficiente que só renderiza itens visíveis
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(
                    items = pedidos,
                    key = { it.pedido.id }  // Chave única para otimizar recomposição
                ) { pedidoCompleto ->
                    PedidoItem(
                        pedidoCompleto = pedidoCompleto,
                        onEdit = { onEditPedido(pedidoCompleto.pedido.id) },
                        onDelete = { pedidoParaExcluir = pedidoCompleto }
                    )
                }
            }
        }
    }

    // AlertDialog para confirmação de exclusão (só aparece se pedidoParaExcluir != null)
    pedidoParaExcluir?.let { pedidoCompleto ->
        AlertDialog(
            onDismissRequest = { pedidoParaExcluir = null },
            title = { Text("Confirmar Exclusão") },
            text = { Text("Deseja realmente excluir o pedido #${pedidoCompleto.pedido.id}?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deletar(pedidoCompleto.pedido)
                        pedidoParaExcluir = null
                    }
                ) {
                    Text("Excluir", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { pedidoParaExcluir = null }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
private fun PedidoItem(
    pedidoCompleto: PedidoCompleto,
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
                // Número do pedido
                Text(
                    text = "Pedido #${pedidoCompleto.pedido.id}",
                    style = MaterialTheme.typography.titleMedium
                )
                // Nome do cliente (relacionamento)
                Text(
                    text = "Cliente: ${pedidoCompleto.cliente.nome}",
                    style = MaterialTheme.typography.bodyMedium
                )
                // Nome do produto (relacionamento)
                Text(
                    text = "Produto: ${pedidoCompleto.produto.nome}",
                    style = MaterialTheme.typography.bodyMedium
                )
                // Quantidade, data e hora
                Text(
                    text = "Qtd: ${pedidoCompleto.pedido.quantidade} | " +
                            "Data: ${pedidoCompleto.pedido.dataPedido} ${pedidoCompleto.pedido.horaPedido}",
                    style = MaterialTheme.typography.bodySmall
                )
                // Valor total (destacado em cor primária)
                Text(
                    text = "Total: R$ %.2f".format(pedidoCompleto.pedido.valorTotal),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            // Botões de ação (editar e excluir)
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
