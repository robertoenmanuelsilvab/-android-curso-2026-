package com.SilvaBoissard.holaandroid
fun clasificarNota(nota: Int): String = when {
    nota < 0 || nota > 100 -> "Nota inválida"
    nota >= 90 -> "Sobresaliente (A)"
    nota >= 80 -> "Muy Bueno (B)"
    nota >= 70 -> "Bueno (C)"
    nota >= 60 -> "Aprobado (D)"
    else -> "Reprobado (F)"
}


fun fizzBuzz() {
    for (i in 1..30) {

        val resultado = when {
            i % 15 == 0 -> "FizzBuzz"
            i % 3 == 0 -> "Fizz"
            i % 5 == 0 -> "Buzz"
            else -> "$i"
        }

        print("$resultado ")

        if (i % 10 == 0) {
            println()
        }
    }
}


fun tablaMultiplicar(n: Int) {
    println("\n=== Tabla del $n ===")

    for (i in 1..10) {
        println("$n x $i = ${n * i}")
    }
}


fun main() {

    // ==========================================
    // EJERCICIO 1 - val, var e inferencia
    // ==========================================

    val nombreCurso = "Programación Móvil I"
    val añoInicio: Int = 2026

    var calificacion: Double = 95.5
    calificacion = 88.0

    println("Curso: $nombreCurso, Año: $añoInicio")
    println("Calificación actual: ${calificacion * 0.3} (30%)")

    // TODO 1
    val nombreCompleto = "Roberto E. Silva Boissard"

    // TODO 2
    var edad = 21

    // TODO 3
    println("Me llamo $nombreCompleto y tengo $edad años")


    // ==========================================
    // EJERCICIO 2 - Clasificador de notas
    // ==========================================

    println("\n=== CLASIFICADOR DE NOTAS ===")

    val notas = listOf(100, 92, 85, 73, 61, 45, -5)

    for (nota in notas) {
        println("Nota $nota -> ${clasificarNota(nota)}")
    }


    // ==========================================
    // EJERCICIO 3 - FizzBuzz
    // ==========================================

    println("\n=== FIZZBUZZ ===")

    fizzBuzz()


    // ==========================================
    // TABLA DE MULTIPLICAR
    // ==========================================

    val num = readLine()?.toIntOrNull() ?: 1

    tablaMultiplicar(num)
}
