package com.example.pelotita_escalable

class Controles {

    // Direccion del movimiento horizontal
    var direccionX = 0f

    // Sensibilidad del movimiento
    var sensibilidad = 1f

    // Mover hacia la izquierda
    fun izquierda() {
        direccionX = -1f
    }

    // Mover hacia la derecha
    fun derecha() {
        direccionX = 1f
    }

    // Detener movimiento
    fun detener() {
        direccionX = 0f
    }

    // Aplicar movimiento a la pelota
    fun actualizar(pelota: Pelota) {

        pelota.velocidadX =
            direccionX * 400f * sensibilidad
    }
}
