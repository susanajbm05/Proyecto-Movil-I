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
fun PostDetailScreen(postId: Int, onBack: () -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text("Volver") }
        Text("Detalle de la publicación", style = MaterialTheme.typography.headlineMedium)
        RemoteData(key = postId, load = { ApiClient.posts.getPost(postId) }) { post ->
            Text(post.title, style = MaterialTheme.typography.titleLarge)
            Text(post.body)
            if (post.tags.isNotEmpty()) {
                Text("Etiquetas: ${post.tags.joinToString(", ")}")
            }
            Text("Publicación #${post.id} · Usuario #${post.userId}")
            Text("${post.reactions.likes} Me gusta · ${post.reactions.dislikes} No me gusta · ${post.views} vistas")
        }
    }
}
