package com.SilvaBoissard.holaandroid

// ==========================================
// PRÁCTICA 6 - CLASES ESPECIALES EN KOTLIN
// ==========================================

// --- EJERCICIO 1: Gestor de tareas ---

enum class Prioridad {
    BAJA, MEDIA, ALTA, CRITICA
}

data class Tarea(
    val id: Int,
    val titulo: String,
    val descripcion: String = "",
    val prioridad: Prioridad = Prioridad.MEDIA,
    val completada: Boolean = false
) {
    // Formato legible
    fun resumen() = "[${if (completada) "X" else " "}] #$id $titulo (${prioridad.name})"
}

fun ejecutarEjercicio1() {
    println("=== LISTA DE TAREAS ===")
    var tarea1 = Tarea(1, "Instalar Android Studio", prioridad = Prioridad.ALTA)
    val tarea2 = Tarea(2, "Crear repositorio GitHub")
    var tarea3 = Tarea(3, "Completar Práctica 1", prioridad = Prioridad.CRITICA)

    // copy() crea una copia con campos modificados
    tarea1 = tarea1.copy(completada = true)
    tarea3 = tarea3.copy(completada = true)

    val tareas = listOf(tarea1, tarea2, tarea3)
    tareas.forEach { println(it.resumen()) }

    // Desestructuración
    val (id, titulo, _, prioridad, completada) = tarea2
    println("\nTarea $id: '$titulo' Prioridad: $prioridad | Completada: $completada")

    // TODO: Filtrar y mostrar solo las tareas pendientes ordenadas por prioridad (CRITICA primero)
    println("\n--- TAREAS PENDIENTES ORDENADAS POR PRIORIDAD ---")
    val tareasPendientesOrdenadas = tareas
        .filter { !it.completada }
        .sortedByDescending { it.prioridad.ordinal }

    tareasPendientesOrdenadas.forEach { println(it.resumen()) }
}


// --- EJERCICIO 2: Resultado de operaciones de red ---

sealed class Resultado<out T> {
    data class Exito<T>(val datos: T) : Resultado<T>()
    data class Error(val mensaje: String, val codigo: Int = 0) : Resultado<Nothing>()
    object Cargando : Resultado<Nothing>()
}

// TODO: Crear una sealed class EstadoConexion con: Conectado, Desconectado, Reconectando (intentos: Int)
sealed class EstadoConexion {
    object Conectado : EstadoConexion()
    object Desconectado : EstadoConexion()
    data class Reconectando(val intentos: Int) : EstadoConexion()
}

// TODO: Escribir una función que imprima un mensaje diferente para cada estado
fun manejarEstadoConexion(estado: EstadoConexion) {
    when (estado) {
        is EstadoConexion.Conectado -> println("Estado: En línea y conectado exitosamente.")
        is EstadoConexion.Desconectado -> println("Estado: Sin conexión a internet.")
        is EstadoConexion.Reconectando -> println("Estado: Intentando reconectar (Intento N° ${estado.intentos})...")
    }
}

// Simula llamadas a una API de estudiantes
fun obtenerEstudiante(id: Int): Resultado<String> {
    return when (id) {
        1 -> Resultado.Exito("Ana López Ing. Software")
        2 -> Resultado.Exito("Carlos Ruiz Ing. Software")
        0 -> Resultado.Cargando
        else -> Resultado.Error("Estudiante $id no encontrado", 404)
    }
}

fun manejarResultado(resultado: Resultado<String>) {
    // when exhaustivo sobre sealed class (el compilador verifica todos los casos)
    when (resultado) {
        is Resultado.Exito -> println("Éxito: ${resultado.datos}")
        is Resultado.Error -> println("Error ${resultado.codigo}: ${resultado.mensaje}")
        Resultado.Cargando -> println("Cargando...")
    }
}

fun ejecutarEjercicio2() {
    println("\n=== RESULTADO DE OPERACIONES DE RED ===")
    listOf(1, 2, 0, 99).forEach { id ->
        print("ID $id -> ")
        manejarResultado(obtenerEstudiante(id))
    }

    // Probando el TODO de EstadoConexion
    println("\n--- PRUEBA ESTADO CONEXIÓN ---")
    manejarEstadoConexion(EstadoConexion.Desconectado)
    manejarEstadoConexion(EstadoConexion.Reconectando(3))
    manejarEstadoConexion(EstadoConexion.Conectado)
}


// --- EJERCICIO 3: companion object Fábrica de objetos ---

class Producto private constructor( // constructor privado: solo companion puede crear instancias
    val codigo: String,
    val nombre: String,
    val precio: Double,
    val categoria: String,
) {
    companion object {
        const val IMPUESTO = 0.18
        private var contador = 0

        // Factory method
        fun crear(nombre: String, precio: Double, categoria: String): Producto {
            contador++
            val codigo = "PROD-${contador.toString().padStart(4, '0')}"
            return Producto(codigo, nombre, precio, categoria)
        }

        fun totalProductosCreados() = contador

        // TODO: Agregar un método companion buscarPorCategoria(productos: List<Producto>, cat: String)
        // que retorne todos los productos de esa categoria
        fun buscarPorCategoria(productos: List<Producto>, cat: String): List<Producto> {
            return productos.filter { it.categoria.equals(cat, ignoreCase = true) }
        }
    }

    val precioConImpuesto: Double get() = precio * (1 + IMPUESTO)

    override fun toString() =
        "[$codigo] $nombre | RD$ %.2f (+ IVA: RD$ %.2f)".format(precio, precioConImpuesto)
}

fun ejecutarEjercicio3() {
    println("\n=== FÁBRICA DE PRODUCTOS ===")
    val p1 = Producto.crear("Samsung Galaxy A55", 22000.0, "Smartphones")
    val p2 = Producto.crear("Funda protectora", 850.0, "Accesorios")
    val p3 = Producto.crear("Audifonos Bluetooth", 3200.0, "Accesorios")

    val listaProductos = listOf(p1, p2, p3)
    listaProductos.forEach { println(it) }

    println("\nTotal de productos creados: ${Producto.totalProductosCreados()}")

    // Probando el TODO de búsqueda por categoría
    println("\n--- BUSCANDO PRODUCTOS EN CATEGORÍA 'Accesorios' ---")
    val accesorios = Producto.buscarPorCategoria(listaProductos, "Accesorios")
    accesorios.forEach { println(it) }
}


// --- FUNCIÓN PRINCIPAL (MAIN) ---

fun main() {
    ejecutarEjercicio1()
    ejecutarEjercicio2()
    ejecutarEjercicio3()
}