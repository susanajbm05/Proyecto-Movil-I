package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dummyjsonapp.R
import com.example.dummyjsonapp.data.remote.ApiClient
import com.example.dummyjsonapp.data.remote.LoginRequest
import com.example.dummyjsonapp.data.remote.RegisterRequest
import java.io.IOException
import kotlinx.coroutines.launch
import kotlinx.serialization.SerializationException
import retrofit2.HttpException

private val Vino = Color(0xFF641A32)
private val Crema = Color(0xFFFFF8EF)
private val RosaBorde = Color(0xFFA66E7E)
private val Texto = Color(0xFF34272B)

@Composable
fun AuthScreen(
    onBack: () -> Unit,
    onSignedIn: (String, Int?) -> Unit,
    forCheckout: Boolean = false
) {
    var crearCuenta by rememberSaveable(forCheckout) { mutableStateOf(forCheckout) }
    var nombre by rememberSaveable { mutableStateOf("") }
    var apellido by rememberSaveable { mutableStateOf("") }
    var usuario by rememberSaveable { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var mostrarContrasena by remember { mutableStateOf(false) }
    var cargando by remember { mutableStateOf(false) }
    var mensaje by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()
    val focus = LocalFocusManager.current
    val formaCampo = RoundedCornerShape(12.dp)
    val coloresCampo = OutlinedTextFieldDefaults.colors(
        focusedTextColor = Texto,
        unfocusedTextColor = Texto,
        focusedBorderColor = Vino,
        unfocusedBorderColor = RosaBorde,
        focusedLabelColor = Vino,
        unfocusedLabelColor = Texto,
        cursorColor = Vino
    )

    val datosCompletos = if (crearCuenta) {
        nombre.isNotBlank() && apellido.isNotBlank()
    } else {
        usuario.isNotBlank() && contrasena.isNotBlank()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Crema)
            .imePadding()
            .verticalScroll(rememberScrollState())
    ) {
        Box(
            modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "DummyJSON",
                color = Vino,
                fontFamily = FontFamily.Serif,
                fontSize = 25.sp,
                fontWeight = FontWeight.SemiBold
            )

            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .padding(start = 8.dp)
                    .semantics { contentDescription = "Volver" }
            ) {
                Text(
                    text = "←",
                    color = Vino,
                    fontSize = 26.sp,
                    modifier = Modifier.clearAndSetSemantics { }
                )
            }
        }

        Box(modifier = Modifier.fillMaxWidth().height(286.dp)) {
            Image(
                painter = painterResource(R.drawable.auth_hero),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .fillMaxWidth()
                    .height(22.dp)
                    .background(
                        color = Crema,
                        shape = RoundedCornerShape(
                            topStart = 24.dp,
                            topEnd = 24.dp
                        )
                    )
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 24.dp, end = 24.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = when {
                    crearCuenta && forCheckout -> "Crea tu cuenta para comprar"
                    crearCuenta -> "Crea tu cuenta"
                    forCheckout -> "Ingresa para completar tu compra"
                    else -> "Mi cuenta"
                },
                color = Vino,
                fontFamily = FontFamily.Serif,
                fontSize = 34.sp,
                lineHeight = 40.sp,
                fontWeight = FontWeight.SemiBold
            )

            if (crearCuenta) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !cargando,
                    shape = formaCampo,
                    colors = coloresCampo
                )

                OutlinedTextField(
                    value = apellido,
                    onValueChange = { apellido = it },
                    label = { Text("Apellido") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !cargando,
                    shape = formaCampo,
                    colors = coloresCampo
                )

                Text(
                    text = "Registro de demostración.",
                    color = Texto,
                    fontSize = 13.sp
                )
            } else {
                OutlinedTextField(
                    value = usuario,
                    onValueChange = { usuario = it },
                    label = { Text("Usuario") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !cargando,
                    shape = formaCampo,
                    colors = coloresCampo
                )

                OutlinedTextField(
                    value = contrasena,
                    onValueChange = { contrasena = it },
                    label = { Text("Contraseña") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !cargando,
                    shape = formaCampo,
                    colors = coloresCampo,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password
                    ),
                    visualTransformation = if (mostrarContrasena) {
                        VisualTransformation.None
                    } else {
                        PasswordVisualTransformation()
                    },
                    trailingIcon = {
                        IconButton(
                            onClick = { mostrarContrasena = !mostrarContrasena },
                            modifier = Modifier.semantics {
                                contentDescription = if (mostrarContrasena) {
                                    "Ocultar contraseña"
                                } else {
                                    "Mostrar contraseña"
                                }
                            }
                        ) {
                            IconoOjo(visible = mostrarContrasena)
                        }
                    }
                )
            }

            Button(
                onClick = {
                    val registrando = crearCuenta
                    focus.clearFocus()
                    mensaje = ""
                    cargando = true

                    scope.launch {
                        try {
                            var usuarioId: Int? = null

                            val nombreMostrado = if (registrando) {
                                val respuesta = ApiClient.auth.register(
                                    RegisterRequest(nombre.trim(), apellido.trim())
                                )
                                "${respuesta.firstName} ${respuesta.lastName}"
                            } else {
                                val respuesta = ApiClient.auth.login(
                                    LoginRequest(usuario.trim(), contrasena)
                                )
                                usuarioId = respuesta.id
                                "${respuesta.firstName} ${respuesta.lastName}"
                            }

                            contrasena = ""
                            mostrarContrasena = false
                            onSignedIn(nombreMostrado, usuarioId)
                        } catch (error: HttpException) {
                            mensaje = when {
                                registrando -> "No se pudo crear la cuenta. Intenta de nuevo."
                                error.code() in listOf(400, 401) -> "Revisa tu usuario y contraseña."
                                else -> "No se pudo iniciar sesión. Intenta de nuevo."
                            }
                        } catch (_: IOException) {
                            mensaje = "No se pudo conectar. Revisa tu conexión."
                        } catch (_: SerializationException) {
                            mensaje = "La API devolvió una respuesta inesperada."
                        } finally {
                            cargando = false
                        }
                    }
                },
                enabled = !cargando && datosCompletos,
                modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Vino,
                    contentColor = Color.White,
                    disabledContainerColor = Color(0xFF885466),
                    disabledContentColor = Color.White
                )
            ) {
                Text(
                    text = when {
                        cargando && crearCuenta -> "Creando cuenta…"
                        cargando -> "Ingresando…"
                        crearCuenta && forCheckout -> "Crear cuenta y continuar"
                        crearCuenta -> "Crear cuenta"
                        forCheckout -> "Ingresar y continuar"
                        else -> "Ingresar"
                    },
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            TextButton(
                onClick = {
                    crearCuenta = !crearCuenta
                    contrasena = ""
                    mostrarContrasena = false
                    mensaje = ""
                },
                enabled = !cargando,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text(
                    text = if (crearCuenta) "Ya tengo cuenta" else "Crear cuenta",
                    color = Vino
                )
            }

            if (mensaje.isNotEmpty()) {
                Text(
                    text = mensaje,
                    color = Vino,
                    modifier = Modifier.semantics {
                        liveRegion = LiveRegionMode.Polite
                    }
                )
            }
        }
    }
}

@Composable
private fun IconoOjo(visible: Boolean) {
    Canvas(modifier = Modifier.size(24.dp)) {
        val w = size.width
        val h = size.height
        val ojo = Path().apply {
            moveTo(w * 0.1f, h * 0.5f)
            cubicTo(w * 0.32f, h * 0.15f, w * 0.68f, h * 0.15f, w * 0.9f, h * 0.5f)
            cubicTo(w * 0.68f, h * 0.85f, w * 0.32f, h * 0.85f, w * 0.1f, h * 0.5f)
            close()
        }

        drawPath(ojo, Vino, style = Stroke(width = 1.8.dp.toPx()))
        drawCircle(Vino, radius = w * 0.12f, center = center)

        if (visible) {
            drawLine(
                color = Vino,
                start = Offset(w * 0.18f, h * 0.18f),
                end = Offset(w * 0.82f, h * 0.82f),
                strokeWidth = 2.dp.toPx()
            )
        }
    }
}