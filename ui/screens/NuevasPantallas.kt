package com.example.paypalapp.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.paypalapp.ui.components.MovimientoCard
import com.example.paypalapp.ui.theme.*
import com.example.paypalapp.viewmodel.MainViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// ─────────────────────────────────────────
// PANTALLA: NOTIFICACIONES
// ─────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificacionesScreen(navController: NavController) {
    val notificaciones = listOf(
        Triple(Icons.Default.ArrowDownward, "Transferencia recibida", "Recibiste COP\$120.000 de Carlos M."),
        Triple(Icons.Default.Payment, "Pago exitoso", "Tu pago a Spotify por COP\$18.000 fue procesado."),
        Triple(Icons.Default.Security, "Inicio de sesión", "Se detectó un nuevo inicio de sesión desde Bogotá."),
        Triple(Icons.Default.CurrencyExchange, "Conversión realizada", "Convertiste USD\$13 a COP\$20.000."),
        Triple(Icons.Default.CardGiftcard, "¡Oferta especial!", "Obtén 2% de cashback en tus próximas compras."),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Notificaciones", fontWeight = FontWeight.SemiBold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BeigeBackground)
            )
        },
        containerColor = BeigeBackground
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item { Spacer(modifier = Modifier.height(8.dp)) }
            items(notificaciones) { (icon, titulo, desc) ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = BlancoCalido),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.size(44.dp).clip(CircleShape).background(BeigeCard),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(icon, null, tint = CafeMedio, modifier = Modifier.size(22.dp))
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(titulo, fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = TextoPrincipal)
                            Text(desc, fontSize = 12.sp, color = TextoSecundario)
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

// ─────────────────────────────────────────
// PANTALLA: AJUSTES
// ─────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AjustesScreen(navController: NavController, viewModel: MainViewModel) {
    var notificacionesActivas by remember { mutableStateOf(true) }
    var huellaDactilarActiva by remember { mutableStateOf(false) }
    var temaOscuro by remember { mutableStateOf(false) }
    var mostrarDialogoCerrarSesion by remember { mutableStateOf(false) }

    if (mostrarDialogoCerrarSesion) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoCerrarSesion = false },
            title = { Text("Cerrar sesión", fontWeight = FontWeight.Bold) },
            text = { Text("¿Estás seguro de que deseas cerrar sesión?") },
            confirmButton = {
                Button(
                    onClick = { navController.navigate("login") { popUpTo(0) { inclusive = true } } },
                    colors = ButtonDefaults.buttonColors(containerColor = RojoEgreso)
                ) { Text("Cerrar sesión", color = Color.White) }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogoCerrarSesion = false }) { Text("Cancelar", color = CafeMedio) }
            },
            containerColor = BlancoCalido,
            shape = RoundedCornerShape(20.dp)
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ajustes", fontWeight = FontWeight.SemiBold) },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, null) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BeigeBackground)
            )
        },
        containerColor = BeigeBackground
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp)
        ) {
            // Perfil
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = BlancoCalido),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(56.dp).clip(CircleShape).background(CafeOscuro),
                        contentAlignment = Alignment.Center
                    ) { Text("D", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 22.sp) }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text("Dana", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextoPrincipal)
                        Text("dana@email.com", fontSize = 13.sp, color = TextoSecundario)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text("Preferencias", fontSize = 13.sp, color = TextoSecundario, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(8.dp))

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = BlancoCalido),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(8.dp)) {
                    AjusteSwitch("Notificaciones push", Icons.Outlined.Notifications, notificacionesActivas) { notificacionesActivas = it }
                    HorizontalDivider(color = BordeCard)
                    AjusteSwitch("Huella dactilar", Icons.Default.Fingerprint, huellaDactilarActiva) { huellaDactilarActiva = it }
                    HorizontalDivider(color = BordeCard)
                    AjusteSwitch("Tema oscuro", Icons.Outlined.DarkMode, temaOscuro) { temaOscuro = it }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text("Cuenta", fontSize = 13.sp, color = TextoSecundario, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(8.dp))

            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = BlancoCalido),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(8.dp)) {
                    AjusteItem("Cambiar contraseña", Icons.Outlined.Lock) {}
                    HorizontalDivider(color = BordeCard)
                    AjusteItem("Privacidad y seguridad", Icons.Outlined.Security) {}
                    HorizontalDivider(color = BordeCard)
                    AjusteItem("Ayuda y soporte", Icons.Outlined.HelpOutline) {}
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { mostrarDialogoCerrarSesion = true },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = RojoEgreso)
            ) {
                Icon(Icons.Default.Logout, null, tint = Color.White, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Cerrar sesión", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun AjusteSwitch(label: String, icon: ImageVector, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = CafeMedio, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Text(label, fontSize = 14.sp, color = TextoPrincipal, modifier = Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(checkedThumbColor = BlancoCalido, checkedTrackColor = CafeMedio))
    }
}

@Composable
private fun AjusteItem(label: String, icon: ImageVector, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = CafeMedio, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(12.dp))
        Text(label, fontSize = 14.sp, color = TextoPrincipal, modifier = Modifier.weight(1f))
        Icon(Icons.Default.ChevronRight, null, tint = TextoSecundario, modifier = Modifier.size(18.dp))
    }
}

// ─────────────────────────────────────────
// PANTALLA: OLVIDÉ CONTRASEÑA
// ─────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OlvideContrasenaScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var enviado by remember { mutableStateOf(false) }
    var cargando by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Recuperar contraseña", fontWeight = FontWeight.SemiBold) },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, null) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BeigeBackground)
            )
        },
        containerColor = BeigeBackground
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            if (enviado) {
                Box(
                    modifier = Modifier.size(80.dp).clip(CircleShape).background(VerdeIngreso),
                    contentAlignment = Alignment.Center
                ) { Icon(Icons.Default.MarkEmailRead, null, tint = Color.White, modifier = Modifier.size(40.dp)) }
                Spacer(modifier = Modifier.height(20.dp))
                Text("¡Correo enviado!", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = TextoPrincipal)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Revisa tu bandeja de entrada y sigue las instrucciones para restablecer tu contraseña.", fontSize = 14.sp, color = TextoSecundario, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(40.dp))
                Button(
                    onClick = { navController.popBackStack() },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CafeOscuro)
                ) { Text("Volver al inicio de sesión", fontSize = 16.sp, color = BlancoCalido, fontWeight = FontWeight.SemiBold) }
            } else {
                Box(
                    modifier = Modifier.size(80.dp).clip(CircleShape).background(BeigeCard),
                    contentAlignment = Alignment.Center
                ) { Icon(Icons.Default.LockReset, null, tint = CafeMedio, modifier = Modifier.size(40.dp)) }
                Spacer(modifier = Modifier.height(20.dp))
                Text("¿Olvidaste tu contraseña?", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = TextoPrincipal, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Ingresa tu correo electrónico y te enviaremos un enlace para restablecerla.", fontSize = 14.sp, color = TextoSecundario, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(32.dp))
                OutlinedTextField(
                    value = email, onValueChange = { email = it },
                    label = { Text("Correo electrónico") },
                    leadingIcon = { Icon(Icons.Outlined.Email, null) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CafeMedio, unfocusedBorderColor = BordeCard,
                        focusedContainerColor = BlancoCalido, unfocusedContainerColor = BlancoCalido
                    )
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = {
                        if (email.contains("@")) {
                            scope.launch { cargando = true; delay(1500); cargando = false; enviado = true }
                        }
                    },
                    enabled = !cargando && email.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CafeOscuro)
                ) {
                    if (cargando) CircularProgressIndicator(color = BlancoCalido, modifier = Modifier.size(20.dp))
                    else Text("Enviar enlace", fontSize = 16.sp, color = BlancoCalido, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

// ─────────────────────────────────────────
// PANTALLA: AGREGAR TARJETA
// ─────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AgregarTarjetaScreen(navController: NavController, viewModel: MainViewModel) {
    var nombreTarjeta by remember { mutableStateOf("") }
    var numeroTarjeta by remember { mutableStateOf("") }
    var fechaExpiracion by remember { mutableStateOf("") }
    var cvv by remember { mutableStateOf("") }
    var exito by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Agregar tarjeta", fontWeight = FontWeight.SemiBold) },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, null) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BeigeBackground)
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = BeigeBackground
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp).verticalScroll(rememberScrollState())
        ) {
            if (exito) {
                Spacer(modifier = Modifier.height(60.dp))
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier.size(80.dp).clip(CircleShape).background(VerdeIngreso),
                            contentAlignment = Alignment.Center
                        ) { Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(40.dp)) }
                        Spacer(modifier = Modifier.height(20.dp))
                        Text("¡Tarjeta agregada!", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = TextoPrincipal)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Tu tarjeta fue vinculada exitosamente.", fontSize = 14.sp, color = TextoSecundario)
                        Spacer(modifier = Modifier.height(40.dp))
                        Button(
                            onClick = { navController.popBackStack() },
                            modifier = Modifier.fillMaxWidth().height(52.dp),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = CafeOscuro)
                        ) { Text("Volver a mi cartera", fontSize = 16.sp, color = BlancoCalido, fontWeight = FontWeight.SemiBold) }
                    }
                }
            } else {
                Text("Nueva tarjeta", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextoPrincipal)
                Spacer(modifier = Modifier.height(20.dp))
                OutlinedTextField(value = nombreTarjeta, onValueChange = { nombreTarjeta = it },
                    label = { Text("Nombre en la tarjeta") }, leadingIcon = { Icon(Icons.Default.Person, null) },
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp), colors = campoColoresNP())
                Spacer(modifier = Modifier.height(14.dp))
                OutlinedTextField(value = numeroTarjeta, onValueChange = { if (it.length <= 16) numeroTarjeta = it },
                    label = { Text("Número de tarjeta") }, leadingIcon = { Icon(Icons.Default.CreditCard, null) },
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), colors = campoColoresNP())
                Spacer(modifier = Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(value = fechaExpiracion, onValueChange = { if (it.length <= 5) fechaExpiracion = it },
                        label = { Text("MM/AA") }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(14.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), colors = campoColoresNP())
                    OutlinedTextField(value = cvv, onValueChange = { if (it.length <= 3) cvv = it },
                        label = { Text("CVV") }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(14.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), colors = campoColoresNP())
                }
                Spacer(modifier = Modifier.height(32.dp))
                Button(
                    onClick = {
                        if (nombreTarjeta.isEmpty() || numeroTarjeta.length < 16 || fechaExpiracion.isEmpty() || cvv.length < 3) {
                            scope.launch { snackbarHostState.showSnackbar("Completa todos los campos correctamente") }
                        } else {
                            exito = true
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CafeOscuro)
                ) { Text("Agregar tarjeta", fontSize = 16.sp, color = BlancoCalido, fontWeight = FontWeight.SemiBold) }
            }
        }
    }
}

// ─────────────────────────────────────────
// PANTALLA: TODOS LOS MOVIMIENTOS
// ─────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodosMovimientosScreen(navController: NavController, viewModel: MainViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Historial completo", fontWeight = FontWeight.SemiBold) },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, null) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BeigeBackground)
            )
        },
        containerColor = BeigeBackground
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            item { Spacer(modifier = Modifier.height(8.dp)) }
            items(viewModel.movimientos) { mov ->
                MovimientoCard(
                    titulo = mov.titulo, fecha = mov.fecha, monto = mov.monto, esIngreso = mov.esIngreso,
                    onClick = { navController.navigate("detalle/${mov.id}") }
                )
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

// ─────────────────────────────────────────
// PANTALLA: PAGAR SERVICIOS
// ─────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PagarServiciosScreen(navController: NavController) {
    var servicioSeleccionado by remember { mutableStateOf("") }
    var referencia by remember { mutableStateOf("") }
    var exito by remember { mutableStateOf(false) }
    var cargando by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val servicios = listOf(
        Pair(Icons.Default.ElectricBolt, "Electricidad"),
        Pair(Icons.Default.WaterDrop, "Agua"),
        Pair(Icons.Default.Wifi, "Internet"),
        Pair(Icons.Default.LocalGasStation, "Gas"),
        Pair(Icons.Default.Phone, "Teléfono fijo"),
        Pair(Icons.Default.Tv, "TV por cable"),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pagar servicios", fontWeight = FontWeight.SemiBold) },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, null) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BeigeBackground)
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = BeigeBackground
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp).verticalScroll(rememberScrollState())
        ) {
            if (exito) {
                ExitoCardNP(mensaje = "¡Servicio pagado!") { navController.popBackStack() }
            } else {
                Text("Selecciona el servicio", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextoPrincipal)
                Spacer(modifier = Modifier.height(16.dp))
                servicios.chunked(3).forEach { fila ->
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        fila.forEach { (icon, nombre) ->
                            Card(
                                modifier = Modifier.weight(1f).clickable { servicioSeleccionado = nombre },
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(
                                    containerColor = if (servicioSeleccionado == nombre) CafeOscuro else BlancoCalido
                                ),
                                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp).fillMaxWidth(),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Icon(icon, null, tint = if (servicioSeleccionado == nombre) BlancoCalido else CafeMedio, modifier = Modifier.size(26.dp))
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(nombre, fontSize = 11.sp, color = if (servicioSeleccionado == nombre) BlancoCalido else TextoPrincipal, textAlign = TextAlign.Center)
                                }
                            }
                        }
                        if (fila.size < 3) repeat(3 - fila.size) { Spacer(modifier = Modifier.weight(1f)) }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = referencia, onValueChange = { referencia = it },
                    label = { Text("Número de referencia") }, leadingIcon = { Icon(Icons.Default.Tag, null) },
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp), colors = campoColoresNP()
                )
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = {
                        if (servicioSeleccionado.isEmpty() || referencia.isEmpty()) {
                            scope.launch { snackbarHostState.showSnackbar("Selecciona un servicio e ingresa la referencia") }
                        } else {
                            scope.launch { cargando = true; delay(1500); cargando = false; exito = true }
                        }
                    },
                    enabled = !cargando, modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = CafeOscuro)
                ) {
                    if (cargando) CircularProgressIndicator(color = BlancoCalido, modifier = Modifier.size(20.dp))
                    else Text("Pagar servicio", fontSize = 16.sp, color = BlancoCalido, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

// ─────────────────────────────────────────
// PANTALLA: RECARGA CELULAR
// ─────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecargaCelularScreen(navController: NavController) {
    var numero by remember { mutableStateOf("") }
    var operadora by remember { mutableStateOf("") }
    var monto by remember { mutableStateOf("") }
    var exito by remember { mutableStateOf(false) }
    var cargando by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Recarga celular", fontWeight = FontWeight.SemiBold) },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, null) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BeigeBackground)
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = BeigeBackground
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp).verticalScroll(rememberScrollState())
        ) {
            if (exito) {
                ExitoCardNP(mensaje = "¡Recarga exitosa!") { navController.popBackStack() }
            } else {
                Text("Recarga tu celular", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextoPrincipal)
                Spacer(modifier = Modifier.height(20.dp))
                OutlinedTextField(
                    value = numero, onValueChange = { numero = it },
                    label = { Text("Número de celular") }, leadingIcon = { Icon(Icons.Default.PhoneAndroid, null) },
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone), colors = campoColoresNP()
                )
                Spacer(modifier = Modifier.height(14.dp))
                Text("Operadora", fontSize = 13.sp, color = TextoSecundario)
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Claro", "Movistar", "Tigo", "WOM").forEach { op ->
                        FilterChip(
                            selected = operadora == op, onClick = { operadora = op },
                            label = { Text(op, fontSize = 13.sp) },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = CafeOscuro, selectedLabelColor = BlancoCalido)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text("Valor de recarga", fontSize = 13.sp, color = TextoSecundario)
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("5000", "10000", "20000", "50000").forEach { valor ->
                        FilterChip(
                            selected = monto == valor, onClick = { monto = valor },
                            label = { Text("$${valor.toLong() / 1000}k", fontSize = 12.sp) },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = CafeOscuro, selectedLabelColor = BlancoCalido)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
                Button(
                    onClick = {
                        if (numero.isEmpty() || operadora.isEmpty() || monto.isEmpty()) {
                            scope.launch { snackbarHostState.showSnackbar("Completa todos los campos") }
                        } else {
                            scope.launch { cargando = true; delay(1500); cargando = false; exito = true }
                        }
                    },
                    enabled = !cargando, modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = CafeOscuro)
                ) {
                    if (cargando) CircularProgressIndicator(color = BlancoCalido, modifier = Modifier.size(20.dp))
                    else Text("Recargar ahora", fontSize = 16.sp, color = BlancoCalido, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

// ─────────────────────────────────────────
// PANTALLA: TIENDAS ASOCIADAS
// ─────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TiendasAsociadasScreen(navController: NavController) {
    val tiendas = listOf(
        Triple("Amazon", "Hasta 5% cashback", Icons.Default.ShoppingCart),
        Triple("Rappi", "Envío gratis en tu primera compra", Icons.Default.DeliveryDining),
        Triple("Falabella", "10% de descuento pagando con PayPal", Icons.Default.Store),
        Triple("Adidas", "Descuento exclusivo para miembros", Icons.Default.SportsSoccer),
        Triple("Netflix", "1 mes gratis al pagar con PayPal", Icons.Default.Tv),
        Triple("Spotify", "3 meses de premium gratis", Icons.Default.MusicNote),
        Triple("Uber", "20% off en tu próximo viaje", Icons.Default.DirectionsCar),
        Triple("Booking", "Sin comisión en reservas", Icons.Default.Hotel),
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tiendas asociadas", fontWeight = FontWeight.SemiBold) },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, null) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BeigeBackground)
            )
        },
        containerColor = BeigeBackground
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item { Spacer(modifier = Modifier.height(8.dp)) }
            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = CafeOscuro)
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, null, tint = Color(0xFFFFD54F), modifier = Modifier.size(24.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("Paga con PayPal y obtén beneficios exclusivos", fontSize = 13.sp, color = BlancoCalido)
                    }
                }
            }
            items(tiendas) { (nombre, beneficio, icon) ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = BlancoCalido),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier.size(48.dp).clip(RoundedCornerShape(12.dp)).background(BeigeCard),
                            contentAlignment = Alignment.Center
                        ) { Icon(icon, null, tint = CafeMedio, modifier = Modifier.size(24.dp)) }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(nombre, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = TextoPrincipal)
                            Text(beneficio, fontSize = 12.sp, color = TextoSecundario)
                        }
                        Icon(Icons.Default.ChevronRight, null, tint = TextoSecundario)
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

// ─────────────────────────────────────────
// PANTALLA: SOLICITAR PAGO
// ─────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SolicitarPagoScreen(navController: NavController) {
    var destinatario by remember { mutableStateOf("") }
    var monto by remember { mutableStateOf("") }
    var concepto by remember { mutableStateOf("") }
    var exito by remember { mutableStateOf(false) }
    var cargando by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Solicitar pago", fontWeight = FontWeight.SemiBold) },
                navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.Default.ArrowBack, null) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = BeigeBackground)
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = BeigeBackground
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp).verticalScroll(rememberScrollState())
        ) {
            if (exito) {
                ExitoCardNP(mensaje = "¡Solicitud enviada!") { navController.popBackStack() }
            } else {
                Text("Solicita un pago", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextoPrincipal)
                Spacer(modifier = Modifier.height(20.dp))
                OutlinedTextField(
                    value = destinatario, onValueChange = { destinatario = it },
                    label = { Text("Correo o usuario") }, leadingIcon = { Icon(Icons.Default.Person, null) },
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp), colors = campoColoresNP()
                )
                Spacer(modifier = Modifier.height(14.dp))
                OutlinedTextField(
                    value = monto, onValueChange = { monto = it },
                    label = { Text("Monto (COP)") }, leadingIcon = { Icon(Icons.Default.AttachMoney, null) },
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), colors = campoColoresNP()
                )
                Spacer(modifier = Modifier.height(14.dp))
                OutlinedTextField(
                    value = concepto, onValueChange = { concepto = it },
                    label = { Text("Concepto (opcional)") }, leadingIcon = { Icon(Icons.Default.Note, null) },
                    modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp), colors = campoColoresNP()
                )
                Spacer(modifier = Modifier.height(32.dp))
                Button(
                    onClick = {
                        if (destinatario.isEmpty() || monto.isEmpty()) {
                            scope.launch { snackbarHostState.showSnackbar("Completa los campos obligatorios") }
                        } else {
                            scope.launch { cargando = true; delay(1500); cargando = false; exito = true }
                        }
                    },
                    enabled = !cargando, modifier = Modifier.fillMaxWidth().height(52.dp),
                    shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = CafeOscuro)
                ) {
                    if (cargando) CircularProgressIndicator(color = BlancoCalido, modifier = Modifier.size(20.dp))
                    else Text("Enviar solicitud", fontSize = 16.sp, color = BlancoCalido, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

// ─────────────────────────────────────────
// COMPONENTES REUTILIZABLES PRIVADOS
// ─────────────────────────────────────────
@Composable
private fun ExitoCardNP(mensaje: String, onVolver: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(60.dp))
        Box(
            modifier = Modifier.size(80.dp).clip(CircleShape).background(VerdeIngreso),
            contentAlignment = Alignment.Center
        ) { Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(40.dp)) }
        Spacer(modifier = Modifier.height(20.dp))
        Text(mensaje, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = TextoPrincipal)
        Spacer(modifier = Modifier.height(8.dp))
        Text("La operación se realizó con éxito", fontSize = 14.sp, color = TextoSecundario)
        Spacer(modifier = Modifier.height(40.dp))
        Button(
            onClick = onVolver, modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.buttonColors(containerColor = CafeOscuro)
        ) { Text("Volver", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = BlancoCalido) }
    }
}

@Composable
private fun campoColoresNP() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = CafeMedio,
    unfocusedBorderColor = BordeCard,
    focusedContainerColor = BlancoCalido,
    unfocusedContainerColor = BlancoCalido,
)
