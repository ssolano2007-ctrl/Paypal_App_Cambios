# Paypal_App — Actualización de funcionalidades

Este repositorio contiene los archivos modificados del proyecto Paypal_App con todos los botones funcionando.

## Archivos incluidos y dónde colocarlos

| Archivo | Ruta destino en el proyecto |
|---|---|
| `navigation/Navigation.kt` | `app/src/main/java/com/example/paypalapp/navigation/Navigation.kt` |
| `navigation/NavGraph.kt` | `app/src/main/java/com/example/paypalapp/navigation/NavGraph.kt` |
| `ui/screens/LoginScreen.kt` | `app/src/main/java/com/example/paypalapp/ui/screens/LoginScreen.kt` |
| `ui/screens/HomeScreen.kt` | `app/src/main/java/com/example/paypalapp/ui/screens/HomeScreen.kt` |
| `ui/screens/CarteraScreen.kt` | `app/src/main/java/com/example/paypalapp/ui/screens/CarteraScreen.kt` |
| `ui/screens/NuevasPantallas.kt` | `app/src/main/java/com/example/paypalapp/ui/screens/NuevasPantallas.kt` *(archivo nuevo)* |
| `ui/components/Components.kt` | `app/src/main/java/com/example/paypalapp/ui/components/Components.kt` |

## Qué se mejoró

### LoginScreen.kt
- ✅ Botón **"¿Olvidaste tu contraseña?"** → navega a pantalla de recuperación
- ✅ Botón **"Usar huella digital"** → abre diálogo de autenticación biométrica

### HomeScreen.kt
- ✅ Botón **"Notificaciones"** (campana) → navega a pantalla de notificaciones
- ✅ Botón **"Ajustes"** (engranaje) → navega a pantalla de ajustes
- ✅ Botón **"Agregar dinero"** → navega a pantalla de recarga de cuenta
- ✅ Servicio **"Pagar servicios"** → navega a pantalla de pago de servicios
- ✅ Servicio **"Recarga celular"** → navega a pantalla de recarga celular
- ✅ Servicio **"Tiendas asociadas"** → navega a pantalla de tiendas
- ✅ Servicio **"Solicitar pago"** → navega a pantalla de solicitud de pago

### CarteraScreen.kt
- ✅ Botón **"+"** (agregar tarjeta) → navega a pantalla de agregar tarjeta
- ✅ Botón **"Ver todo"** → navega a historial completo de movimientos

### Components.kt
- ✅ Botón **"Enviar"** en barra de navegación → navega a transferir dinero
- ✅ Botón **"Más"** en barra de navegación → abre menú con opciones adicionales

### NuevasPantallas.kt *(archivo nuevo)*
- ✅ **NotificacionesScreen** — lista de notificaciones
- ✅ **AjustesScreen** — ajustes con switches y cerrar sesión
- ✅ **OlvideContrasenaScreen** — recuperación de contraseña por correo
- ✅ **AgregarTarjetaScreen** — formulario para vincular nueva tarjeta
- ✅ **TodosMovimientosScreen** — historial completo de movimientos
- ✅ **PagarServiciosScreen** — pago de servicios públicos
- ✅ **RecargaCelularScreen** — recarga de saldo celular
- ✅ **TiendasAsociadasScreen** — catálogo de tiendas con beneficios
- ✅ **SolicitarPagoScreen** — solicitud de cobro a otro usuario
