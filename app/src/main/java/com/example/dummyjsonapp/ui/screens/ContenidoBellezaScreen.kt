package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp

internal data class EntradaBelleza(
    val id: Int,
    val productId: Int,
    val titulo: String,
    val resumen: String,
    val contenido: List<String>
)

internal val guiasBelleza = listOf(
    EntradaBelleza(
        id = 1,
        productId = 2,
        titulo = "Cómo aplicar rubor líquido",
        resumen = "Un toque de color que puedes intensificar poco a poco.",
        contenido = listOf(
            "Aplica un punto pequeño de rubor en cada mejilla.",
            "Difumina con una esponja o con las yemas de los dedos, dando toques suaves.",
            "Si quieres más intensidad, agrega un poco más y vuelve a difuminar."
        )
    ),
    EntradaBelleza(
        id = 2,
        productId = 1,
        titulo = "Cómo combinar rubor en crema y en polvo",
        resumen = "Una guía para usar las dos texturas del mismo dúo.",
        contenido = listOf(
            "Aplica primero una capa ligera de rubor en crema.",
            "Difumina los bordes hasta conseguir el acabado que buscas.",
            "Si quieres más color, añade un toque del rubor en polvo."
        )
    )
)

internal val novedadesBelleza = listOf(
    EntradaBelleza(
        id = 1,
        productId = 2,
        titulo = "El rubor que va de sutil a protagonista",
        resumen = "Un punto de color para el día. Una segunda capa cuando quieras más intensidad.",
        contenido = listOf(
            "El Soft Pinch Liquid Blush de Rare Beauty es el destacado de esta edición. Si buscas un color suave, empieza con un punto pequeño por mejilla y difumina antes de añadir más.",
            "Para darle más protagonismo, aplica una segunda capa ligera. En la ficha puedes ver la foto, el precio y las reseñas del producto."
        )
    ),
    EntradaBelleza(
        id = 2,
        productId = 1,
        titulo = "Un dúo de rubor, dos formas de llevarlo",
        resumen = "Crema para un acabado suave o crema y polvo para resaltar el color.",
        contenido = listOf(
            "El dúo de Patrick Ta combina rubor en crema y en polvo. Para un look sencillo, usa la crema sola y difumina hacia el pómulo.",
            "Si quieres resaltar el color, añade un toque de polvo sobre la crema. Abre la ficha para ver el dúo en el catálogo."
        )
    ),
    EntradaBelleza(
        id = 3,
        productId = 3,
        titulo = "El último paso de tu maquillaje",
        resumen = "Conoce el fijador ONE/SIZE y descubre dónde encaja en tu rutina.",
        contenido = listOf(
            "Si estás armando un look para una salida, el fijador es un paso que puedes añadir al terminar el maquillaje.",
            "En la ficha del spray ONE/SIZE puedes consultar su descripción y precio. Sigue las indicaciones del envase al aplicarlo."
        )
    )
)

@Composable
internal fun ContenidoBellezaScreen(
    titulo: String,
    entradas: List<EntradaBelleza>,
    onOpenDetail: (Int) -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().background(CremaComentarios)
    ) {
        EncabezadoComentarios(titulo, onBack)

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(entradas, key = { it.id }) { entrada ->
                val producto = beautyProducts.find { it.id == entrada.productId }
                Card(
                    onClick = { onOpenDetail(entrada.id) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, BordeComentarios)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        if (producto != null) {
                            Image(
                                painter = painterResource(producto.imageRes),
                                contentDescription = producto.name,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(140.dp),
                                contentScale = ContentScale.Fit
                            )
                        }

                        Text(
                            text = entrada.titulo,
                            color = VinoComentarios,
                            fontFamily = FontFamily.Serif,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(entrada.resumen, color = TextoComentarios)
                    }
                }
            }
        }
    }
}

@Composable
internal fun DetalleContenidoBellezaScreen(
    titulo: String,
    entrada: EntradaBelleza?,
    onOpenProduct: (Int) -> Unit,
    onBack: () -> Unit
) {
    val producto = beautyProducts.find { item -> item.id == entrada?.productId }

    Column(
        modifier = Modifier.fillMaxSize().background(CremaComentarios)
    ) {
        EncabezadoComentarios(titulo, onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (entrada == null) {
                Text("No encontramos este contenido.", color = TextoComentarios)
            } else {
                if (producto != null) {
                    Image(
                        painter = painterResource(producto.imageRes),
                        contentDescription = producto.name,
                        modifier = Modifier.fillMaxWidth().height(190.dp),
                        contentScale = ContentScale.Fit
                    )
                }

                Text(
                    text = entrada.titulo,
                    color = VinoComentarios,
                    fontFamily = FontFamily.Serif,
                    style = MaterialTheme.typography.headlineSmall
                )

                entrada.contenido.forEachIndexed { indice, parrafo ->
                    val texto = if (entrada.contenido.size > 1) {
                        "${indice + 1}. $parrafo"
                    } else {
                        parrafo
                    }
                    Text(texto, color = TextoComentarios)
                }

                if (producto != null) {
                    Button(
                        onClick = { onOpenProduct(producto.id) },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VinoComentarios,
                            contentColor = Color.White
                        )
                    ) {
                        Text("Ver producto")
                    }
                }
            }
        }
    }
}

