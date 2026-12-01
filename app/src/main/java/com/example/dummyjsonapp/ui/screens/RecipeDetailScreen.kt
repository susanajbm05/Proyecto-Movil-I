package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.dummyjsonapp.data.remote.ApiClient

@Composable
fun RecipeDetailScreen(recipeId: Int, onBack: () -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text("Volver") }
        Text("Detalle de la receta", style = MaterialTheme.typography.headlineMedium)
        RemoteData(key = recipeId, load = { ApiClient.recipes.getRecipe(recipeId) }) { recipe ->
            Text(recipe.name, style = MaterialTheme.typography.titleLarge)
            Text("${recipe.cuisine} · Dificultad: ${recipe.difficulty}")
            Text("Preparación: ${recipe.prepTimeMinutes} min · Cocción: ${recipe.cookTimeMinutes} min · Porciones: ${recipe.servings}")
            Text("Calorías: ${recipe.caloriesPerServing} kcal · ★ ${recipe.rating}")
            if (recipe.ingredients.isNotEmpty()) {
                Text("Ingredientes", style = MaterialTheme.typography.titleMedium)
                recipe.ingredients.forEach { Text("• $it") }
            }
            if (recipe.instructions.isNotEmpty()) {
                Text("Instrucciones", style = MaterialTheme.typography.titleMedium)
                recipe.instructions.forEachIndexed { index, step -> Text("${index + 1}. $step") }
            }
        }
    }
}
