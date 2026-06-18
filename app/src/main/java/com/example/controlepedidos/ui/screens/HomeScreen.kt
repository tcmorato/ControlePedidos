package com.example.controlepedidos.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToClientes: () -> Unit,
    onNavigateToProdutos: () -> Unit,
    onNavigateToPedidos: () -> Unit,
    onNavigateToConfiguracoes: () -> Unit,
    onLogout: () -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Menu Principal") },
                actions = {
                    IconButton(onClick = onLogout) {
                        Icon(Icons.Default.ExitToApp, contentDescription = "Sair")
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
            Text(
                text = "Bem-vindo ao Sistema",
                style = MaterialTheme.typography.headlineSmall
            )

            //clientes
            MenuCard(
                titulo = "Clientes",
                descricao = "Gerenciar cadastro de clientes",
                icone = Icons.Default.AccountCircle,
                onClick = onNavigateToClientes
            )

            //produtos
            MenuCard(
                titulo = "Produtos",
                descricao = "Gerenciar cadastro de produtos",
                icone = Icons.Default.List,
                onClick = onNavigateToProdutos
            )

            //pedidos
            MenuCard(
                titulo = "Pedidos",
                descricao = "Gerenciar pedidos",
                icone = Icons.Default.ShoppingCart,
                onClick = onNavigateToPedidos
            )

            //configuracoes
            MenuCard(
                titulo = "Configurações",
                descricao = "Preferências do sistema",
                icone = Icons.Default.Settings,
                onClick = onNavigateToConfiguracoes
            )
        }
    }
}

@Composable
private fun MenuCard(
    titulo: String,
    descricao: String,
    icone: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icone,
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = titulo, style = MaterialTheme.typography.titleMedium)
                Text(text = descricao, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}