package com.example.myapplication.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.myapplication.data.local.entity.TipoProcessoCNH
import com.example.myapplication.ui.screen.EscolhaInstrutorScreen
import com.example.myapplication.ui.screen.HistoricoClienteScreen
import com.example.myapplication.ui.viewmodel.ProcessoCNHViewModel

/**
 * TIPO: Navigation Graph
 * FINALIDADE: Controlar a navegação principal do app
 */
@Composable
fun AppNavGraph(
    navController: NavHostController,
    viewModel: ProcessoCNHViewModel
) {

    NavHost(
        navController = navController,
        startDestination = Routes.EscolhaInstrutor.route
    ) {

        /* ======================================================
           ESCOLHA DO INSTRUTOR
           ====================================================== */
        composable(
            route = Routes.EscolhaInstrutor.route,
            arguments = listOf(
                navArgument("clienteId") { type = NavType.LongType },
                navArgument("tipoProcesso") { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val clienteId =
                backStackEntry.arguments?.getLong("clienteId")
                    ?: return@composable

            val tipoProcesso =
                backStackEntry.arguments
                    ?.getString("tipoProcesso")
                    ?.let { TipoProcessoCNH.valueOf(it) }
                    ?: return@composable

            val instrutores by viewModel
                .listarInstrutoresAtivos()
                .collectAsState(initial = emptyList())

            EscolhaInstrutorScreen(
                clienteId = clienteId,
                instrutores = instrutores,
                tipoProcesso = tipoProcesso,
                viewModel = viewModel,
                onConfirmar = {
                    navController.navigate(
                        Routes.HistoricoCliente.criarRota(clienteId)
                    ) {
                        popUpTo(Routes.EscolhaInstrutor.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        /* ======================================================
           HISTÓRICO DO CLIENTE
           ====================================================== */
        composable(
            route = Routes.HistoricoCliente.route,
            arguments = listOf(
                navArgument("clienteId") { type = NavType.LongType }
            )
        ) { backStackEntry ->

            val clienteId =
                backStackEntry.arguments?.getLong("clienteId")
                    ?: return@composable

            HistoricoClienteScreen(
                clienteId = clienteId,
                viewModel = viewModel
            )
        }
    }
}
