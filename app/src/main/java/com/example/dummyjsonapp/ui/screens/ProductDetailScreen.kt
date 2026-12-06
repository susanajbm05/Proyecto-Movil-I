package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import com.example.dummyjsonapp.ui.theme.CreamBackground

@Composable
internal fun ProductDetailScreen(
    product: BeautyProductItem?,
    onBack: () -> Unit,
    onOpenCart: () -> Unit,
    onAddToCart: (BeautyProductItem) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(CreamBackground),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextButton(onClick = onBack) { Text("← Volver") }
                TextButton(onClick = onOpenCart) { Text("Ver carrito") }
            }
        }

        if (product == null) {
            item { Text("No encontramos este producto.") }
        } else {
            item {
                Image(
                    painter = painterResource(product.imageRes),
                    contentDescription = product.name,
                    modifier = Modifier.fillMaxWidth().height(220.dp),
                    contentScale = ContentScale.Fit
                )
            }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(product.category)
                    Text(
                        text = product.name,
                        color = MaterialTheme.colorScheme.primary,
                        fontFamily = FontFamily.Serif,
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text("$" + String.format("%.2f", product.price))
                    Text(product.description)
                    Button(
                        onClick = { onAddToCart(product) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Agregar al carrito")
                    }
                }
            }
            item {
                ResenasProducto(producto = product)
            }

        }
    }
}

