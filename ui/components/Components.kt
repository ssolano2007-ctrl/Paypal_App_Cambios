package com.example.paypalapp.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.paypalapp.navigation.Screen
import com.example.paypalapp.ui.theme.*

// Barra de navegación inferior
@Composable
fun BottomNavBar(navController: NavController) {
    val navBackStack by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStack?.destination?.route
    var mostrarMenuMas by remember { mutableStateOf(false) }

    // Diálogo menú "Más"
    if (mostrarMenuMas) {
        Dialog(onDismissRequest = { mostrarMenuMas = false }) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = BlancoCalido),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Text("Más opciones", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextoPrincipal)
                    Spacer(modifier = Modifier.height(16.dp))
                    listOf(
                        Triple(Icons.Outlined.Notifications, "Notificaciones", Screen.Notificaciones.route),
                        Triple(Icons.Outlined.Settings, "Ajustes", Screen.Ajustes.route),
                        Triple(Icons.Outlined.Receipt, "Pagar servicios", Screen.PagarServicios.route),
                        Triple(Icons.Outlined.PhoneAndroid, "Recarga celular", Screen.RecargaCelular.route),
                        Triple(Icons.Outlined.Store, "Tiendas asociadas", Screen.TiendasAsociadas.route),
                        Triple(Icons.Outlined.RequestPage, "Solicitar pago", Screen.SolicitarPago.route),
                    ).forEach { (icon, label, route) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable {
                                    mostrarMenuMas = false
                                    navController.navigate(route)
                                }
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(icon, null, tint = CafeMedio, modifier = Modifier.size(22.dp))
                            Spacer(modifier = Modifier.width(12.dp))
                            Text(label, fontSize = 15.sp, color = TextoPrincipal)
                        }
                        HorizontalDivider(color = BordeCard.copy(alpha = 0.5f))
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    TextButton(
                        onClick = { mostrarMenuMas = false },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Cerrar", color = CafeMedio)
                    }
                }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(16.dp, RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
            .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
            .background(CafeOscuro)
            .padding(vertical = 12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavItem(
                icon = Icons.Outlined.Home,
                label = "Inicio",
                selected = currentRoute == Screen.Home.route,
                onClick = {
                    if (currentRoute != Screen.Home.route) {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Home.route) { inclusive = true }
                        }
                    }
                }
            )
            NavItem(
                icon = Icons.Outlined.AccountBalanceWallet,
                label = "Cartera",
                selected = currentRoute == Screen.Cartera.route,
                onClick = {
                    if (currentRoute != Screen.Cartera.route) {
                        navController.navigate(Screen.Cartera.route)
                    }
                }
            )
            // BOTÓN FUNCIONAL: navega a transferir
            NavItem(
                icon = Icons.Outlined.Send,
                label = "Enviar",
                selected = currentRoute == Screen.Transferir.route,
                onClick = { navController.navigate(Screen.Transferir.route) }
            )
            // BOTÓN FUNCIONAL: abre menú con más opciones
            NavItem(
                icon = Icons.Outlined.MoreHoriz,
                label = "Más",
                selected = false,
                onClick = { mostrarMenuMas = true }
            )
        }
    }
}

@Composable
private fun NavItem(icon: ImageVector, label: String, selected: Boolean, onClick: () -> Unit) {
    val color = if (selected) BlancoCalido else Color.White.copy(alpha = 0.6f)
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 4.dp)
    ) {
        Icon(imageVector = icon, contentDescription = label, tint = color, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.height(2.dp))
        Text(text = label, fontSize = 11.sp, color = color, fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal)
    }
}

// Tarjeta de movimiento
@Composable
fun MovimientoCard(
    titulo: String,
    fecha: String,
    monto: Double,
    esIngreso: Boolean,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = BlancoCalido),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (esIngreso) VerdeIngreso else CafeMedio),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (esIngreso) Icons.Default.ArrowDownward else Icons.Default.MusicNote,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = titulo, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = TextoPrincipal)
                Text(text = fecha, fontSize = 12.sp, color = TextoSecundario)
            }
            Text(
                text = "${if (esIngreso) "+" else "-"}COP${"${"%.0f".format(Math.abs(monto))}".replace(Regex("(\\d)(?=(\\d{3})+(?!\\d))"), "$1.")}",
                fontWeight = FontWeight.Bold,
                fontSize = 13.sp,
                color = if (esIngreso) VerdeIngreso else RojoEgreso
            )
        }
    }
}

// Icono de servicio
@Composable
fun ServicioItem(icon: ImageVector, label: String, onClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(80.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .padding(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(BeigeCard)
                .border(1.dp, BordeCard, RoundedCornerShape(16.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = icon, contentDescription = label, tint = CafeMedio, modifier = Modifier.size(24.dp))
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(text = label, fontSize = 11.sp, color = TextoPrincipal, textAlign = TextAlign.Center, lineHeight = 14.sp)
    }
}

// Pantalla base con barra inferior
@Composable
fun ScaffoldBase(navController: NavController, content: @Composable (PaddingValues) -> Unit) {
    Scaffold(
        bottomBar = { BottomNavBar(navController) },
        containerColor = BeigeBackground
    ) { padding ->
        content(padding)
    }
}
