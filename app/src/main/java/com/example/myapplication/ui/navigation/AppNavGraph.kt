package com.example.myapplication.ui.navigation

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.data.local.database.AppDatabase
import com.example.myapplication.data.repository.*
import com.example.myapplication.data.session.SessionManager
import com.example.myapplication.data.session.SessionStorage
import com.example.myapplication.domain.PerfilUsuario
import com.example.myapplication.ui.screen.*
import com.example.myapplication.ui.viewmodel.*

/* =========================================================
   🔐 EXTENSÃO DE ROTA PROTEGIDA
   ========================================================= */
fun NavGraphBuilder.protectedComposable(
    route: String,
    navController: NavHostController,
    perfisPermitidos: List<PerfilUsuario>,
    arguments: List<NamedNavArgument> = emptyList(),
    content: @Composable (NavBackStackEntry) -> Unit
) {
    composable(route, arguments) { backStackEntry ->

        val context = LocalContext.current
        val sessionManager = remember {
            SessionManager(SessionStorage(context))
        }

        var autorizado by remember { mutableStateOf<Boolean?>(null) }

        LaunchedEffect(Unit) {
            if (!sessionManager.usuarioLogado()) {
                sessionManager.limparSessao()
                navController.navigate(Routes.LOGIN) {
                    popUpTo(0) { inclusive = true }
                }
                autorizado = false
                return@LaunchedEffect
            }

            autorizado = sessionManager.obterPerfil() in perfisPermitidos

            if (autorizado == false) {
                navController.navigate(Routes.MENU) {
                    popUpTo(0) { inclusive = true }
                }
            }
        }

        if (autorizado == true) {
            content(backStackEntry)
        }
    }
}

/* =========================================================
   🧭 NAVGRAPH PRINCIPAL
   ========================================================= */
@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController(),
    clienteViewModel: ClienteViewModel
) {
    val context = LocalContext.current
    val sessionManager = remember { SessionManager(SessionStorage(context)) }

    var startDestination by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        startDestination =
            if (sessionManager.usuarioLogado()) Routes.MENU else Routes.LOGIN
    }

    if (startDestination == null) return

    val db = remember { AppDatabase.getDatabase(context) }

    /* =========================
       📦 REPOSITÓRIOS
       ========================= */
    val usuarioRepository = remember { UsuarioRepository(db.usuarioDao()) }
    val auditoriaSegurancaRepository =
        remember { AuditoriaSegurancaRepository(db.auditoriaSegurancaDao()) }
    val auditoriaAutenticacaoRepository =
        remember { AuditoriaAutenticacaoRepository(db.auditoriaAutenticacaoDao()) }
    val auditoriaInstrutorRepository =
        remember { AuditoriaInstrutorRepository(db.auditoriaInstrutorDao()) }

    val cpfEmailValidator = remember {
        CpfEmailValidatorRepository(
            clienteDao = db.clienteDao(),
            instrutorDao = db.instrutorDao(),
            usuarioDao = db.usuarioDao()
        )
    }

    NavHost(
        navController = navController,
        startDestination = startDestination!!
    ) {

        /* =========================
           🔑 LOGIN
           ========================= */
        composable(Routes.LOGIN) {
            val usuarioViewModel: UsuarioViewModel = viewModel(
                factory = UsuarioViewModelFactory(usuarioRepository)
            )

            LoginScreen(
                usuarioViewModel = usuarioViewModel,
                auditoriaRepository = auditoriaAutenticacaoRepository,
                onLoginSuccess = {
                    navController.navigate(Routes.MENU) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                },
                onCriarConta = {
                    navController.navigate(Routes.USUARIO_FORM)
                }
            )
        }

        /* =========================
           👤 USUÁRIO (CRIAR)
           ========================= */
        composable(Routes.USUARIO_FORM) {
            val usuarioViewModel: UsuarioViewModel = viewModel(
                factory = UsuarioViewModelFactory(usuarioRepository)
            )

            UsuarioFormScreen(
                viewModel = usuarioViewModel,
                onUsuarioCriado = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                onVoltar = { navController.popBackStack() }
            )
        }

        /* =========================
           🏠 MENU
           ========================= */
        protectedComposable(
            route = Routes.MENU,
            navController = navController,
            perfisPermitidos = PerfilUsuario.values().toList()
        ) {
            val auditoriaViewModel: AuditoriaSegurancaViewModel = viewModel(
                factory = AuditoriaSegurancaViewModelFactory(auditoriaSegurancaRepository)
            )

            MenuScreen(
                navController = navController,
                sessionManager = sessionManager,
                auditoriaSegurancaViewModel = auditoriaViewModel,
                auditoriaAutenticacaoRepository = auditoriaAutenticacaoRepository
            )
        }

        /* =========================
           👥 CLIENTES (LISTA)
           ========================= */
        protectedComposable(
            route = Routes.CLIENTES,
            navController = navController,
            perfisPermitidos = listOf(PerfilUsuario.ADMIN, PerfilUsuario.INSTRUTOR)
        ) {
            ClientesScreen(
                navController = navController,
                viewModel = clienteViewModel
            )
        }

        /* =========================
           ➕ CADASTRAR CLIENTE
           ========================= */
        protectedComposable(
            route = Routes.CADASTRO_CLIENTE,
            navController = navController,
            perfisPermitidos = listOf(PerfilUsuario.ADMIN, PerfilUsuario.INSTRUTOR)
        ) {
            CadastroClienteScreen(
                viewModel = clienteViewModel,
                onVoltar = { navController.popBackStack() }
            )
        }

        /* =========================
           ✏️ EDITAR CLIENTE
           ========================= */
        protectedComposable(
            route = Routes.EDITAR_CLIENTE,
            navController = navController,
            perfisPermitidos = listOf(PerfilUsuario.ADMIN, PerfilUsuario.INSTRUTOR),
            arguments = listOf(
                navArgument("clienteId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val clienteId = backStackEntry.arguments!!.getLong("clienteId")

            EditarClienteScreen(
                clienteId = clienteId,
                viewModel = clienteViewModel,
                navController = navController
            )

        }

        /* =========================
           🧑‍🏫 INSTRUTORES
           ========================= */
        protectedComposable(
            route = Routes.INSTRUTORES,
            navController = navController,
            perfisPermitidos = listOf(PerfilUsuario.ADMIN)
        ) {
            val instrutorViewModel: InstrutorViewModel = viewModel(
                factory = InstrutorViewModelFactory(
                    repository = InstrutorRepository(db.instrutorDao()),
                    auditoriaRepository = auditoriaInstrutorRepository,
                    cpfEmailValidator = cpfEmailValidator
                )
            )

            InstrutoresScreen(
                navController = navController,
                viewModel = instrutorViewModel
            )
        }
    }
}
