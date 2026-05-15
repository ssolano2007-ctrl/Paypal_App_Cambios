package com.example.paypalapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.paypalapp.ui.screens.*
import com.example.paypalapp.viewmodel.MainViewModel

@Composable
fun AppNavGraph(navController: NavHostController, viewModel: MainViewModel) {

    NavHost(navController = navController, startDestination = Screen.Login.route) {
        composable(Screen.Login.route) {
            LoginScreen(onLoginSuccess = {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Login.route) { inclusive = true }
                }
            }, navController = navController)
        }
        composable(Screen.Home.route) {
            HomeScreen(viewModel = viewModel, navController = navController)
        }
        composable(Screen.Cartera.route) {
            CarteraScreen(viewModel = viewModel, navController = navController)
        }
        composable(
            route = Screen.DetalleMovimiento.route,
            arguments = listOf(navArgument("movimientoId") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("movimientoId") ?: 0
            DetalleMovimientoScreen(movimientoId = id, viewModel = viewModel, navController = navController)
        }
        composable(Screen.Transferir.route) {
            TransferirScreen(navController = navController)
        }
        composable(Screen.TransferirBanco.route) {
            TransferirBancoScreen(navController = navController)
        }
        composable(Screen.CambioDivisas.route) {
            CambioDivisasScreen(navController = navController)
        }
        composable(Screen.RecargarCuenta.route) {
            RecargarCuentaScreen(navController = navController)
        }
        composable(Screen.PagarServicios.route) {
            PagarServiciosScreen(navController = navController)
        }
        composable(Screen.RecargaCelular.route) {
            RecargaCelularScreen(navController = navController)
        }
        composable(Screen.TiendasAsociadas.route) {
            TiendasAsociadasScreen(navController = navController)
        }
        composable(Screen.SolicitarPago.route) {
            SolicitarPagoScreen(navController = navController)
        }
        composable(Screen.Notificaciones.route) {
            NotificacionesScreen(navController = navController)
        }
        composable(Screen.Ajustes.route) {
            AjustesScreen(navController = navController, viewModel = viewModel)
        }
        composable(Screen.OlvideContrasena.route) {
            OlvideContrasenaScreen(navController = navController)
        }
        composable(Screen.AgregarTarjeta.route) {
            AgregarTarjetaScreen(navController = navController, viewModel = viewModel)
        }
        composable(Screen.TodosMovimientos.route) {
            TodosMovimientosScreen(navController = navController, viewModel = viewModel)
        }
        composable(Screen.Enviar.route) {
            TransferirScreen(navController = navController)
        }
    }
}
