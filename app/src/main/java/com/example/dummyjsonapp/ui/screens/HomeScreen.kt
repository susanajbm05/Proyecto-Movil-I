
package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private val HomeWine = Color(0xFF6B122B)
private val HomeTerracotta = Color(0xFFC97E6B)
private val HomeCream = Color(0xFFF6EFE6)
private val HomeIvory = Color(0xFFFAF4EE)
private val HomePink = Color(0xFFF2DADF)
private val HomeBorder = Color(0xFFDFC7CA)
private val HomeDark = Color(0xFF241B1D)

@Composable
fun HomeScreen(
    onOpenComments: () -> Unit,
    onOpenQuotes: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(HomeCream)
            .padding(24.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "DUMMYJSON",
            color = HomeWine,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Belleza e inspiración",
            color = HomeTerracotta,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.height(28.dp))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    HomeIvory,
                    RoundedCornerShape(18.dp)
                )
                .border(
                    1.dp,
                    HomeBorder,
                    RoundedCornerShape(18.dp)
                )
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Text(
                text = "Explora nuestra aplicación",
                color = HomeDark,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Descubre contenido y frases para inspirarte.",
                color = HomeDark,
                style = MaterialTheme.typography.bodyMedium
            )

            Button(
                onClick = onOpenComments,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = HomeWine,
                    contentColor = HomeIvory
                )
            ) {
                Text("Abrir comentarios")
            }

            Button(
                onClick = onOpenQuotes,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = HomeWine,
                    contentColor = HomeIvory
                )
            ) {
                Text("Abrir frases")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Inspiración en cada detalle",
            color = HomeTerracotta,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )
    }
}
