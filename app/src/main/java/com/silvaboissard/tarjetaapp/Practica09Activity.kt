package com.silvaboissard.tarjetaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Pending
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class Practica09Activity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    PantallaDashboard()
                }
            }
        }
    }
}

// Modelo de datos para las afirmaciones
data class Afirmacion(val id: Int, val texto: String, val categoria: String)

@Composable
fun PantallaDashboard() {
    // Lista original + 4 afirmaciones propias requeridas por el TODO[cite: 3]
    val afirmaciones = listOf(
        Afirmacion(1, "El código limpio no se escribe, se refactoriza.", "Código"),
        Afirmacion(2, "Un bug encontrado es un bug que ya no puede fallar en producción.", "Debug"),
        Afirmacion(3, "Git commit temprano, git commit seguido.", "Versionamiento"),
        Afirmacion(4, "La documentación es una carta para tu yo futuro.", "Buenas prácticas"),
        Afirmacion(5, "Divide el problema y conquista.", "Algoritmos"),
        Afirmacion(6, "null es un valor, no un error: manéjalo.", "Kotlin"),
        Afirmacion(7, "El emulador es tu laboratorio: experimenta sin miedo.", "Android"),
        Afirmacion(8, "Cada práctica te acerca a tu primer app en producción.", "Motivación"),
        // --- TODO: 4 afirmaciones propias ---
        Afirmacion(9, "La consistencia supera a la inspiración en el desarrollo diario.", "Hábitos"),
        Afirmacion(10, "Comprender la arquitectura ahorra horas de refactorización ciega.", "Arquitectura"),
        Afirmacion(11, "Cada excepción atrapada es una lección de resiliencia de software.", "Excepciones"),
        Afirmacion(12, "Un buen diseño UI/UX hace que la lógica brillante brille aún más.", "Diseño")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Encabezado que ocupa el 15% de la altura[cite: 3]
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.15f)
                .background(
                    MaterialTheme.colorScheme.primary,
                    RoundedCornerShape(12.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "Mi Dashboard",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Fila de estadísticas[cite: 3]
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.20f),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TarjetaStat("Tareas", "12", Icons.Default.List, Modifier.weight(1f))
            TarjetaStat("Completadas", "8", Icons.Default.Check, Modifier.weight(1f))
            TarjetaStat("Pendientes", "4", Icons.Default.Pending, Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Título de la sección de actividad reciente
        Text(
            "Actividad reciente",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        // Contenedor que ocupa el resto del espacio con peso flexible para la LazyColumn y LazyRow[cite: 3]
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(0.65f)
        ) {
            // TODO: Agregar una LazyRow arriba de la lista con chips de categorías[cite: 3]
            val categorias = listOf("Todas", "Código", "Debug", "Versionamiento", "Buenas prácticas", "Algoritmos", "Kotlin", "Android", "Motivación", "Hábitos", "Arquitectura")

            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categorias) { cat ->
                    SuggestionChip(
                        onClick = { /* Acción de filtro opcional */ },
                        label = { Text(cat) }
                    )
                }
            }

            // LazyColumn que reemplaza el TODO anterior[cite: 3]
            ListaAfirmaciones(
                modifier = Modifier.fillMaxSize(),
                afirmaciones = afirmaciones
            )
        }
    }
}

@Composable
fun TarjetaStat(titulo: String, valor: String, icono: ImageVector, modifier: Modifier) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                icono,
                contentDescription = titulo,
                tint = MaterialTheme.colorScheme.primary
            )
            Text(
                valor,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                titulo,
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun ListaAfirmaciones(modifier: Modifier = Modifier, afirmaciones: List<Afirmacion>) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        items(afirmaciones) { afirmacion ->
            ItemAfirmacion(afirmacion)
        }
    }
}

@Composable
fun ItemAfirmacion(afirmacion: Afirmacion) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Número de afirmación en círculo[cite: 3]
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "${afirmacion.id}",
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    afirmacion.categoria,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    afirmacion.texto,
                    fontSize = 14.sp
                )
            }
        }
    }
}