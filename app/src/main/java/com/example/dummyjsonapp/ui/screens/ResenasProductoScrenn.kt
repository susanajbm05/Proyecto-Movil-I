package com.example.dummyjsonapp.ui.screens

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import org.json.JSONArray
import org.json.JSONObject

@Composable
internal fun ResenasProducto(producto: BeautyProductItem) {
    val preferencias = LocalContext.current.getSharedPreferences(
        "resenas_productos",
        Context.MODE_PRIVATE
    )
    val clave = "producto_${producto.id}"

    var resenasGuardadas by remember(producto.id) {
        mutableStateOf(preferencias.getString(clave, "[]") ?: "[]")
    }
    var puntuacion by rememberSaveable(producto.id) { mutableIntStateOf(0) }
    var comentario by rememberSaveable(producto.id) { mutableStateOf("") }
    var formularioAbierto by rememberSaveable(producto.id) { mutableStateOf(false) }

    val resenasLocales = remember(resenasGuardadas) {
        val datos = JSONArray(resenasGuardadas)
        List(datos.length()) { indice ->
            val resena = datos.getJSONObject(indice)
            BeautyProductReview(
                author = "Mi reseña",
                rating = resena.getInt("puntuacion"),
                comment = resena.getString("comentario")
            )
        }.asReversed()
    }
    val resenas = resenasLocales + producto.reviews

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = "Reseñas",
            color = MaterialTheme.colorScheme.primary,
            fontFamily = FontFamily.Serif,
            style = MaterialTheme.typography.headlineSmall
        )

        if (resenas.isEmpty()) {
            Text("Este producto todavía no tiene reseñas.")
        }

        OutlinedButton(onClick = { formularioAbierto = !formularioAbierto }) {
            Text(if (formularioAbierto) "Cerrar formulario" else "Escribir una reseña")
        }

        if (formularioAbierto) {
            Text("¿Cómo calificarías este producto?")

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                for (valor in 1..5) {
                    FilterChip(
                        selected = puntuacion == valor,
                        onClick = { puntuacion = valor },
                        label = { Text("$valor ★") }
                    )
                }
            }

            OutlinedTextField(
                value = comentario,
                onValueChange = { comentario = it },
                label = { Text("Cuéntanos tu experiencia") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Button(
                onClick = {
                    val datos = JSONArray(resenasGuardadas).put(
                        JSONObject()
                            .put("puntuacion", puntuacion)
                            .put("comentario", comentario.trim())
                    )
                    val nuevoContenido = datos.toString()
                    preferencias.edit().putString(clave, nuevoContenido).apply()
                    resenasGuardadas = nuevoContenido
                    puntuacion = 0
                    comentario = ""
                    formularioAbierto = false
                },
                enabled = puntuacion in 1..5 && comentario.isNotBlank()
            ) {
                Text("Guardar reseña")
            }
        }

        resenas.forEach { resena ->
            OutlinedCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(resena.author, style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "${"★".repeat(resena.rating.coerceIn(0, 5))}  ${resena.rating}/5",
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(resena.comment)
                }
            }
        }
    }
}

