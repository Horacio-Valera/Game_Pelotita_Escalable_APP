package com.example.pelotita_escalable

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pelotita_escalable.ui.theme.Pelotita_EscalableTheme
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Pelotita_EscalableTheme {
                JuegoPelotita()
            }
        }
    }
}

@Composable
fun JuegoPelotita() {

    // Componentes del videojuego
    val fondoCiudad = remember { FondoCiudad() }
    val pelota = remember { Pelota() }
    val motor = remember { MotorJuego() }
    val plataformas = remember { Plataformas() }
    val edificio = remember { Edificio(plataformas) }
    val controles = remember { Controles() }
    val puntuacion = remember { Puntuacion() }
    val diablito = remember { Diablito() }
    // Variables de pantalla
    var anchoPantalla by remember { mutableFloatStateOf(0f) }
    var altoPantalla by remember { mutableFloatStateOf(0f) }

    var inicializado by remember { mutableStateOf(false) }
    var desplazamientoCamara by remember {
        mutableFloatStateOf(0f)
    }

    var puntuacionActual by remember {
        mutableIntStateOf(0)
    }

    // Actualizacion visual
    var frame by remember { mutableIntStateOf(0) }

    // Preparar el escenario
    fun iniciarJuego() {

        edificio.construir(
            anchoPantalla = anchoPantalla,
            alturaInicial = altoPantalla - 100f
        )

        val primera = plataformas.lista.first()

        pelota.posicion = Offset(
            primera.posicion.x + primera.ancho / 2f,
            primera.posicion.y - pelota.radio - 2f
        )

        pelota.velocidadX = 0f
        pelota.velocidadY = 0f

        diablito.iniciar(
            x = anchoPantalla / 2f,
            y = primera.posicion.y - diablito.radio
        )

        desplazamientoCamara = 0f
        puntuacion.reiniciar()
        puntuacionActual = 0

        inicializado = true
    }

    // Motor principal
    LaunchedEffect(inicializado) {

        if (!inicializado) return@LaunchedEffect

        var ultimoPisoAlcanzado = 0

        while (true) {

            delay (16.milliseconds)
            val tiempo = 0.016f

            val posicionAnteriorY = pelota.posicion.y

            // Actualizar movimiento
            controles.actualizar(pelota)

            motor.actualizarPelota(
                pelota,
                tiempo
            )

            plataformas.actualizar(
                anchoPantalla = anchoPantalla,
                deltaTiempo = tiempo
            )

            diablito.actualizar(
                anchoPantalla = anchoPantalla,
                deltaTiempo = tiempo,
                pelota = pelota
            )

            // Limitar movimiento horizontal
            pelota.posicion = pelota.posicion.copy(
                x = pelota.posicion.x.coerceIn(
                    pelota.radio,
                    anchoPantalla - pelota.radio
                )
            )

            // Detectar colisiones con plataformas
            for ((indice, plataforma) in
            plataformas.lista.withIndex()) {

                val limiteIzquierdo =
                    plataforma.posicion.x

                val limiteDerecho =
                    limiteIzquierdo + plataforma.ancho

                val tocaHorizontalmente =
                    pelota.posicion.x + pelota.radio >= limiteIzquierdo &&
                            pelota.posicion.x - pelota.radio <= limiteDerecho

                val cruzaPlataforma =
                    posicionAnteriorY + pelota.radio <=
                            plataforma.posicion.y &&
                            pelota.posicion.y + pelota.radio >=
                            plataforma.posicion.y

                if (
                    pelota.velocidadY > 0f &&
                    tocaHorizontalmente &&
                    cruzaPlataforma
                ) {

                    // Colocar pelota sobre la plataforma
                    pelota.posicion = pelota.posicion.copy(
                        y = plataforma.posicion.y - pelota.radio
                    )

                    // Ejecutar rebote
                    motor.rebotar(pelota)

                    // Actualizar puntuacion
                    if (indice > ultimoPisoAlcanzado) {

                        ultimoPisoAlcanzado = indice
                        puntuacion.superarPiso()

                        puntuacionActual =
                            puntuacion.obtenerPuntuacion()
                    }

                    break
                }
            }

            // La camara sigue a la pelota
            val posicionEnPantalla =
                pelota.posicion.y - desplazamientoCamara

            if (posicionEnPantalla < altoPantalla * 0.40f) {

                desplazamientoCamara =
                    pelota.posicion.y - altoPantalla * 0.40f
            }

            // Si la pelota cae, reiniciar partida
            if (
                pelota.posicion.y - desplazamientoCamara >
                altoPantalla + 200f
            ) {
                iniciarJuego()
                ultimoPisoAlcanzado = 0
            }

            // Solicitar nuevo dibujo
            frame++
        }
    }

    // Pantalla del juego
    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .onSizeChanged {

                    anchoPantalla = it.width.toFloat()
                    altoPantalla = it.height.toFloat()

                    if (!inicializado &&
                        anchoPantalla > 0f &&
                        altoPantalla > 0f
                    ) {
                        iniciarJuego()
                    }
                }
                .pointerInput(Unit) {

                    detectTapGestures(
                        onPress = { posicion ->

                            if (posicion.x < anchoPantalla / 2f) {
                                controles.izquierda()
                            } else {
                                controles.derecha()
                            }

                            tryAwaitRelease()

                            controles.detener()
                        }
                    )
                }
        ) {

            // Leer el contador para actualizar el dibujo

            // Fondo
            drawRect(
                color = Color(0xFF17243A),
                size = size
            )
            fondoCiudad.dibujar(
                canvas = this,
                desplazamientoCamara = desplazamientoCamara
            )

            // Dibujar plataformas
            plataformas.lista.forEach { plataforma ->

                val yPantalla =
                    plataforma.posicion.y - desplazamientoCamara

                if (
                    yPantalla > -40f &&
                    yPantalla < size.height
                ) {

                    drawRect(
                        color = plataforma.color,
                        topLeft = Offset(
                            plataforma.posicion.x,
                            yPantalla
                        ),
                        size = Size(
                            plataforma.ancho,
                            plataforma.alto
                        )
                    )
                }
            }

            // Dibujar diablito

            if (inicializado) {
                val centroDiablito = Offset(
                    diablito.posicion.x,
                    diablito.posicion.y - desplazamientoCamara
                )

                // Cuerpo rojo del diablito.
                drawCircle(
                    color = Color(0xFFE53935),
                    radius = diablito.radio,
                    center = centroDiablito
                )

                // Cuernitos.
                drawLine(
                    color = Color(0xFFFF5252),
                    start = Offset(centroDiablito.x - 13f, centroDiablito.y - 16f),
                    end = Offset(centroDiablito.x - 19f, centroDiablito.y - 29f),
                    strokeWidth = 5f
                )

                drawLine(
                    color = Color(0xFFFF5252),
                    start = Offset(centroDiablito.x + 13f, centroDiablito.y - 16f),
                    end = Offset(centroDiablito.x + 19f, centroDiablito.y - 29f),
                    strokeWidth = 5f
                )

                // Ojos blancos.
                drawCircle(
                    color = Color.White,
                    radius = 4f,
                    center = Offset(centroDiablito.x - 8f, centroDiablito.y - 4f)
                )

                drawCircle(
                    color = Color.White,
                    radius = 4f,
                    center = Offset(centroDiablito.x + 8f, centroDiablito.y - 4f)
                )
            }
                // Dibujar pelota
            if (inicializado) {

                val centro = Offset(
                    pelota.posicion.x,
                    pelota.posicion.y - desplazamientoCamara
                )

                drawCircle(
                    color = pelota.color,
                    radius = pelota.radio,
                    center = centro
                )

                // Brillo
                drawCircle(
                    color = Color.White,
                    radius = 6f,
                    center = Offset(
                        centro.x - 8f,
                        centro.y - 8f
                    )
                )
            }
        }

        // Titulo
        Text(
            text = "PELOTITA ESCALABLE",
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 35.dp)
        )

        // Puntuacion
        Text(
            text = "Pisos: $puntuacionActual",
            color = Color(0xFFFFC107),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(20.dp)
        )

        // Instrucciones
        Text(
            text = "Toca izquierda o derecha para mover",
            color = Color.White,
            fontSize = 13.sp,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 25.dp)
        )
    }
}

