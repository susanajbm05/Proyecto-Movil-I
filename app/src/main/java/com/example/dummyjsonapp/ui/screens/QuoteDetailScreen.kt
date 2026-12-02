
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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dummyjsonapp.data.remote.inspirationalQuotes

private val DetailWine = Color(0xFF6B122B)
private val DetailTerracotta = Color(0xFFC97E6B)
private val DetailCream = Color(0xFFF6EFE6)
private val DetailIvory = Color(0xFFFAF4EE)
private val DetailBorder = Color(0xFFDFC7CA)
private val DetailDark = Color(0xFF241B1D)

@Composable
fun QuoteDetailScreen(
    quoteId: Int,
    onBack: () -> Unit
) {
    val quote = inspirationalQuotes.firstOrNull {
        it.id == quoteId
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DetailCream)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "BEAUTY & INSPIRATION",
            color = DetailWine,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (quote != null) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(
                        1.dp,
                        DetailBorder,
                        RoundedCornerShape(20.dp)
                    ),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = DetailIvory
                )
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "“",
                        color = DetailTerracotta,
                        fontSize = 60.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = quote.quote,
                        color = DetailDark,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Medium,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = quote.author,
                        color = DetailWine,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        } else {
            Text(
                text = "No se encontró la frase.",
                color = DetailDark,
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = DetailWine,
                contentColor = DetailIvory
            )
        ) {
            Text("Regresar a las frases")
        }
    }
}
