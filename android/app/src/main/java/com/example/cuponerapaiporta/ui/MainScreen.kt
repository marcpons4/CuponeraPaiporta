package com.example.cuponerapaiporta.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.cuponerapaiporta.ui.components.BarraInferior
import com.example.cuponerapaiporta.ui.components.BarraSuperior
import com.example.cuponerapaiporta.ui.navigation.AppNavigation
import com.example.cuponerapaiporta.ui.screens.Screen

@Composable
fun MainScreen(){
    @Composable
    fun MainScreen() {
        // Controlador de navegación
        val navController = rememberNavController()

        Scaffold(
            topBar = {
                BarraSuperior (
                    onSearchClick = {
                        navController.navigate(Screen.Cupones.route)
                    },
                    onMenuClick = {
                        navController.navigate(Screen.Perfil.route)
                    }
                )
            },
            bottomBar = {
                BarraInferior(
                    onHomeClick = {
                        navController.navigate(Screen.Home.route)
                    },
                    onCuponesClick = {
                        navController.navigate(Screen.Cupones.route)
                    },
                    onGuardadosClick = {
                        navController.navigate(Screen.Guardados.route)
                    },
                    onPerfilClick = {
                        navController.navigate(Screen.Perfil.route)
                    }
                )
            }
        ) { innerPadding ->

            AppNavigation(
                navController = navController,
                modifier = Modifier.padding(innerPadding)
            )
        }
    }
}