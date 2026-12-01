package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.dummyjsonapp.data.remote.ApiClient
import com.example.dummyjsonapp.data.remote.Recipe

@Composable
fun RecipesScreen(onOpenDetail: (Int) -> Unit, onBack: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text("Volver") }
        Text("Recetas", style = MaterialTheme.typography.headlineMedium)
        RemoteData(key = Unit, load = { ApiClient.recipes.getRecipes().recipes }) { recipes ->
            RecipeList(recipes, onOpenDetail)
        }
    }
}

@Composable
private fun RecipeList(recipes: List<Recipe>, onOpenDetail: (Int) -> Unit) {
    if (recipes.isEmpty()) {
        Text("No hay recetas para mostrar.")
        return
    }
    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        items(recipes, key = { it.id }) { recipe ->
            Card(onClick = { onOpenDetail(recipe.id) }, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        recipe.name,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text("${recipe.cuisine} · ${recipe.difficulty} · ${recipe.prepTimeMinutes + recipe.cookTimeMinutes} min")
                    Text(
                        "★ ${recipe.rating} · ${recipe.caloriesPerServing} kcal",
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }
        }
    }
}
