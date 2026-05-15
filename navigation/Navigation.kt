package com.example.paypalapp.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Home : Screen("home")
    object Cartera : Screen("cartera")
    object DetalleMovimiento : Screen("detalle/{movimientoId}") {
        fun createRoute(id: Int) = "detalle/$id"
    }
    object Transferir : Screen("transferir")
    object TransferirBanco : Screen("transferir_banco")
    object CambioDivisas : Screen("cambio_divisas")
    object RecargarCuenta : Screen("recargar_cuenta")
    object PagarServicios : Screen("pagar_servicios")
    object RecargaCelular : Screen("recarga_celular")
    object TiendasAsociadas : Screen("tiendas_asociadas")
    object SolicitarPago : Screen("solicitar_pago")
    object Notificaciones : Screen("notificaciones")
    object Ajustes : Screen("ajustes")
    object OlvideContrasena : Screen("olvide_contrasena")
    object AgregarTarjeta : Screen("agregar_tarjeta")
    object TodosMovimientos : Screen("todos_movimientos")
    object Enviar : Screen("enviar")
}
