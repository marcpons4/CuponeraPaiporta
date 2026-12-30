package com.example.cuponerapaiporta.ui.navigation

sealed class Screen(val route: String) {

    // Pantallas principales
    data object Home : Screen("home")
    data object Comercios : Screen("comercios")
    data object Cupones : Screen("cupones")
    data object Guardados : Screen("guardados")
    data object Perfil : Screen("perfil")

    // Pantallas secundarias
    data object DetalleCupon : Screen("detalle_cupon/{cuponId}") {
        fun createRoute(cuponId: Long): String {
            return "detalle_cupon/$cuponId"
        }
    }

    data object CanjearCupon : Screen("canjear_cupon/{cuponId}") {
        fun createRoute(cuponId: Long): String {
            return "canjear_cupon/$cuponId"
        }
    }

    data object Notificaciones : Screen("notificaciones")
    data object Busqueda : Screen("busqueda")

    // Autenticación
    data object Login : Screen("login")
    data object Registro : Screen("registro")
}