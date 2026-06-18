package com.example.controlepedidos.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Home : Screen("home")

    // Telas de Clientes
    object Clientes : Screen("clientes")
    object ClienteForm : Screen("cliente_form/{clienteId}") {
        // Função para criar a rota com argumento
        fun createRoute(clienteId: Long = -1) = "cliente_form/$clienteId"
    }

    // Telas de Produtos
    object Produtos : Screen("produtos")
    object ProdutoForm : Screen("produto_form/{produtoId}") {
        fun createRoute(produtoId: Long = -1) = "produto_form/$produtoId"
    }

    // Telas de Pedidos
    object Pedidos : Screen("pedidos")
    object PedidoForm : Screen("pedido_form/{pedidoId}") {
        fun createRoute(pedidoId: Long = -1) = "pedido_form/$pedidoId"
    }

    object Configuracoes : Screen("configuracoes")
}