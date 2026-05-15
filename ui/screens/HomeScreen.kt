package com.example.paypalapp.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.paypalapp.navigation.Screen
import com.example.paypalapp.ui.components.MovimientoCard
import com.example.paypalapp.ui.components.ScaffoldBase
import com.example.paypalapp.ui.components.ServicioItem
import com.example.paypalapp.ui.theme.*
import com.example.paypalapp.viewmodel.MainViewModel

@Composable
fun HomeScreen(viewModel: MainViewModel, navController: NavController) {
    val saldoVisible by viewModel.saldoVisible.collectAsState()
    val monedaSeleccionada by viewModel.monedaSeleccionada.collectAsState()

    ScaffoldBase(navController = navController) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(BeigeBackground)
        ) {
            item { Spacer(modifier = Modifier.height(16.dp)) }

            // Header
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(CafeOscuro),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("D", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Bienvenido de vuelta", fontSize = 12.sp, color = TextoSecundario)
                        Text("Dana", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextoPrincipal)
                    }
                    // BOTÓN FUNCIONAL: navega a notificaciones
                    IconButton(onClick = { navController.navigate(Screen.Notificaciones.route) }) {
                        Icon(Icons.Outlined.Notifications, null, tint = TextoPrincipal)
                    }
                    // BOTÓN FUNCIONAL: navega a ajustes
                    IconButton(onClick = { navController.navigate(Screen.Ajustes.route) }) {
                        Icon(Icons.Outlined.Settings, null, tint = TextoPrincipal)
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }

            // Tarjeta de saldo
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .shadow(8.dp, RoundedCornerShape(24.dp))
                        .clip(RoundedCornerShape(24.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(Color(0xFF5C4033), Color(0xFF3E2723))
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("Saldo disponible", fontSize = 13.sp, color = Color.White.copy(alpha = 0.8f))
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(Icons.Default.AutoAwesome, null, tint = Color(0xFFFFD54F), modifier = Modifier.size(14.dp))
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text("Conversión", fontSize = 12.sp, color = Color.White.copy(alpha = 0.6f))
                                Text(viewModel.getConversionTexto(), fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                Row(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(20.dp))
                                        .background(Color.White.copy(alpha = 0.15f))
                                        .padding(2.dp)
                                ) {
                                    listOf("USD", "EUR").forEach { moneda ->
                                        Box(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(16.dp))
                                                .background(if (monedaSeleccionada == moneda) Color.White else Color.Transparent)
                                                .clickable { viewModel.seleccionarMoneda(moneda) }
                                                .padding(horizontal = 10.dp, vertical = 3.dp)
                                        ) {
                                            Text(moneda, fontSize = 11.sp, fontWeight = FontWeight.SemiBold,
                                                color = if (monedaSeleccionada == moneda) CafeOscuro else Color.White)
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        AnimatedContent(
                            targetState = saldoVisible,
                            transitionSpec = { fadeIn() togetherWith fadeOut() },
                            label = "saldo"
                        ) { visible ->
                            Text(
                                text = if (visible) "COP\$20.000" else "COP\$••••••",
                                fontSize = 30.sp, fontWeight = FontWeight.Bold, color = Color.White
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            OutlinedButton(
                                onClick = { viewModel.toggleSaldo() },
                                modifier = Modifier.weight(1f).height(42.dp),
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.4f)),
                                colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.White.copy(alpha = 0.1f))
                            ) {
                                Icon(if (saldoVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility, null, tint = Color.White, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (saldoVisible) "Ocultar" else "Mostrar", fontSize = 13.sp, color = Color.White)
                            }
                            // BOTÓN FUNCIONAL: navega a recargar cuenta
                            Button(
                                onClick = { navController.navigate(Screen.RecargarCuenta.route) },
                                modifier = Modifier.weight(1f).height(42.dp),
                                shape = RoundedCornerShape(12.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = BlancoCalido)
                            ) {
                                Icon(Icons.Default.Add, null, tint = CafeOscuro, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Agregar dinero", fontSize = 12.sp, color = CafeOscuro, fontWeight = FontWeight.SemiBold)
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            // Servicios destacados
            item {
                Text(
                    "Servicios destacados",
                    modifier = Modifier.padding(horizontal = 16.dp),
                    fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextoPrincipal
                )
                Spacer(modifier = Modifier.height(12.dp))

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item { ServicioItem(Icons.Outlined.AccountBalanceWallet, "Recargar mi cuenta") { navController.navigate(Screen.RecargarCuenta.route) } }
                    item { ServicioItem(Icons.Outlined.SwapHoriz, "Transferir dinero") { navController.navigate(Screen.Transferir.route) } }
                    item { ServicioItem(Icons.Outlined.AccountBalance, "Transferir a bancos") { navController.navigate(Screen.TransferirBanco.route) } }
                    item { ServicioItem(Icons.Outlined.CurrencyExchange, "Cambio de divisas") { navController.navigate(Screen.CambioDivisas.route) } }
                    // BOTONES FUNCIONALES: nuevas pantallas
                    item { ServicioItem(Icons.Outlined.Receipt, "Pagar servicios") { navController.navigate(Screen.PagarServicios.route) } }
                    item { ServicioItem(Icons.Outlined.PhoneAndroid, "Recarga celular") { navController.navigate(Screen.RecargaCelular.route) } }
                    item { ServicioItem(Icons.Outlined.Store, "Tiendas asociadas") { navController.navigate(Screen.TiendasAsociadas.route) } }
                    item { ServicioItem(Icons.Outlined.RequestPage, "Solicitar pago") { navController.navigate(Screen.SolicitarPago.route) } }
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            // Últimos movimientos
            item {
                Text(
                    "Últimos movimientos",
                    modifier = Modifier.padding(horizontal = 16.dp),
                    fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextoPrincipal
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            items(
                items = viewModel.movimientos.take(5),
                key = { it.id }
            ) { mov ->
                MovimientoCard(
                    titulo = mov.titulo,
                    fecha = mov.fecha,
                    monto = mov.monto,
                    esIngreso = mov.esIngreso,
                    onClick = { navController.navigate(Screen.DetalleMovimiento.createRoute(mov.id)) }
                )
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
