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
import com.example.dummyjsonapp.data.remote.Post

@Composable
fun PostsScreen(onOpenDetail: (Int) -> Unit, onBack: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text("Volver") }
        Text("Publicaciones", style = MaterialTheme.typography.headlineMedium)
        RemoteData(key = Unit, load = { ApiClient.posts.getPosts().posts }) { posts ->
            PostList(posts, onOpenDetail)
        }
    }
}

@Composable
private fun PostList(posts: List<Post>, onOpenDetail: (Int) -> Unit) {
    if (posts.isEmpty()) {
        Text("No hay publicaciones para mostrar.")
        return
    }
    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        items(posts, key = { it.id }) { post ->
            Card(onClick = { onOpenDetail(post.id) }, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        post.title,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(post.body, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    Text(
                        "Publicación #${post.id} · ${post.reactions.likes} Me gusta · ${post.views} vistas",
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }
        }
    }
}
