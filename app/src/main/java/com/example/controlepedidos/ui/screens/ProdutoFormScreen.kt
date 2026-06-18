package com.example.controlepedidos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.controlepedidos.data.entity.Produto
import com.example.controlepedidos.ui.viewmodel.ProdutoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProdutoFormScreen(
    viewModel: ProdutoViewModel,
    produtoId: Long,
    onNavigateBack: () -> Unit
) {
    // Estados dos campos do formulário (controlados pelo Compose)
    var nome by remember { mutableStateOf("") }
    var descricao by remember { mutableStateOf("") }
    var valor by remember { mutableStateOf("") }
    var quantidade by remember { mutableStateOf("") }

    // Observa o produto atual do ViewModel (para edição)
    val produtoAtual by viewModel.produtoAtual.collectAsState()
    val mensagem by viewModel.mensagem.collectAsState()

    // Efeito: quando a tela abre com ID > 0, busca o produto no banco
    LaunchedEffect(produtoId) {
        if (produtoId > 0) {
            viewModel.buscarPorId(produtoId)
        }
    }

    // Efeito: quando o produto é carregado, preenche os campos
    LaunchedEffect(produtoAtual) {
        produtoAtual?.let {
            nome = it.nome
            descricao = it.descricao
            valor = it.valor.toString()
            quantidade = it.quantidadeEstoque.toString()
        }
    }

    // Efeito: quando salvar com sucesso, volta para a listagem
    LaunchedEffect(mensagem) {
        if (mensagem != null) {
            onNavigateBack()
            viewModel.limparMensagem()
            viewModel.limparProdutoAtual()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (produtoId > 0) "Editar Produto" else "Novo Produto") },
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
            // Campo Nome do Produto
            OutlinedTextField(
                value = nome,
                onValueChange = { nome = it },
                label = { Text("Nome do Produto") },
                modifier = Modifier.fillMaxWidth()
            )

            // Campo Descrição
            OutlinedTextField(
                value = descricao,
                onValueChange = { descricao = it },
                label = { Text("Descrição") },
                modifier = Modifier.fillMaxWidth()
            )

            // Campo Valor (teclado numérico decimal)
            OutlinedTextField(
                value = valor,
                onValueChange = { valor = it },
                label = { Text("Valor (R$)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth()
            )

            // Campo Quantidade em Estoque (teclado numérico)
            OutlinedTextField(
                value = quantidade,
                onValueChange = { quantidade = it },
                label = { Text("Quantidade em Estoque") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            // Spacer com weight=1f: empurra o botão para o final da tela
            Spacer(modifier = Modifier.weight(1f))

            // Botão Salvar
            Button(
                onClick = {
                    val produto = Produto(
                        id = if (produtoId > 0) produtoId else 0,
                        nome = nome,
                        descricao = descricao,
                        valor = valor.toDoubleOrNull() ?: 0.0,  // Converte String para Double
                        quantidadeEstoque = quantidade.toIntOrNull() ?: 0  // Converte String para Int
                    )
                    viewModel.salvar(produto)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Salvar")
            }
        }
    }
}