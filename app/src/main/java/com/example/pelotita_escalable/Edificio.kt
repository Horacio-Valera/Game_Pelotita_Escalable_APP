
package com.example.pelotita_escalable

import kotlin.random.Random

class Edificio(
    private val plataformas: Plataformas
) {
    var distanciaEntrePisos = 150f
    var cantidadPisos = 20

    fun construir(anchoPantalla: Float, alturaInicial: Float) {
        plataformas.limpiar()

        // Primera plataforma: piso continuo de seguridad.
        plataformas.agregar(
            x = 0f,
            y = alturaInicial - 60f,
            ancho = anchoPantalla,
            alto = 22f
        )

        // Distribución inicial de tamaños.
        val tamanos = mutableListOf<Float>()

        repeat(12) { tamanos.add(150f) }
        repeat(3) { tamanos.add(90f) }
        repeat(5) { tamanos.add(210f) }

        tamanos.shuffle()

        // Cuatro plataformas tendrán movimiento horizontal.
        val plataformasMoviles = (0 until cantidadPisos - 1)
            .shuffled()
            .take(8)
            .toSet()

        var xAnterior = anchoPantalla / 2f

        for (i in 1 until cantidadPisos) {

            val ancho = tamanos[i - 1]

            // Variamos la posición sin alejarnos demasiado
            // de la plataforma anterior.
            val margen = 25f
            val maxX = (anchoPantalla - ancho).coerceAtLeast(0f)

            val desplazamientoMaximo = 100f

            val minimo = (xAnterior - desplazamientoMaximo)
                .coerceIn(0f, maxX)

            val maximo = (xAnterior + desplazamientoMaximo)
                .coerceIn(0f, maxX)

            val x = if (maximo > minimo) {
                Random.nextFloat() * (maximo - minimo) + minimo
            } else {
                maxX / 2f
            }

            xAnterior = x

            // Algunas plataformas se desplazarán.
            val velocidad = if (i - 1 in plataformasMoviles) {
                if (Random.nextBoolean()) 130f else -130f
            } else {
                0f
            }

            val y = alturaInicial - 60f - (i * distanciaEntrePisos)

            plataformas.agregar(
                x = x,
                y = y,
                ancho = ancho,
                alto = 22f,
                velocidadX = velocidad
            )
        }
    }
}
