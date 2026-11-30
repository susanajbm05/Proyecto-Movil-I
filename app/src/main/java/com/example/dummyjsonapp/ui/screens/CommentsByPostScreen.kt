package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.dummyjsonapp.data.remote.ApiClient

@Composable
fun CommentsByPostScreen(onOpenDetail: (Int) -> Unit, onBack: () -> Unit) {
    var input by rememberSaveable { mutableStateOf("") }
    var selectedPost by rememberSaveable { mutableStateOf<Int?>(null) }
    var invalidId by rememberSaveable { mutableStateOf(false) }
    val focus = LocalFocusManager.current
    Column(
        Modifier.fillMaxSize().imePadding().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        TextButton(onClick = onBack) { Text("Volver") }
        Text("Comentarios por publicación", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(
            value = input,
            onValueChange = { value ->
                input = value
                invalidId = false
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("ID de la publicación") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            isError = invalidId,
            singleLine = true
        )
        Button(onClick = {
            val id = input.trim().toIntOrNull()
            invalidId = id == null || id <= 0
            if (id != null && id > 0) {
                selectedPost = id
                focus.clearFocus()
            }
        }) { Text("Buscar") }
        if (invalidId) Text("Escribe un número entero mayor que cero.")
        selectedPost?.let { postId ->
            Text("Publicación #$postId", style = MaterialTheme.typography.titleMedium)
            RemoteData(key = postId, load = { ApiClient.comments.getCommentsByPost(postId).comments }) {
                CommentList(it, onOpenDetail)
            }
        }
    }
}
