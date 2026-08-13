package com.silvaboissard.tarjetaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.silvaboissard.tarjetaapp.ui.theme.TarjetaAppTheme

class Practica11Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TarjetaAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Practica11Main(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Practica11Main(modifier: Modifier = Modifier) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Contador", "Registro")

    Column(modifier = modifier) {
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }
        when (selectedTab) {
            0 -> ContadorApp()
            1 -> FormularioRegistro()
        }
    }
}

@Composable
fun ContadorApp() {
    // TODO 3: Preservar el estado al rotar el dispositivo con rememberSaveable
    var contador by rememberSaveable { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "$contador",
            style = MaterialTheme.typography.displayLarge,
            color = when {
                contador > 0 -> MaterialTheme.colorScheme.primary
                contador < 0 -> MaterialTheme.colorScheme.error
                else -> MaterialTheme.colorScheme.onBackground
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        // TODO 1: Mensaje dinámico según el valor del contador
        val mensajeEstado = when {
            contador > 0 -> "En positivo"
            contador < 0 -> "En números rojos"
            else -> "En cero"
        }

        Text(
            text = mensajeEstado,
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(modifier = Modifier.height(32.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            FilledTonalButton(onClick = { contador-- }) {
                Text("-")
            }
            Button(onClick = { contador = 0 }) {
                Text("Reiniciar")
            }
            FilledTonalButton(onClick = { contador++ }) {
                Text("+")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // TODO 2: Botón Duplicar para multiplicar el contador x2
        Button(
            onClick = { contador *= 2 },
            modifier = Modifier.fillMaxWidth(0.6f)
        ) {
            Text("Duplicar (x2)")
        }
    }
}

// Componente puro con State Hoisting
@Composable
fun CampoNombre(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text("Nombre completo") },
        singleLine = true,
        modifier = modifier.fillMaxWidth()
    )
}

// Composable Padre que maneja el estado
@Composable
fun FormularioRegistro() {
    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var aceptado by remember { mutableStateOf(false) }

    var mostrarMensajeExito by remember { mutableStateOf(false) }

    // Validaciones reactivas
    val nombreValido = nombre.trim().length >= 3
    val emailValido = email.contains('@') && email.contains('.')
    val puedeEnviar = nombreValido && emailValido && aceptado

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Registro de Usuario",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        CampoNombre(
            value = nombre,
            onValueChange = { nombre = it }
        )

        // Validación visual en tiempo real para el nombre
        if (nombre.isNotEmpty()) {
            Text(
                text = if (nombreValido) "✓ Nombre válido" else "✕ Mínimo 3 caracteres",
                color = if (nombreValido) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.error,
                fontSize = 12.sp
            )
        }

        // TODO: OutlinedTextField para email con validaciones de error y supportingText
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Correo electrónico") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            isError = !emailValido && email.isNotEmpty(),
            supportingText = {
                if (!emailValido && email.isNotEmpty()) {
                    Text(
                        text = "Email inválido",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = aceptado,
                onCheckedChange = { aceptado = it }
            )
            Text("Acepto los términos y condiciones")
        }

        Button(
            onClick = {
                // TODO: Acción al enviar (simulación de confirmación)
                mostrarMensajeExito = true
            },
            enabled = puedeEnviar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrarse")
        }

        if (mostrarMensajeExito) {
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "¡Registro exitoso!",
                    modifier = Modifier.padding(16.dp),
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
    }
}
