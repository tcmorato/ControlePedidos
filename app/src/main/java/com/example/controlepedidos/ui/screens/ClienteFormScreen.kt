package com.example.controlepedidos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.controlepedidos.data.entity.Cliente
import com.example.controlepedidos.ui.viewmodel.ClienteViewModel

@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun ClienteFormScreen(
    viewModel: ClienteViewModel,
    clienteId: Long,
    onNavigateBack: () -> Unit
) {
    // Estados dos campos do formulário
    var nome by remember { mutableStateOf("") }
    var telefone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var cidade by remember { mutableStateOf("") }

    val clienteAtual by viewModel.clienteAtual.collectAsState()
    val mensagem by viewModel.mensagem.collectAsState()

    // Se estiver editando (id > 0), busca o cliente
    LaunchedEffect(clienteId) {
        if (clienteId > 0) {
            viewModel.buscarPorId(clienteId)
        }
    }

    // Preenche os campos quando o cliente é carregado
    LaunchedEffect(clienteAtual) {
        clienteAtual?.let {
            nome = it.nome
            telefone = it.telefone
            email = it.email
            cidade = it.cidade
        }
    }

    LaunchedEffect(mensagem) {
        if (mensagem != null) {
            onNavigateBack()
            viewModel.limparMensagem()
            viewModel.limparClienteAtual()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (clienteId > 0) "Editar Cliente" else "Novo Cliente") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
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
            OutlinedTextField(
                value = nome,
                onValueChange = { nome = it },
                label = { Text("Nome") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = telefone,
                onValueChange = { telefone = it },
                label = { Text("Telefone") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("E-mail") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = cidade,
                onValueChange = { cidade = it },
                label = { Text("Cidade") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    val cliente = Cliente(
                        id = if (clienteId > 0) clienteId else 0,
                        nome = nome,
                        telefone = telefone,
                        email = email,
                        cidade = cidade
                    )
                    viewModel.salvar(cliente)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Salvar")
            }
        }
    }
}