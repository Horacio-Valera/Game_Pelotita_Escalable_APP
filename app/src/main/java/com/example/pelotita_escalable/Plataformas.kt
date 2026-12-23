
package com.example.pelotita_escalable

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color

data class Plataforma(
    // Posición de la plataforma
    var posicion: Offset,

    // Dimensiones
    val ancho: Float,
    val alto: Float,

    // Apariencia
    val color: Color = Color(0xFF4CAF50),

    // Velocidad horizontal: 0 significa que permanece fija.
    var velocidadX: Float = 0f
)

class Plataformas {
    val lista = mutableListOf<Plataforma>()

    // Agregar una plataforma
    fun agregar(
        x: Float,
        y: Float,
        ancho: Float,
        alto: Float,
        velocidadX: Float = 0f
    ) {
        lista.add(
            Plataforma(
                posicion = Offset(x, y),
                ancho = ancho,
                alto = alto,
                velocidadX = velocidadX
            )
        )
    }

    // Actualizar el movimiento de las plataformas
    fun actualizar(
        anchoPantalla: Float,
        deltaTiempo: Float
    ) {
        for (plataforma in lista) {

            // Las plataformas con velocidad cero permanecen fijas.
            if (plataforma.velocidadX == 0f) continue

            val nuevoX = plataforma.posicion.x +
                    plataforma.velocidadX * deltaTiempo

            plataforma.posicion = plataforma.posicion.copy(
                x = nuevoX
            )

            // Rebote en el extremo derecho.
            if (plataforma.posicion.x + plataforma.ancho >= anchoPantalla) {
                plataforma.posicion = plataforma.posicion.copy(
                    x = anchoPantalla - plataforma.ancho
                )
                plataforma.velocidadX = -kotlin.math.abs(plataforma.velocidadX)
            }

            // Rebote en el extremo izquierdo.
            if (plataforma.posicion.x <= 0f) {
                plataforma.posicion = plataforma.posicion.copy(x = 0f)
                plataforma.velocidadX = kotlin.math.abs(plataforma.velocidadX)
            }
        }
    }

    // Eliminar todas las plataformas
    fun limpiar() {
        lista.clear()
    }
}
