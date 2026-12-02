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
fun CommentDetailScreen(commentId: Int, onBack: () -> Unit) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text("Volver") }
        Text("Detalle del comentario", style = MaterialTheme.typography.headlineMedium)
        RemoteData(key = commentId, load = { ApiClient.comments.getComment(commentId) }) { comment ->
            Text(comment.user.fullName, style = MaterialTheme.typography.titleLarge)
            Text("@${comment.user.username}")
            Text(comment.body)
            Text("Comentario #${comment.id} · Publicación #${comment.postId}")
            Text("${comment.likes} Me gusta")
        }
    }
}
