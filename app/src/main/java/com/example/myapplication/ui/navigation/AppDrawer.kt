package com.example.myapplication.ui.navigation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun AppDrawer(
    navController: NavHostController,
    closeDrawer: () -> Unit
) {
    ModalDrawerSheet {

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Menu",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(16.dp)
        )

        Divider()

        DrawerItem("Home") {
            navController.navigate(Routes.HOME)
            closeDrawer()
        }

        DrawerItem("Clientes") {
            navController.navigate(Routes.CLIENTES)
            closeDrawer()
        }

        DrawerItem("Usuários") {
            navController.navigate(Routes.USUARIOS)
            closeDrawer()
        }

        DrawerItem("Instrutores") {
            navController.navigate(Routes.CADASTRO_INSTRUTOR)
            closeDrawer()
        }
    }
}

@Composable
private fun DrawerItem(
    text: String,
    onClick: () -> Unit
) {
    Text(
        text = text,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        style = MaterialTheme.typography.bodyLarge
    )
}
/**
 * Evita empilhar a mesma tela várias vezes no backstack
 */
private fun navegar(
    navController: NavHostController,
    rota: String
) {
    navController.navigate(rota) {
        launchSingleTop = true
        restoreState = true
        popUpTo(Routes.HOME) {
            saveState = true
        }
    }
}