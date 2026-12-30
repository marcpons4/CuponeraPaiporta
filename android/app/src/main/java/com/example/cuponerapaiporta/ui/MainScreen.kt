package com.example.cuponerapaiporta.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.cuponerapaiporta.ui.components.BarraInferior
import com.example.cuponerapaiporta.ui.components.BarraSuperior
import com.example.cuponerapaiporta.ui.navigation.AppNavigation
import com.example.cuponerapaiporta.ui.navigation.Screen

@Composable
fun MainScreen(){
    //controlador de navegación
    val navController = rememberNavController()

    //observamos la pantalla actual
    val backStackEntry by navController.currentBackStackEntryAsState()

    //obtenemos su ruta
    val rutaActual = backStackEntry?.destination?.route

    Scaffold(
        topBar = {
            BarraSuperior (
                onSearchClick = {
                    navController.navigate(Screen.Cupones.route)
                },
                onProfileClick = {
                    navController.navigate(Screen.Perfil.route)
                }
            )
        },
        bottomBar = {
            BarraInferior(
                rutaActual = rutaActual,
                onHomeClick = {
                    navController.navigate(Screen.Home.route)
                },
                onComerciosClick = {
                    navController.navigate(Screen.Comercios.route)
                },
                onCuponesClick = {
                    navController.navigate(Screen.Cupones.route)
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