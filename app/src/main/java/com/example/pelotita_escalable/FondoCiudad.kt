package com.example.pelotita_escalable

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope

class FondoCiudad {

    private data class Edificio(
        val x: Float,
        val ancho: Float,
        val alto: Float,
        val color: Color
    )

    private val edificios = listOf(
        Edificio(15f, 85f, 310f, Color(0xFF111E32)),
        Edificio(110f, 110f, 230f, Color(0xFF132138)),
        Edificio(235f, 75f, 360f, Color(0xFF101D31)),
        Edificio(320f, 120f, 270f, Color(0xFF14233A)),
        Edificio(455f, 95f, 390f, Color(0xFF111F34)),
        Edificio(560f, 115f, 250f, Color(0xFF142239)),
        Edificio(685f, 90f, 340f, Color(0xFF101D31)),
        Edificio(785f, 120f, 280f, Color(0xFF132138))
    )

    fun dibujar(
        canvas: DrawScope,
        desplazamientoCamara: Float
    ) {
        with(canvas) {

            // Movimiento lento para crear profundidad.
            val parallax = desplazamientoCamara * 0.25f

            edificios.forEach { edificio ->

                val x = edificio.x
                val y = size.height -
                        edificio.alto + parallax % 500f

                // Cuerpo del edificio.
                drawRect(
                    color = edificio.color,
                    topLeft = Offset(x, y),
                    size = Size(
                        edificio.ancho,
                        edificio.alto
                    )
                )

                // Ventanas discretas.
                val columnas = 3
                val filas = 7

                for (fila in 0 until filas) {
                    for (columna in 0 until columnas) {

                        val ventanaX =
                            x + 15f + columna * 24f

                        val ventanaY =
                            y + 25f + fila * 38f

                        drawRect(
                            color = Color(0xFF263750),
                            topLeft = Offset(
                                ventanaX,
                                ventanaY
                            ),
                            size = Size(9f, 15f)
                        )
                    }
                }
            }
        }
    }
}
