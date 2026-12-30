package com.example.cuponerapaiporta.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.cuponerapaiporta.ui.screens.auth.LoginScreen
import com.example.cuponerapaiporta.ui.screens.auth.RegistroScreen
import com.example.cuponerapaiporta.ui.screens.busqueda.BusquedaScreen
import com.example.cuponerapaiporta.ui.screens.canje.CanjearCuponScreen
import com.example.cuponerapaiporta.ui.screens.comercios.ComerciosScreen
import com.example.cuponerapaiporta.ui.screens.cupones.CuponesScreen
import com.example.cuponerapaiporta.ui.screens.detalle.DetalleCuponScreen
import com.example.cuponerapaiporta.ui.screens.guardados.GuardadosScreen
import com.example.cuponerapaiporta.ui.screens.home.HomeScreen
import com.example.cuponerapaiporta.ui.screens.notificaciones.NotificacionesScreen
import com.example.cuponerapaiporta.ui.screens.perfil.PerfilScreen

@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier){
    NavHost(navController = navController, startDestination = Screen.Home.route, modifier){

        // -----------------------------------------
        // PANTALLAS PRINCIPALES
        // -----------------------------------------

        composable(Screen.Home.route) {
            HomeScreen(
                onComerciosClick = {
                    navController.navigate(Screen.Comercios.route)
                },
                onCuponesClick = {
                    navController.navigate(Screen.Cupones.route)
                }
            )
        }

        composable(Screen.Comercios.route) {
            ComerciosScreen()
        }

        composable(Screen.Cupones.route) {
            CuponesScreen()
        }

        composable(Screen.Guardados.route) {
            GuardadosScreen()
        }

        composable(Screen.Perfil.route) {
            PerfilScreen()
        }

        // -----------------------------------------
        // PANTALLAS SECUNDARIAS
        // -----------------------------------------

        composable(Screen.Busqueda.route) {
            BusquedaScreen()
        }

        composable(Screen.Notificaciones.route) {
            NotificacionesScreen()
        }

        // -----------------------------------------
        // DETALLE DE UN CUPÓN
        // -----------------------------------------

        composable(
            route = Screen.DetalleCupon.route,
            arguments = listOf(
                navArgument("cuponId") {
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->

            val cuponId = backStackEntry.arguments
                ?.getLong("cuponId") ?: 0L

            DetalleCuponScreen(
                cuponId = cuponId
            )
        }

        // -----------------------------------------
        // CANJEAR UN CUPÓN
        // -----------------------------------------

        composable(
            route = Screen.CanjearCupon.route,
            arguments = listOf(
                navArgument("cuponId") {
                    type = NavType.LongType
                }
            )
        ) { backStackEntry ->

            val cuponId = backStackEntry.arguments
                ?.getLong("cuponId") ?: 0L

            CanjearCuponScreen(
                cuponId = cuponId
            )
        }

        // -----------------------------------------
        // AUTENTICACIÓN
        // -----------------------------------------

        composable(Screen.Login.route) {
            LoginScreen()
        }

        composable(Screen.Registro.route) {
            RegistroScreen()
        }
    }
}