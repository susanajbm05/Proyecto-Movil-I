package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.dummyjsonapp.data.remote.ApiClient
import com.example.dummyjsonapp.data.remote.User

private val Vino = Color(0xFF7A1F3D)
private val VinoOscuro = Color(0xFF4A1225)
private val Dorado = Color(0xFFC9A227)
private val Fondo = Color(0xFFF7F5F5)

@Composable
fun UsersScreen(onBack: () -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Fondo)
    ) {

        // Encabezado
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Vino)
                .padding(20.dp)
        ) {
            TextButton(
                onClick = onBack
            ) {
                Text(
                    text = "← Volver",
                    color = Color.White
                )
            }

            Text(
                text = "Usuarios",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Información de usuarios",
                color = Dorado
            )
        }

        RemoteData(
            key = Unit,
            load = {
                ApiClient.users.getUsers().users
            }
        ) { users ->
            UserList(users)
        }
    }
}

@Composable
internal fun UserList(users: List<User>) {

    if (users.isEmpty()) {
        Text(
            text = "No hay usuarios para mostrar.",
            modifier = Modifier.padding(20.dp),
            color = VinoOscuro
        )
        return
    }

    LazyColumn(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(users, key = { it.id }) { user ->

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {

                    Text(
                        text = "${user.firstName} ${user.lastName}",
                        style = MaterialTheme.typography.titleLarge,
                        color = Vino,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "@${user.username}",
                        color = Dorado,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = user.email,
                        color = VinoOscuro
                    )

                    Text(
                        text = user.phone,
                        color = Color.DarkGray
                    )

                    Text(
                        text = "Edad: ${user.age} · ${user.gender}",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.Gray
                    )
                }
            }
        }
    }
}