package com.example.controlepedidos.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.controlepedidos.ControlePedidosApplication
import com.example.controlepedidos.ui.screens.*
import com.example.controlepedidos.ui.viewmodel.*

@Composable
fun SetupNavGraph(
    navController: NavHostController,
    isLoggedIn: Boolean
) {
    // Obtém a Application para acessar os repositórios
    val application = LocalContext.current.applicationContext as ControlePedidosApplication

    NavHost(
        navController = navController,
        startDestination = if (isLoggedIn) Screen.Home.route else Screen.Login.route
    ) {
        // TELA DE LOGIN
        composable(route = Screen.Login.route) {
            val viewModel: LoginViewModel = viewModel(
                factory = LoginViewModelFactory(
                    application.usuarioRepository,
                    application.preferenciasDataStore
                )
            )
            LoginScreen(
                viewModel = viewModel,
                onLoginSuccess = {
                    // Navega para Home e remove Login da pilha (não volta com botão voltar)
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        // TELA PRINCIPAL
        composable(route = Screen.Home.route) {
            HomeScreen(
                onNavigateToClientes = { navController.navigate(Screen.Clientes.route) },
                onNavigateToProdutos = { navController.navigate(Screen.Produtos.route) },
                onNavigateToPedidos = { navController.navigate(Screen.Pedidos.route) },
                onNavigateToConfiguracoes = { navController.navigate(Screen.Configuracoes.route) },
                onLogout = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }

        // TELA DE CLIENTES (LISTAGEM)
        composable(route = Screen.Clientes.route) {
            val viewModel: ClienteViewModel = viewModel(
                factory = ClienteViewModelFactory(application.clienteRepository)
            )
            ClientesScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onAddCliente = { navController.navigate(Screen.ClienteForm.createRoute()) },
                onEditCliente = { id -> navController.navigate(Screen.ClienteForm.createRoute(id)) }
            )
        }

        // TELA DE FORMULÁRIO DE CLIENTE (ADD/EDIT)
        composable(
            route = Screen.ClienteForm.route,
            arguments = listOf(
                navArgument("clienteId") {
                    type = NavType.LongType
                    defaultValue = -1L
                }
            )
        ) { backStackEntry ->
            val clienteId = backStackEntry.arguments?.getLong("clienteId") ?: -1
            val viewModel: ClienteViewModel = viewModel(
                factory = ClienteViewModelFactory(application.clienteRepository)
            )
            ClienteFormScreen(
                viewModel = viewModel,
                clienteId = clienteId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // TELA DE PRODUTOS (LISTAGEM)
        composable(route = Screen.Produtos.route) {
            val viewModel: ProdutoViewModel = viewModel(
                factory = ProdutoViewModelFactory(application.produtoRepository)
            )
            ProdutosScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onAddProduto = { navController.navigate(Screen.ProdutoForm.createRoute()) },
                onEditProduto = { id -> navController.navigate(Screen.ProdutoForm.createRoute(id)) }
            )
        }

        // TELA DE FORMULÁRIO DE PRODUTO
        composable(
            route = Screen.ProdutoForm.route,
            arguments = listOf(navArgument("produtoId") {
                type = NavType.LongType; defaultValue = -1L
            })
        ) { backStackEntry ->
            val produtoId = backStackEntry.arguments?.getLong("produtoId") ?: -1
            val viewModel: ProdutoViewModel = viewModel(
                factory = ProdutoViewModelFactory(application.produtoRepository)
            )
            ProdutoFormScreen(
                viewModel = viewModel,
                produtoId = produtoId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // TELA DE PEDIDOS (LISTAGEM)
        composable(route = Screen.Pedidos.route) {
            val viewModel: PedidoViewModel = viewModel(
                factory = PedidoViewModelFactory(
                    application.pedidoRepository,
                    application.clienteRepository,
                    application.produtoRepository
                )
            )
            PedidosScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() },
                onAddPedido = { navController.navigate(Screen.PedidoForm.createRoute()) },
                onEditPedido = { id -> navController.navigate(Screen.PedidoForm.createRoute(id)) }
            )
        }

        // TELA DE FORMULÁRIO DE PEDIDO
        composable(
            route = Screen.PedidoForm.route,
            arguments = listOf(navArgument("pedidoId") {
                type = NavType.LongType; defaultValue = -1L
            })
        ) { backStackEntry ->
            val pedidoId = backStackEntry.arguments?.getLong("pedidoId") ?: -1
            val viewModel: PedidoViewModel = viewModel(
                factory = PedidoViewModelFactory(
                    application.pedidoRepository,
                    application.clienteRepository,
                    application.produtoRepository
                )
            )
            PedidoFormScreen(
                viewModel = viewModel,
                pedidoId = pedidoId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // TELA DE CONFIGURAÇÕES
        composable(route = Screen.Configuracoes.route) {
            val viewModel: ConfiguracoesViewModel = viewModel(
                factory = ConfiguracoesViewModelFactory(application.preferenciasDataStore)
            )
            ConfiguracoesScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
