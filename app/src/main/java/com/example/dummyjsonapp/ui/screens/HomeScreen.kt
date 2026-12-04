package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun HomeScreen(
    onOpenComments: () -> Unit,
    onOpenAuth: () -> Unit,
    onOpenPosts: () -> Unit,
    onOpenRecipes: () -> Unit,
    onOpenQuotes: () -> Unit,
    onOpenProducts: () -> Unit,
    onOpenCart: () -> Unit
) {
    val vino = Color(0xFF641A32)
    val crema = Color(0xFFFFF8EF)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(crema)
            .verticalScroll(rememberScrollState())
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(vino)
                .padding(horizontal = 24.dp, vertical = 32.dp)
        ) {
            Text(
                text = "DummyJSON",
                color = crema,
                fontFamily = FontFamily.Serif,
                fontSize = 32.sp
            )
        }

        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            AccesoInicio(
                titulo = "Productos",
                descripcion = "Explora el catálogo de belleza",
                fondo = Color.White,
                onClick = onOpenProducts
            )

            AccesoInicio(
                titulo = "Carrito",
                descripcion = "Revisa los productos que agregaste",
                fondo = Color.White,
                onClick = onOpenCart
            )


            AccesoInicio(
                titulo = "Iniciar sesión",
                descripcion = "Entra con tu cuenta de DummyJSON",
                fondo = Color(0xFFF5E1E6),
                onClick = onOpenAuth
            )

            AccesoInicio(
                titulo = "Comentarios",
                descripcion = "Consulta comentarios y búscalos por publicación",
                fondo = Color.White,
                onClick = onOpenComments
            )

            AccesoInicio(
                titulo = "Publicaciones",
                descripcion = "Explora las publicaciones",
                fondo = Color.White,
                onClick = onOpenPosts
            )

            AccesoInicio(
                titulo = "Recetas",
                descripcion = "Consulta recetas e ingredientes",
                fondo = Color.White,
                onClick = onOpenRecipes
            )

            AccesoInicio(
                titulo = "Frases de belleza",
                descripcion = "Explora las frases de inspiración",
                fondo = Color.White,
                onClick = onOpenQuotes
            )
        }
    }
}

@Composable
private fun AccesoInicio(
    titulo: String,
    descripcion: String,
    fondo: Color,
    onClick: () -> Unit
) {
    val vino = Color(0xFF641A32)

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = fondo),
        border = BorderStroke(1.dp, Color(0xFFE8CDD5))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = titulo,
                    color = vino,
                    fontFamily = FontFamily.Serif,
                    fontSize = 23.sp
                )
                Text(
                    text = descripcion,
                    color = Color(0xFF654B54),
                    fontSize = 14.sp
                )
            }

            Text(
                text = "→",
                color = vino,
                fontSize = 22.sp,
                modifier = Modifier.clearAndSetSemantics { }
            )
        }
    }
}