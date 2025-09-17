package com.ifcd61.ellaboratoriodekotlin

/**
 * Project: El Laboratorio de Kotlin
 * From: com.ifcd61.ellaboratoriodekotlin
 * Created by: rafaelmartin
 * On: 16/9/25 at 10:38
 * All rights reserved 2025.
 *
 * All Programs:
 *
 */
// EscapeRoom.kt - Plantilla para estudiantes (Kotlin consola)

import kotlin.system.exitProcess

// Inventario global (lista mutable)
val inventario: MutableList<String> = mutableListOf()

fun main() {
    println("=== ESCAPE ROOM: El Laboratorio Kotlin ===")
    println("Resuelve 6 salas. Responde por consola. ¡Suerte!\n")

    val salas: List<() -> Boolean> = listOf(
        ::sala1VariablesYComparadores,
        ::sala2WhenBasico,
        ::sala3BuclesBreakContinue,
        ::sala4TryCatch,
        ::sala5Listas,
        ::sala6Final
    )

    for ((i, sala) in salas.withIndex()) {
        println("\n-- Sala ${i+1} --")
        val ok = sala()
        if (!ok) {
            println("Fallas la sala ${i+1}. Vuelve a intentarlo.")
            exitProcess(0)
        }
    }

    println("\n ¡Has escapado!")
}

// Utilidad: pedir un Int con reintento, usando try/catch y continue
fun pedirInt(pregunta: String): Int {
    while (true) {
        print("$pregunta ")
        val entrada = readLine()
        try {
            // TODO (Excepciones): convierte 'entrada' a Int y devuélvelo.
            // Pista: usa 'return entrada!!.trim().toInt()'
            // Si falla, debe ir al catch y volver a preguntar (continue).
            return entrada!!.trim().toInt()
        } catch (e: NumberFormatException) {
            println(" Se debe escribir un número válido.")
            // TODO (Bucles): vuelve a pedir con 'continue'
            continue
        }
    }
}

// SALA 1: variables, comparadores, if/else
fun sala1VariablesYComparadores(): Boolean {
    println("Un panel muestra: a = 7, b = 3. Se abre la puerta si:")
    println(" - El producto de a y b es 21")
    println(" - y a es mayor que b")

    val a = 7
    val b = 3

    // TODO (Variables/Comparadores): establece 'desbloquea' a true SOLO si se cumplen las 2 condiciones.

    var desbloquea = false

    if ((a * b == 21) && (a > b)){
        desbloquea = true
    }

    if (desbloquea) {
        println(" Se abre la puerta.")
        return true
    } else {
        println(" Condición incorrecta.")
        return false
    }
}

// SALA 2: when + if/else
fun sala2WhenBasico(): Boolean {
    println("En el pasillo hay varias puertas de colores: rojo, verde, azul.")
    print("Escribe un color para seguir: ")

    val color = readLine()?.lowercase()?.trim() ?: ""

    // TODO (when): completa para devolver true SOLO si eliges el color 'verde'.
    // Muestra un mensaje distinto para 'rojo' y 'azul'. Para cualquier otra cosa, indica error.
    when (color) {
        // ejemplo:
         "verde" -> { println("Camino correcto."); return true }
         "rojo" ->  { println("Puerta cerrada.") }
         "azul" ->  { println("Hay un muro.") }
         else ->    { println("Color incorrecto.") }
    }

    return false
}

// SALA 3: bucle while, continue y break
fun sala3BuclesBreakContinue(): Boolean {
    println("Caja fuerte (número secreto de 0 a 9). Tienes 5 intentos.")
    val secreto = 4
    var intentos = 5
    var exito = false

    while (intentos > 0) {
        val n = pedirInt("Introduce un número (0-9):")

        // TODO (Comparadores + continue): si n está fuera de 0..9, avisa y CONTINÚA sin gastar intento.
        // Pista: usa 'continue'
        if (n < 0 || n > 9) {
            println("¡Fuera de rango!")
            intentos--
            continue

        }

        if (n == secreto) {
            println("¡Abierta!")
            exito = true
            // TODO (break): sal del bucle al acertar.
            break
        } else if (n < secreto) {
            println("Pista: es MAYOR.")
            intentos--
        } else {
            println("Pista: es MENOR.")
            intentos--
        }
        println("Intentos restantes: $intentos")
    }
    return exito
}

// SALA 4: try/catch (ArithmeticException)
fun sala4TryCatch(): Boolean {
    println("Terminal: divide 100 entre un número para obtener la clave.")
    val d = pedirInt("Escribe el divisor:")

    // TODO (try/catch): intenta calcular 100 / d.
    // Si d == 0 captura ArithmeticException y devuelve false (fallo de la sala).
    // Si todo va bien, muestra el resultado y devuelve true.
    // Pista: println(100 / d)

    return try {
        val res = 100 / d
        println("Resultado = $res")
        true
    } catch (e: ArithmeticException) {
        println("No se puede dividir entre cero")
        false
    }


}

// SALA 5: listas (inmutable y mutable)
fun sala5Listas(): Boolean {
    println("Mesa con objetos. Necesitas: llave, tarjeta, cable.")
    val requeridos: List<String> = listOf("llave", "tarjeta", "cable") // solo lectura

    println("Escribe objetos separados por comas para añadir al inventario (ej: llave, cable):")
    val entrada = readLine() ?: ""
    val objetos = entrada.split(",").map { it.trim().lowercase() }

    // TODO (MutableList): añade todos los 'objetos' al 'inventario' global.
    // Pista: inventario.addAll(objetos)
    inventario.addAll(objetos)
    println("Tu inventario: $inventario")

    // TODO (List + comparadores/if): si el inventario contiene TODOS los 'requeridos', devuelve true. Si no, false.
    // Pista: inventario.containsAll(requeridos)

    return if (inventario.containsAll(requeridos)){
        println("Tiene todo lo necesario")
        true
    } else {
        val faltan = requeridos.filter { it in inventario }
        println("Aún faltan : $faltan")
        false
    }
}

// SALA 6: when con rangos y comparadores
fun sala6Final(): Boolean {
    println("Puerta final: introduce una clave numérica de 1 a 100.")
    val clave = pedirInt("Clave:")

    // TODO (when + rangos): usa when(clave) y rangos 1..30, 31..60, 61..100.
    // - Si está en 31..60 y además es múltiplo de 5, éxito (true).
    // - En otros casos, fallo (false).
    // Pistas: 'in 31..60', 'clave % 5 == 0'

    when (clave){
        in 31..60 -> {
            if ( clave % 5 == 0) {
                println("Clave válida la salida está abierta...")
                return true
            } else {
                println("Debe ser múltiplo de 5")
            }
        }
        in 1..30, in 60..100 -> println("Rango incorrecto para la clave final")
        else -> println("Fuera de rango")
    }
        return false
}
