package com.example.paypalapp.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.paypalapp.navigation.Screen
import com.example.paypalapp.ui.theme.*

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit, navController: NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var recordarme by remember { mutableStateOf(false) }
    var emailError by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf("") }
    var mostrarDialogoHuella by remember { mutableStateOf(false) }

    // Diálogo huella digital
    if (mostrarDialogoHuella) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoHuella = false },
            icon = { Icon(Icons.Default.Fingerprint, null, tint = CafeMedio, modifier = Modifier.size(40.dp)) },
            title = { Text("Autenticación biométrica", fontWeight = FontWeight.Bold, textAlign = TextAlign.Center) },
            text = { Text("Coloca tu dedo en el sensor de huellas para iniciar sesión de forma segura.", textAlign = TextAlign.Center, color = TextoSecundario) },
            confirmButton = {
                Button(
                    onClick = { mostrarDialogoHuella = false; onLoginSuccess() },
                    colors = ButtonDefaults.buttonColors(containerColor = CafeOscuro),
                    shape = RoundedCornerShape(12.dp)
                ) { Text("Simular autenticación", color = BlancoCalido) }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogoHuella = false }) {
                    Text("Cancelar", color = CafeMedio)
                }
            },
            containerColor = BlancoCalido,
            shape = RoundedCornerShape(20.dp)
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFFF8F3EC), Color(0xFFEDE7D9))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            // Logo
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .shadow(8.dp, RoundedCornerShape(20.dp))
                    .clip(RoundedCornerShape(20.dp))
                    .background(BlancoCalido),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "P", fontSize = 36.sp, fontWeight = FontWeight.Bold, color = CafeClaro)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = "PAYPAL", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = TextoSecundario, letterSpacing = 4.sp)

            Spacer(modifier = Modifier.height(32.dp))

            Text(text = "Bienvenido de vuelta", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = TextoPrincipal)
            Text(text = "Inicia sesión para continuar", fontSize = 14.sp, color = TextoSecundario)

            Spacer(modifier = Modifier.height(32.dp))

            // Campo email
            OutlinedTextField(
                value = email,
                onValueChange = { email = it; emailError = "" },
                placeholder = { Text("Correo electrónico", color = TextoSecundario) },
                leadingIcon = { Icon(Icons.Outlined.Email, null, tint = TextoSecundario) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true,
                isError = emailError.isNotEmpty(),
                supportingText = if (emailError.isNotEmpty()) {{ Text(emailError, color = MaterialTheme.colorScheme.error) }} else null,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = CafeMedio,
                    unfocusedBorderColor = BordeCard,
                    focusedContainerColor = BlancoCalido,
                    unfocusedContainerColor = BlancoCalido,
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Campo contraseña
            OutlinedTextField(
                value = password,
                onValueChange = { password = it; passwordError = "" },
                placeholder = { Text("Contraseña", color = TextoSecundario) },
                leadingIcon = { Icon(Icons.Outlined.Lock, null, tint = TextoSecundario) },
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                            null, tint = TextoSecundario
                        )
                    }
                },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true,
                isError = passwordError.isNotEmpty(),
                supportingText = if (passwordError.isNotEmpty()) {{ Text(passwordError, color = MaterialTheme.colorScheme.error) }} else null,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = CafeMedio,
                    unfocusedBorderColor = BordeCard,
                    focusedContainerColor = BlancoCalido,
                    unfocusedContainerColor = BlancoCalido,
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Recordarme y olvidaste contraseña
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = recordarme,
                        onCheckedChange = { recordarme = it },
                        colors = CheckboxDefaults.colors(checkedColor = CafeMedio)
                    )
                    Text("Recordarme", fontSize = 13.sp, color = TextoPrincipal)
                }
                // BOTÓN FUNCIONAL: navega a pantalla de recuperar contraseña
                TextButton(onClick = { navController.navigate(Screen.OlvideContrasena.route) }) {
                    Text("¿Olvidaste tu contraseña?", fontSize = 13.sp, color = CafeMedio)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Botón iniciar sesión
            Button(
                onClick = {
                    var valid = true
                    if (!email.contains("@")) { emailError = "Ingresa un correo válido con @"; valid = false }
                    if (password.isEmpty()) { passwordError = "Ingresa tu contraseña"; valid = false }
                    if (valid) onLoginSuccess()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = CafeOscuro)
            ) {
                Text("Iniciar sesión", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = BlancoCalido)
            }

            Spacer(modifier = Modifier.height(12.dp))

            // BOTÓN FUNCIONAL: muestra diálogo de huella
            OutlinedButton(
                onClick = { mostrarDialogoHuella = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, BordeCard),
                colors = ButtonDefaults.outlinedButtonColors(containerColor = BlancoCalido)
            ) {
                Icon(Icons.Default.Fingerprint, null, tint = CafeMedio, modifier = Modifier.size(22.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Usar huella digital", fontSize = 14.sp, color = TextoPrincipal)
            }

            Spacer(modifier = Modifier.height(24.dp))

            HorizontalDivider(color = BordeCard)
            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.Lock, null, tint = TextoSecundario, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Tu seguridad está protegida con cifrado avanzado", fontSize = 12.sp, color = TextoSecundario, textAlign = TextAlign.Center)
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
