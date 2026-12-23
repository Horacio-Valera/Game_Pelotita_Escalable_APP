package com.example.pelotita_escalable

class MotorJuego {
    var gravedad = 8000f
    var fuerzaRebote = -2000f
    var velocidadMovimiento = 8000f

    fun actualizarPelota(pelota: Pelota, deltaTiempo: Float) {
        pelota.velocidadY += gravedad * deltaTiempo

        pelota.posicion = pelota.posicion.copy(
            x = pelota.posicion.x + pelota.velocidadX * deltaTiempo
        )

        pelota.posicion = pelota.posicion.copy(
            y = pelota.posicion.y + pelota.velocidadY * deltaTiempo
        )
    }

    fun rebotar(pelota: Pelota) {
        pelota.velocidadY = fuerzaRebote
    }
}
