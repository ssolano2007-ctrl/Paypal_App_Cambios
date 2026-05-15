package com.example.paypalapp.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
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
import com.example.paypalapp.ui.theme.*
import com.example.paypalapp.viewmodel.MainViewModel

@Composable
fun CarteraScreen(viewModel: MainViewModel, navController: NavController) {
    var monedaActiva by remember { mutableStateOf("COP") }

    ScaffoldBase(navController = navController) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .background(BeigeBackground)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Mi Cartera", fontWeight = FontWeight.Bold, fontSize = 22.sp, color = TextoPrincipal, modifier = Modifier.weight(1f))
                // BOTÓN FUNCIONAL: navega a agregar tarjeta
                IconButton(onClick = { navController.navigate(Screen.AgregarTarjeta.route) }) {
                    Icon(Icons.Outlined.Add, null, tint = TextoPrincipal)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Selector de moneda
            Row(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(BeigeCard)
                    .padding(4.dp)
            ) {
                listOf("COP", "USD", "EUR").forEach { moneda ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (monedaActiva == moneda) BlancoCalido else Color.Transparent)
                            .clickable { monedaActiva = moneda }
                            .padding(horizontal = 20.dp, vertical = 8.dp)
                    ) {
                        Text(moneda, fontSize = 13.sp, fontWeight = if (monedaActiva == moneda) FontWeight.Bold else FontWeight.Normal,
                            color = if (monedaActiva == moneda) CafeOscuro else TextoSecundario)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Tarjetas
            viewModel.tarjetas.forEachIndexed { index, tarjeta ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp)
                        .shadow(6.dp, RoundedCornerShape(20.dp))
                        .clip(RoundedCornerShape(20.dp))
                        .background(
                            Brush.linearGradient(
                                colors = if (index == 0)
                                    listOf(Color(0xFF5C4033), Color(0xFF3E2723))
                                else
                                    listOf(Color(0xFF6D4C41), Color(0xFF4E342E))
                            )
                        )
                        .padding(20.dp)
                ) {
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(tarjeta.nombre, color = Color.White.copy(alpha = 0.8f), fontSize = 13.sp)
                            Icon(Icons.Default.CreditCard, null, tint = Color.White.copy(alpha = 0.6f))
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            when (monedaActiva) {
                                "USD" -> "USD \$${String.format("%.2f", tarjeta.saldo / 1538.0)}"
                                "EUR" -> "EUR €${String.format("%.2f", tarjeta.saldo / 1680.0)}"
                                else -> "COP\$${String.format("%.0f", tarjeta.saldo).replace(Regex("(\\d)(?=(\\d{3})+(?!\\d))"), "$1.")}"
                            },
                            color = Color.White, fontWeight = FontWeight.Bold, fontSize = 24.sp
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(tarjeta.numero, color = Color.White.copy(alpha = 0.6f), fontSize = 13.sp, letterSpacing = 2.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Balance total
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = BlancoCalido),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Balance total", fontSize = 13.sp, color = TextoSecundario)
                        Text("COP\$170.000", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = TextoPrincipal)
                    }
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(BeigeCard),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.TrendingUp, null, tint = VerdeIngreso)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Historial", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextoPrincipal)
                // BOTÓN FUNCIONAL: navega a todos los movimientos
                TextButton(onClick = { navController.navigate(Screen.TodosMovimientos.route) }) {
                    Text("Ver todo", color = CafeMedio, fontSize = 13.sp)
                }
            }

            viewModel.movimientos.take(4).forEach { mov ->
                MovimientoCard(
                    titulo = mov.titulo,
                    fecha = mov.fecha,
                    monto = mov.monto,
                    esIngreso = mov.esIngreso,
                    onClick = { navController.navigate(Screen.DetalleMovimiento.createRoute(mov.id)) }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
