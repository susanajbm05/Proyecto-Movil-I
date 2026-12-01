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
import com.example.dummyjsonapp.data.remote.Todo

private val Vino = Color(0xFF7A1F3D)
private val VinoOscuro = Color(0xFF4A1225)
private val Dorado = Color(0xFFC9A227)
private val Fondo = Color(0xFFF7F5F5)

@Composable
fun TodosScreen(onBack: () -> Unit) {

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
                text = "Tareas",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Lista de tareas",
                color = Dorado
            )
        }

        RemoteData(
            key = Unit,
            load = {
                ApiClient.todos.getTodos().todos
            }
        ) { todos ->
            TodoList(todos)
        }
    }
}

@Composable
internal fun TodoList(todos: List<Todo>) {

    if (todos.isEmpty()) {
        Text(
            text = "No hay tareas para mostrar.",
            modifier = Modifier.padding(20.dp),
            color = VinoOscuro
        )
        return
    }

    LazyColumn(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        items(todos, key = { it.id }) { todo ->

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    Text(
                        text = todo.todo,
                        style = MaterialTheme.typography.titleMedium,
                        color = Vino,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = if (todo.completed) {
                            "✓ Completada"
                        } else {
                            "○ Pendiente"
                        },
                        color = if (todo.completed) {
                            Dorado
                        } else {
                            VinoOscuro
                        },
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Usuario #${todo.userId}",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.Gray
                    )
                }
            }
        }
    }
}