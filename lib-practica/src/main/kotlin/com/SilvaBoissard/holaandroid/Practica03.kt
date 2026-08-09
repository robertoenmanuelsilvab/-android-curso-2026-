package com.SilvaBoissard.holaandroid
// ==========================================
// EJERCICIO 1 - NULL SAFETY
// ==========================================

data class ResultadoValidacion(
    val esValido: Boolean,
    val mensaje: String
)

fun validarUsuario(nombre: String?, email: String?): ResultadoValidacion {

    // Safe-call (?.)
    val nombreLimpio = nombre?.trim()

    // Elvis (?:)
    val longitudNombre = nombreLimpio?.length ?: 0

    if (longitudNombre < 3) {
        return ResultadoValidacion(
            false,
            "Nombre muy corto o vacío"
        )
    }

    // Validar email
    val emailValido = email?.contains('@') ?: false

    if (!emailValido) {
        return ResultadoValidacion(
            false,
            "Email inválido"
        )
    }

    return ResultadoValidacion(
        true,
        "Usuario '$nombreLimpio' registrado correctamente"
    )
}


// ==========================================
// EJERCICIO 2 - ANÁLISIS DE NOTAS
// ==========================================

fun analizarNotas(notas: List<Int>) {

    if (notas.isEmpty()) {
        println("Sin datos")
        return
    }

    val promedio = notas.average()

    val aprobados = notas.filter {
        it >= 70
    }

    val reprobados = notas.filter {
        it < 70
    }

    val ordenadas = notas.sortedByDescending {
        it
    }

    val mayor = ordenadas.first()
    val menor = ordenadas.last()

    println("Total estudiantes : ${notas.size}")
    println("Promedio : %.2f".format(promedio))
    println("Aprobados : ${aprobados.size}")
    println("Reprobados : ${reprobados.size}")
    println("Nota más alta : $mayor")
    println("Nota más baja : $menor")

    // TODO: notas aprobadas ordenadas de mayor a menor
    val aprobadosOrdenados = aprobados.sortedByDescending {
        it
    }

    println("Notas aprobadas : $aprobadosOrdenados")

    // TODO: porcentaje de aprobados
    val porcentajeAprobados =
        (aprobados.size.toDouble() / notas.size) * 100

    println("Porcentaje de aprobados : %.2f%%".format(porcentajeAprobados))
}


// ==========================================
// EJERCICIO 3 - MAP Y GROUPBY
// ==========================================

fun analizarEstudiantes() {

    val estudiantes = mapOf(
        "Ana López" to 92,
        "Carlos Ruiz" to 65,
        "María Díaz" to 88,
        "Pedro Soto" to 55,
        "Laura Vega" to 75,
        "Juan Torres" to 48,
        "Sofía Reyes" to 91
    )

    // Agrupar estudiantes por categoría
    val grupos = estudiantes.entries.groupBy { (_, nota) ->

        when {
            nota >= 90 -> "Sobresaliente"
            nota >= 70 -> "Aprobado"
            else -> "Reprobado"
        }
    }

    grupos.forEach { (categoria, lista) ->

        println("\n$categoria:")

        lista.forEach { (nombre, nota) ->
            println(" - $nombre: $nota")
        }
    }

    // TODO: cantidad de estudiantes por categoría
    println("\nCantidad por categoría:")

    grupos.forEach { (categoria, lista) ->
        println("$categoria: ${lista.size}")
    }

    // TODO: estudiante con la nota más alta
    val mejorEstudiante = estudiantes.maxByOrNull {
        it.value
    }

    if (mejorEstudiante != null) {
        println(
            "\nNota más alta: " +
                    "${mejorEstudiante.key} - ${mejorEstudiante.value}"
        )
    }
}


// ==========================================
// MAIN
// ==========================================

fun main() {

    // ==========================================
    // EJERCICIO 1
    // ==========================================

    println("========== EJERCICIO 1 ==========")

    val casos = listOf(
        Pair(null, "test@mail.com"),
        Pair("Ana", null),
        Pair("Bo", "noesmail"),
        Pair("Carlos Pérez", "carlos@ejemplo.com")
    )

    casos.forEach { (nombre, email) ->

        val resultado = validarUsuario(nombre, email)

        println(
            "[${if (resultado.esValido) "OK" else "ERROR"}] " +
                    resultado.mensaje
        )
    }


    // ==========================================
    // EJERCICIO 2
    // ==========================================

    println("\n========== EJERCICIO 2 ==========")

    val notas = mutableListOf(
        85, 92, 61, 78, 45,
        90, 73, 55, 88, 67
    )

    analizarNotas(notas)

    // Agregar nuevas notas
    notas.addAll(
        listOf(95, 40, 82)
    )

    println("\n--- Con nuevas notas ---")

    analizarNotas(notas)


    // ==========================================
    // EJERCICIO 3
    // ==========================================

    println("\n========== EJERCICIO 3 ==========")

    analizarEstudiantes()
}
