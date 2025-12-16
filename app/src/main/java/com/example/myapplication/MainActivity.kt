package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.myapplication.data.local.database.AppDatabase
import com.example.myapplication.data.local.database.SeedDatabase
import com.example.myapplication.data.repository.ProcessoCNHRepository
import com.example.myapplication.ui.screen.EscolhaInstrutorScreen
import com.example.myapplication.ui.theme.MyApplicationTheme
import com.example.myapplication.ui.viewmodel.ProcessoCNHViewModel
import com.example.myapplication.ui.navigation.AppNavGraph
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.rememberNavController

import com.example.myapplication.ui.viewmodel.ProcessoCNHViewModelFactory


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.getDatabase(applicationContext)

        val repository = ProcessoCNHRepository(
            instrutorDao = database.instrutorDao(),
            processoCNHDao = database.processoCNHDao()
        )

        val factory = ProcessoCNHViewModelFactory(repository)

        setContent {
            val navController = rememberNavController()
            val viewModel: ProcessoCNHViewModel =
                viewModel(factory = factory)

            AppNavGraph(
                navController = navController,
                viewModel = viewModel
            )
        }
    }
}

