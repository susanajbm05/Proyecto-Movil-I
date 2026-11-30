package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.dummyjsonapp.data.remote.ApiClient
import com.example.dummyjsonapp.data.remote.Comment
import kotlinx.coroutines.CancellationException

@Composable
fun CommentsScreen(onOpenDetail: (Int) -> Unit, onOpenByPost: () -> Unit, onBack: () -> Unit) {
    Column(
        Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text("Volver") }
        Text("Comentarios", style = MaterialTheme.typography.headlineMedium)
        Button(onClick = onOpenByPost) { Text("Buscar por publicación") }
        RemoteData(key = Unit, load = { ApiClient.comments.getComments().comments }) { comments ->
            CommentList(comments, onOpenDetail)
        }
    }
}

@Composable
internal fun <T> RemoteData(
    key: Any,
    load: suspend () -> T,
    content: @Composable (T) -> Unit
) {
    var attempt by remember(key) { mutableIntStateOf(0) }
    var result by remember(key, attempt) { mutableStateOf<Result<T>?>(null) }
    LaunchedEffect(key, attempt) {
        result = try {
            Result.success(load())
        } catch (cancelled: CancellationException) {
            throw cancelled
        } catch (error: Exception) {
            android.util.Log.e("DummyJSON", "Error al cargar comentarios", error)
            Result.failure(error)
        }
    }

    val current = result
    when {
        current == null -> CircularProgressIndicator()
        current.isFailure -> {
            Text("No se pudieron cargar los datos.")
            Button(onClick = { attempt++ }) { Text("Reintentar") }
        }
        else -> content(current.getOrThrow())
    }
}

@Composable
internal fun CommentList(comments: List<Comment>, onOpenDetail: (Int) -> Unit) {
    if (comments.isEmpty()) {
        Text("No hay comentarios para mostrar.")
        return
    }
    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        items(comments, key = { it.id }) { comment ->
            Card(onClick = { onOpenDetail(comment.id) }, modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(comment.user.fullName, style = MaterialTheme.typography.titleMedium)
                    Text(comment.body, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    Text("Publicación #${comment.postId} · ${comment.likes} Me gusta",
                        style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}
