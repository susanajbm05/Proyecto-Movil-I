
package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Vino = Color(0xFF641A32)
private val Crema = Color(0xFFFFF8EF)
private val Dorado = Color(0xFFD4AF70)
private val RosaSuave = Color(0xFFF5E8EB)
private val TextoSecundario = Color(0xFF806B72)

@Composable
fun HomeScreen(
    onOpenPosts: () -> Unit,
    onOpenRecipes: () -> Unit,
    onOpenQuotes: () -> Unit,
    onOpenProducts: () -> Unit,
    onOpenCart: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Crema)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp)
    ) {

        // ENCABEZADO
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "LALALOPSIES STORE",
                    color = Vino,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = "Hola, bienvenida",
                    color = Vino,
                    fontFamily = FontFamily.Serif,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "¿Qué deseas explorar hoy?",
                    color = TextoSecundario,
                    fontSize = 13.sp
                )
            }

            Surface(
                modifier = Modifier.size(48.dp),
                shape = RoundedCornerShape(14.dp),
                color = RosaSuave
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Default.ShoppingBag,
                        contentDescription = "Tienda",
                        tint = Vino,
                        modifier = Modifier.size(25.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        // TÍTULO DE SECCIÓN
        Text(
            text = "Explora",
            color = Vino,
            fontFamily = FontFamily.Serif,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(14.dp))

        // PRIMERA FILA
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            MenuCuadro(
                titulo = "Productos",
                icono = Icons.Default.ShoppingBag,
                modifier = Modifier.weight(1f),
                onClick = onOpenProducts
            )

            MenuCuadro(
                titulo = "Guías de belleza",
                icono = Icons.Default.MenuBook,
                modifier = Modifier.weight(1f),
                onClick = onOpenRecipes
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // SEGUNDA FILA
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            MenuCuadro(
                titulo = "Novedades",
                icono = Icons.Default.AutoAwesome,
                modifier = Modifier.weight(1f),
                onClick = onOpenPosts
            )

            MenuCuadro(
                titulo = "Inspiración",
                icono = Icons.Default.Favorite,
                modifier = Modifier.weight(1f),
                onClick = onOpenQuotes
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        // TERCERA FILA
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            MenuCuadro(
                titulo = "Mi carrito",
                icono = Icons.Default.ShoppingCart,
                modifier = Modifier.weight(1f),
                onClick = onOpenCart
            )

            Spacer(modifier = Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(25.dp))

        HorizontalDivider(color = Color(0xFFE8CDD5))

        Spacer(modifier = Modifier.height(14.dp))

        Text(
            text = "LALALOPSIES STORE",
            modifier = Modifier.fillMaxWidth(),
            color = TextoSecundario,
            fontSize = 11.sp,
            letterSpacing = 2.sp,
            fontWeight = FontWeight.Medium,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )
    }
}

@Composable
private fun MenuCuadro(
    titulo: String,
    icono: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier.aspectRatio(1f),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(15.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start
        ) {
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = RosaSuave
            ) {
                Icon(
                    imageVector = icono,
                    contentDescription = null,
                    tint = Vino,
                    modifier = Modifier
                        .padding(12.dp)
                        .size(25.dp)
                )
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Text(
                    text = titulo,
                    color = Vino,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Box(
                    modifier = Modifier
                        .width(30.dp)
                        .height(2.dp)
                        .background(
                            Dorado,
                            RoundedCornerShape(50.dp)
                        )
                )
            }
        }
    }
}
