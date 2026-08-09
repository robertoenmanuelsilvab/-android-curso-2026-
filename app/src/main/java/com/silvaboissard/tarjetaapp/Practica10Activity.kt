package com.silvaboissard.tarjetaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class Practica10Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Aplicando tu tema personalizado de Material 3[cite: 4]
            TuAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppPrincipal()
                }
            }
        }
    }
}

// --- 1. CONFIGURACIÓN DEL TEMA (Material 3) ---
val Azul80 = androidx.compose.ui.graphics.Color(0xFF9ECAFF)
val Azul40 = androidx.compose.ui.graphics.Color(0xFF005AC1)
val Verde40 = androidx.compose.ui.graphics.Color(0xFF006B54)

private val EsquemaClaro = lightColorScheme(
    primary = Azul40,
    onPrimary = androidx.compose.ui.graphics.Color.White,
    primaryContainer = Verde40,
    onPrimaryContainer = androidx.compose.ui.graphics.Color.White,
    secondary = Azul80
)

@Composable
fun TuAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaClaro,
        content = content
    )
}

// --- 2. MODELOS Y DATOS ---
data class ItemNav(val ruta: String, val etiqueta: String, val icono: androidx.compose.ui.graphics.vector.ImageVector)
// Afirmacion ya está definida en Practica09Activity.kt

val listaAfirmacionesGlobal = listOf(
    Afirmacion(1, "El código limpio no se escribe, se refactoriza.", "Código"),
    Afirmacion(2, "Un bug encontrado es un bug que ya no puede fallar en producción.", "Debug"),
    Afirmacion(3, "Git commit temprano, git commit seguido.", "Versionamiento"),
    Afirmacion(4, "La documentación es una carta para tu yo futuro.", "Buenas prácticas")
)

val itemsNav = listOf(
    ItemNav("inicio", "Inicio", Icons.Default.Home),
    ItemNav("lista", "Lista", Icons.AutoMirrored.Filled.List),
    ItemNav("perfil", "Perfil", Icons.Default.Person),
)

// --- 3. ESTRUCTURA PRINCIPAL CON SCAFFOLD Y NAVEGACIÓN ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppPrincipal() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val rutaActual = backStackEntry?.destination?.route

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mi App Android") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                // TODO: Agrega un IconButton con Icons.Default.Settings a la derecha[cite: 4]
                actions = {
                    IconButton(onClick = { /* Acción de configuración */ }) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = "Configuración",
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar {
                itemsNav.forEach { item ->
                    NavigationBarItem(
                        selected = rutaActual == item.ruta,
                        onClick = {
                            navController.navigate(item.ruta) {
                                popUpTo(navController.graph.startDestinationId) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = { Icon(item.icono, contentDescription = item.etiqueta) },
                        label = { Text(item.etiqueta) }
                    )
                }
            }
        }
    ) { paddingValues ->
        // El NavHost vive dentro del Scaffold[cite: 4]
        NavHost(
            navController = navController,
            startDestination = "inicio",
            modifier = Modifier.padding(paddingValues),
        ) {
            composable("inicio") { PantallaInicio(navController) }
            composable("lista") { PantallaLista(navController) }
            composable("perfil") { PantallaPerfil() }

            // Pantalla de detalle con argumento (itemId)[cite: 4]
            composable(
                route = "detalle/{itemId}",
                arguments = listOf(navArgument("itemId") { type = NavType.IntType })
            ) { backStack ->
                val id = backStack.arguments?.getInt("itemId") ?: 0
                PantallaDetalle(id, navController)
            }
        }
    }
}

// --- 4. PANTALLAS DE LA APLICACIÓN ---

@Composable
fun PantallaInicio(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("¡Bienvenido a la App Principal!", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navController.navigate("lista") }) {
            Text("Ver lista de afirmaciones")
        }
    }
}

@Composable
fun PantallaLista(navController: NavController) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(listaAfirmacionesGlobal) { afirmacion ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                // TODO: Implementar el click en ItemAfirmacion para navegar al detalle[cite: 4]
                onClick = {
                    navController.navigate("detalle/${afirmacion.id}")
                }
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = afirmacion.categoria, color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.labelMedium)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(text = afirmacion.texto, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }
}

@Composable
fun PantallaPerfil() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Perfil de Usuario", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(8.dp))
        Text("Estudiante de Ingeniería de Software - UNICDA", style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun PantallaDetalle(itemId: Int, navController: NavController) {
    val afirmacion = listaAfirmacionesGlobal.find { it.id == itemId }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        if (afirmacion != null) {
            Text(afirmacion.categoria, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(16.dp))
            Text(afirmacion.texto, style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center)
        } else {
            Text("Afirmación no encontrada")
        }

        Spacer(modifier = Modifier.height(32.dp))
        OutlinedButton(onClick = { navController.popBackStack() }) {
            Text("Regresar")
        }
    }
}