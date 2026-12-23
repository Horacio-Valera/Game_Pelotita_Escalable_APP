
package com.example.pelotita_escalable

import androidx.compose.ui.geometry.Offset

class Diablito {

    var posicion = Offset(0f, 0f)
    var velocidad = 180f
    var direccion = 1f
    var radio = 25f

    fun iniciar(x: Float, y: Float) {
        posicion = Offset(x, y)
        direccion = 1f
    }

    fun actualizar(
        anchoPantalla: Float,
        deltaTiempo: Float,
        pelota: Pelota
    ) {
        // El diablito intenta correr en el sentido
        // horizontal de la pelotita.
        if (pelota.velocidadX != 0f) {
            direccion = if (pelota.velocidadX > 0f) 1f else -1f
        }

        posicion = posicion.copy(
            x = posicion.x + velocidad * direccion * deltaTiempo
        )

        // No puede salir de los extremos de la pantalla.
        if (posicion.x >= anchoPantalla - radio) {
            posicion = posicion.copy(x = anchoPantalla - radio)
            direccion = -1f
        }

        if (posicion.x <= radio) {
            posicion = posicion.copy(x = radio)
            direccion = 1f
        }
    }
}
