package com.SilvaBoissard.holaandroid
// ==========================================
// EJERCICIO 1 - PARÁMETROS NOMBRADOS
// Y VALORES POR DEFECTO
// ==========================================

fun generarRecibo(
    nombreCliente: String,
    monto: Double,
    descuento: Double = 0.0,
    impuesto: Double = 0.18,
    moneda: String = "DOP"
): String {

    val subtotal = monto - (monto * descuento)
    val impuestoVal = subtotal * impuesto
    val total = subtotal + impuestoVal

    return """
        ===========================
        RECIBO — $moneda
        ===========================
        Cliente : $nombreCliente
        Monto original : %.2f
        Descuento : %.2f%%
        Subtotal : %.2f
        Impuesto : %.2f%%
        Impuesto aplicado : %.2f
        TOTAL : %.2f
        ===========================
    """.trimIndent().format(
        monto,
        descuento * 100,
        subtotal,
        impuesto * 100,
        impuestoVal,
        total
    )
}


// ==========================================
// EJERCICIO 2 - FUNCIONES DE EXTENSIÓN
// ==========================================

// Extensión para verificar email
fun String.esEmail(): Boolean =
    contains('@') && contains('.')


// Extensión para convertir a título
fun String.aTitulo(): String =
    split(' ').joinToString(" ") {
        it.replaceFirstChar { c ->
            c.uppercase()
        }
    }


// Extensión para ocultar los primeros 12 dígitos
fun String.mascararTarjeta(): String {

    if (length < 16) {
        return this
    }

    return "*".repeat(12) + takeLast(4)
}


// Extensión para calcular promedio
fun List<Int>.promedio(): Double =
    if (isEmpty()) {
        0.0
    } else {
        sum().toDouble() / size
    }


// Extensión para obtener aprobados
fun List<Int>.aprobados(): List<Int> =
    filter { it >= 70 }


// Extensión para mostrar estadísticas
fun List<Int>.estadisticas() {

    if (isEmpty()) {
        println("No hay notas")
        return
    }

    val minimo = minOrNull() ?: 0
    val maximo = maxOrNull() ?: 0
    val promedio = promedio()

    println("Nota mínima : $minimo")
    println("Nota máxima : $maximo")
    println("Promedio : %.2f".format(promedio))
}


// ==========================================
// EJERCICIO 3 - FUNCIONES DE ORDEN SUPERIOR
// Y LAMBDAS
// ==========================================

data class Pedido(
    val id: Int,
    var producto: String,
    var precio: Double,
    var activo: Boolean = true
)


// Función de orden superior
fun filtrarPedidos(
    pedidos: List<Pedido>,
    criterio: (Pedido) -> Boolean
): List<Pedido> {

    return pedidos.filter(criterio)
}


// ==========================================
// MAIN
// ==========================================

fun main() {

    // ==========================================
    // EJERCICIO 1
    // ==========================================

    println("========== EJERCICIO 1 ==========")

    println(
        generarRecibo(
            nombreCliente = "Ana López",
            monto = 1500.0,
            descuento = 0.10
        )
    )

    println(
        generarRecibo(
            "Pedro Ruiz",
            2800.0
        )
    )

    println(
        generarRecibo(
            monto = 500.0,
            nombreCliente = "Empresa ABC",
            moneda = "USD",
            impuesto = 0.0
        )
    )


    // ==========================================
    // EJERCICIO 2
    // ==========================================

    println("\n========== EJERCICIO 2 ==========")

    println(
        "test@mail.com".esEmail()
    )

    println(
        "noesmail".esEmail()
    )

    println(
        "programacion movil".aTitulo()
    )

    println(
        "1234567890123456".mascararTarjeta()
    )

    val notas = listOf(
        85, 92, 61, 78, 45, 90
    )

    println(
        "Promedio: ${notas.promedio()}"
    )

    println(
        "Aprobados: ${notas.aprobados()}"
    )

    notas.estadisticas()


    // ==========================================
    // EJERCICIO 3
    // ==========================================

    println("\n========== EJERCICIO 3 ==========")

    // apply
    val p1 = Pedido(
        1,
        "",
        0.0
    ).apply {
        producto = "Smartphone"
        precio = 25000.0
    }

    val pedidos = listOf(
        p1,
        Pedido(2, "Audífonos", 1800.0),
        Pedido(3, "Tablet", 18000.0, activo = false),
        Pedido(4, "Cargador", 850.0)
    )


    // Lambda: pedidos activos
    val activos = filtrarPedidos(pedidos) {
        it.activo
    }


    // Lambda: pedidos caros
    val caros = filtrarPedidos(pedidos) {
        it.precio > 5000.0 && it.activo
    }


    // Lambda: pedidos económicos
    val economicos = filtrarPedidos(pedidos) {
        it.precio <= 2000.0
    }


    println(
        "Pedidos activos: ${activos.size}"
    )

    println(
        "Pedidos caros: ${caros.map { it.producto }}"
    )

    println(
        "Pedidos económicos: ${economicos.map { it.producto }}"
    )


    // also
    val resumen = pedidos
        .filter { it.activo }
        .map { it.precio }
        .also {
            println("Precios activos: $it")
        }
        .sum()

    println(
        "Total activos: $%.2f".format(resumen)
    )


    // let
    pedidos
        .maxByOrNull { it.precio }
        ?.let {
            println(
                "Producto más caro: ${it.producto} - ${it.precio}"
            )
        }
}
