package com.example.pelotita_escalable

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color

data class Pelota(

    // Posicion de la pelota
    var posicion: Offset = Offset(0f, 0f),

    // Velocidad horizontal y vertical
    var velocidadX: Float = 0f,
    var velocidadY: Float = 0f,

    // Caracteristicas visuales
    val radio: Float = 25f,
    val color: Color = Color(0xFFFFC107)

)
