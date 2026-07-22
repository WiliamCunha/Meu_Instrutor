package com.example.myapplication.ui

import ClienteViewModelFactory
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.data.local.database.AppDatabase
import com.example.myapplication.data.repository.*
import com.example.myapplication.ui.navigation.AppNavGraph
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.viewmodel.*

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.getDatabase(this)

        /* =========================
           📦 REPOSITÓRIOS
           ========================= */

        val clienteRepository =
            ClienteRepository(database.clienteDao())

        val auditoriaClienteRepository =
            AuditoriaClienteRepository(
                dao = database.auditoriaClienteDao()
            )

        val auditoriaProcessoRepository =
            AuditoriaProcessoRepository(
                database.auditoriaProcessoCNHDao()
            )

        val configuracaoSessaoRepository =
            ConfiguracaoSessaoRepository(
                dao = database.configuracaoSessaoDao()
            )

        val processoCNHRepository =
            ProcessoCNHRepository(
                database.processoCNHDao()
            )

        // 🔐 Validador GLOBAL de CPF e E-mail
        val cpfEmailValidatorRepository =
            CpfEmailValidatorRepository(
                clienteDao = database.clienteDao(),
                instrutorDao = database.instrutorDao(),
                usuarioDao = database.usuarioDao()
            )

        /* =========================
           🧠 VIEWMODELS
           ========================= */

        val clienteViewModel: ClienteViewModel =
            ViewModelProvider(
                this,
                ClienteViewModelFactory(
                    clienteRepository = clienteRepository,
                    auditoriaRepository = auditoriaClienteRepository,
                    processoCNHRepository = processoCNHRepository,
                    cpfEmailValidator = cpfEmailValidatorRepository
                )
            )[ClienteViewModel::class.java]

        /*
        val auditoriaSegurancaViewModel =
            ViewModelProvider(
                this,
                AuditoriaSegurancaViewModelFactory(
                    auditoriaProcessoRepository
                )
            )[AuditoriaSegurancaViewModel::class.java]

        val configuracaoSessaoViewModel =
            ViewModelProvider(
                this,
                ConfiguracaoSessaoViewModelFactory(
                    configuracaoSessaoRepository
                )
            )[ConfiguracaoSessaoViewModel::class.java]
        */

        /* =========================
           🎨 UI
           ========================= */
        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()

                AppNavGraph(
                    navController = navController,
                    clienteViewModel = clienteViewModel
                    // auditoriaSegurancaViewModel = auditoriaSegurancaViewModel,
                    // configuracaoSessaoViewModel = configuracaoSessaoViewModel
                )
            }
        }
    }
}
