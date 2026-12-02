package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dummyjsonapp.data.remote.Recipe
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request

@Composable
fun RecipeDetailScreen(
    recipeId: Int,
    onBack: () -> Unit
) {
    var recipe by remember { mutableStateOf<Recipe?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(recipeId) {
        isLoading = true
        errorMessage = null
        try {
            val loadedRecipe = withContext(Dispatchers.IO) {
                val client = OkHttpClient()
                val request = Request.Builder()
                    .url("https://dummyjson.com/recipes/$recipeId")
                    .build()
                val response = client.newCall(request).execute()
                if (!response.isSuccessful) {
                    throw Exception("HTTP ${response.code}")
                }
                val bodyText = response.body?.string() ?: throw Exception("Respuesta vacía")
                val json = Json { ignoreUnknownKeys = true }
                json.decodeFromString<Recipe>(bodyText)
            }
            recipe = loadedRecipe
        } catch (e: Exception) {
            errorMessage = e.localizedMessage ?: "Error al cargar receta"
        } finally {
            isLoading = false
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("Volver")
        }
        Text(
            text = "Detalle de la receta",
            style = MaterialTheme.typography.headlineMedium
        )

        when {
            isLoading -> {
                CircularProgressIndicator()
            }

            errorMessage != null -> {
                Text(
                    text = "Error: $errorMessage",
                    color = MaterialTheme.colorScheme.error
                )
            }

            recipe != null -> {
                val currentRecipe = recipe!!
                Text(
                    text = currentRecipe.name,
                    style = MaterialTheme.typography.titleLarge
                )
                Text("${currentRecipe.cuisine} · Dificultad: ${currentRecipe.difficulty}")
                Text(
                    "Preparación: ${currentRecipe.prepTimeMinutes} min · Cocción: ${currentRecipe.cookTimeMinutes} min · Porciones: ${currentRecipe.servings}"
                )
                Text("Calorías: ${currentRecipe.caloriesPerServing} kcal · ★ ${currentRecipe.rating}")
                if (currentRecipe.ingredients.isNotEmpty()) {
                    Text("Ingredientes", style = MaterialTheme.typography.titleMedium)
                    currentRecipe.ingredients.forEach { Text("• $it") }
                }
                if (currentRecipe.instructions.isNotEmpty()) {
                    Text("Instrucciones", style = MaterialTheme.typography.titleMedium)
                    currentRecipe.instructions.forEachIndexed { index, step ->
                        Text("${index + 1}. $step")
                    }
                }
            }
        }
    }
}