package com.example.controlepedidos.ui.screens

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.controlepedidos.data.entity.Pedido
import com.example.controlepedidos.ui.viewmodel.PedidoViewModel
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PedidoFormScreen(
    viewModel: PedidoViewModel,
    pedidoId: Long,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current

    // Observa listas de clientes e produtos para os dropdowns
    val clientes by viewModel.clientes.collectAsState()
    val produtos by viewModel.produtos.collectAsState()
    val pedidoAtual by viewModel.pedidoAtual.collectAsState()
    val mensagem by viewModel.mensagem.collectAsState()

    // Estados dos campos do formulário
    var clienteSelecionado by remember { mutableStateOf<Long?>(null) }
    var produtoSelecionado by remember { mutableStateOf<Long?>(null) }
    var quantidade by remember { mutableStateOf("") }
    var dataPedido by remember { mutableStateOf("") }
    var horaPedido by remember { mutableStateOf("") }

    // Estados de expansão dos dropdowns
    var expandedCliente by remember { mutableStateOf(false) }
    var expandedProduto by remember { mutableStateOf(false) }

    // ===== DATEPICKER =====
    // Calendar.getInstance(): obtém a data/hora atual do dispositivo
    val calendar = Calendar.getInstance()
    val datePickerDialog = DatePickerDialog(
        context,  // Context necessário para criar o diálogo
        { _, year, month, day ->
            // Callback chamado quando usuário seleciona uma data
            // month começa em 0 (janeiro=0), por isso month + 1
            dataPedido = String.format("%02d/%02d/%04d", day, month + 1, year)
        },
        calendar.get(Calendar.YEAR),      // Ano atual (pré-selecionado)
        calendar.get(Calendar.MONTH),     // Mês atual (pré-selecionado)
        calendar.get(Calendar.DAY_OF_MONTH) // Dia atual (pré-selecionado)
    )

    // ===== TIMEPICKER =====
    val timePickerDialog = TimePickerDialog(
        context,
        { _, hour, minute ->
            // Callback chamado quando usuário seleciona uma hora
            horaPedido = String.format("%02d:%02d", hour, minute)
        },
        calendar.get(Calendar.HOUR_OF_DAY), // Hora atual (formato 24h)
        calendar.get(Calendar.MINUTE),      // Minuto atual
        true                                // true = formato 24 horas
    )

    // Carrega pedido existente se estiver editando
    LaunchedEffect(pedidoId) {
        if (pedidoId > 0) {
            viewModel.buscarPorId(pedidoId)
        }
    }

    // Preenche campos quando o pedido é carregado
    LaunchedEffect(pedidoAtual) {
        pedidoAtual?.let {
            clienteSelecionado = it.pedido.clienteId
            produtoSelecionado = it.pedido.produtoId
            quantidade = it.pedido.quantidade.toString()
            dataPedido = it.pedido.dataPedido
            horaPedido = it.pedido.horaPedido
        }
    }

    // Volta para listagem após salvar
    LaunchedEffect(mensagem) {
        if (mensagem != null) {
            onNavigateBack()
            viewModel.limparMensagem()
            viewModel.limparPedidoAtual()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (pedidoId > 0) "Editar Pedido" else "Novo Pedido") },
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
            // ===== DROPDOWN DE CLIENTES =====
            // ExposedDropdownMenuBox: componente Material 3 para dropdown
            ExposedDropdownMenuBox(
                expanded = expandedCliente,
                onExpandedChange = { expandedCliente = !expandedCliente }
            ) {
                OutlinedTextField(
                    // Mostra o nome do cliente selecionado ou texto padrão
                    value = clientes.find { it.id == clienteSelecionado }?.nome ?: "Selecione um cliente",
                    onValueChange = {},  // readOnly, não permite digitar
                    readOnly = true,
                    label = { Text("Cliente") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedCliente) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()  // Ancora o menu ao campo de texto
                )
                // Menu que abre ao clicar no campo
                ExposedDropdownMenu(
                    expanded = expandedCliente,
                    onDismissRequest = { expandedCliente = false }
                ) {
                    // Itera sobre todos os clientes criando itens do menu
                    clientes.forEach { cliente ->
                        DropdownMenuItem(
                            text = { Text(cliente.nome) },
                            onClick = {
                                clienteSelecionado = cliente.id
                                expandedCliente = false
                            }
                        )
                    }
                }
            }

            // ===== DROPDOWN DE PRODUTOS =====
            ExposedDropdownMenuBox(
                expanded = expandedProduto,
                onExpandedChange = { expandedProduto = !expandedProduto }
            ) {
                OutlinedTextField(
                    value = produtos.find { it.id == produtoSelecionado }?.nome ?: "Selecione um produto",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Produto") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedProduto) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor()
                )
                ExposedDropdownMenu(
                    expanded = expandedProduto,
                    onDismissRequest = { expandedProduto = false }
                ) {
                    produtos.forEach { produto ->
                        DropdownMenuItem(
                            // Mostra nome e valor do produto
                            text = { Text("${produto.nome} - R$ %.2f".format(produto.valor)) },
                            onClick = {
                                produtoSelecionado = produto.id
                                expandedProduto = false
                            }
                        )
                    }
                }
            }

            // Campo Quantidade
            OutlinedTextField(
                value = quantidade,
                onValueChange = { quantidade = it },
                label = { Text("Quantidade") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            // ===== BOTÃO DATEPICKER =====
            // OutlinedButton: botão com contorno (menos destaque que Button sólido)
            OutlinedButton(
                onClick = { datePickerDialog.show() },  // show() exibe o diálogo nativo
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (dataPedido.isEmpty()) "Selecionar Data" else "Data: $dataPedido")
            }

            // ===== BOTÃO TIMEPICKER =====
            OutlinedButton(
                onClick = { timePickerDialog.show() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (horaPedido.isEmpty()) "Selecionar Hora" else "Hora: $horaPedido")
            }

            Spacer(modifier = Modifier.weight(1f))

            // Botão Salvar (desabilitado se não selecionou cliente e produto)
            Button(
                onClick = {
                    // Busca o produto selecionado para calcular o valor total
                    val produto = produtos.find { it.id == produtoSelecionado }
                    val qtd = quantidade.toIntOrNull() ?: 0
                    val valorTotal = (produto?.valor ?: 0.0) * qtd

                    val pedido = Pedido(
                        id = if (pedidoId > 0) pedidoId else 0,
                        clienteId = clienteSelecionado ?: 0,
                        produtoId = produtoSelecionado ?: 0,
                        quantidade = qtd,
                        dataPedido = dataPedido,
                        horaPedido = horaPedido,
                        valorTotal = valorTotal
                    )
                    viewModel.salvar(pedido)
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = clienteSelecionado != null && produtoSelecionado != null
            ) {
                Text("Salvar")
            }
        }
    }
}