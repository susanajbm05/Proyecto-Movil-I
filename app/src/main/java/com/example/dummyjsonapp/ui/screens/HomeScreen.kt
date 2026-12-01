package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Vino = Color(0xFF7A1F3D)
private val VinoOscuro = Color(0xFF4A1225)
private val Dorado = Color(0xFFC9A227)
private val Fondo = Color(0xFFF7F5F5)

@Composable
fun HomeScreen(
    onOpenComments: () -> Unit,
    onOpenUsers: () -> Unit,
    onOpenTodos: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fondo)
    ) {

        // Encabezado
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Vino)
                .padding(24.dp)
        ) {
            Column {
                Text(
                    text = "DUMMYJSON",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Explora nuestros datos",
                    color = Dorado,
                    fontSize = 15.sp
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Text(
                text = "Menú",
                style = MaterialTheme.typography.headlineSmall,
                color = VinoOscuro,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Selecciona una opción para comenzar",
                color = Color.Gray
            )

            // Usuarios
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Button(
                    onClick = onOpenUsers,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Vino
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "USUARIOS",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Todos
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Button(
                    onClick = onOpenTodos,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Dorado
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "TAREAS",
                        color = VinoOscuro,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Comentarios
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Button(
                    onClick = onOpenComments,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VinoOscuro
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = "COMENTARIOS",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}