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
import com.example.dummyjsonapp.data.remote.Post
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request

@Composable
fun PostDetailScreen(
    postId: Int,
    onBack: () -> Unit
) {
    var post by remember { mutableStateOf<Post?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(postId) {
        isLoading = true
        errorMessage = null
        try {
            val loadedPost = withContext(Dispatchers.IO) {
                val client = OkHttpClient()
                val request = Request.Builder()
                    .url("https://dummyjson.com/posts/$postId")
                    .build()
                val response = client.newCall(request).execute()
                if (!response.isSuccessful) {
                    throw Exception("HTTP ${response.code}")
                }
                val bodyText = response.body?.string() ?: throw Exception("Respuesta vacía")
                val json = Json { ignoreUnknownKeys = true }
                json.decodeFromString<Post>(bodyText)
            }
            post = loadedPost
        } catch (e: Exception) {
            errorMessage = e.localizedMessage ?: "Error al cargar publicación"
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
            text = "Detalle de la publicación",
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

            post != null -> {
                val currentPost = post!!
                Text(
                    text = currentPost.title,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(text = currentPost.body)
                if (currentPost.tags.isNotEmpty()) {
                    Text(text = "Etiquetas: ${currentPost.tags.joinToString(", ")}")
                }
                Text(text = "Publicación #${currentPost.id} · Usuario #${currentPost.userId}")
                Text(
                    text = "${currentPost.reactions.likes} Me gusta · ${currentPost.reactions.dislikes} No me gusta · ${currentPost.views} vistas"
                )
            }
        }
    }
}