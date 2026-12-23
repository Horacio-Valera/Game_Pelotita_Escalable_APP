package com.example.pelotita_escalable

class Puntuacion {

    // Pisos superados
    var pisosSuperados = 0
        private set

    // Record del jugador
    var record = 0
        private set

    // Actualizar puntuacion
    fun superarPiso() {

        pisosSuperados++

        if (pisosSuperados > record) {
            record = pisosSuperados
        }
    }

    // Reiniciar partida
    fun reiniciar() {
        pisosSuperados = 0
    }

    // Obtener puntuacion actual
    fun obtenerPuntuacion(): Int {
        return pisosSuperados
    }
}
