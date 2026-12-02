package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dummyjsonapp.data.remote.ApiClient

@Composable
fun CommentsByPostScreen(onOpenDetail: (Int) -> Unit, onBack: () -> Unit) {
    var input by rememberSaveable { mutableStateOf("") }
    var selectedPost by rememberSaveable { mutableStateOf<Int?>(null) }
    var invalidId by rememberSaveable { mutableStateOf(false) }
    val focus = LocalFocusManager.current
    val shape = RoundedCornerShape(14.dp)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaComentarios)
            .imePadding()
    ) {
        EncabezadoComentarios("Por publicación", onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            OutlinedCard(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.outlinedCardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, BordeComentarios)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = input,
                        onValueChange = {
                            input = it
                            invalidId = false
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("ID de la publicación") },
                        singleLine = true,
                        isError = invalidId,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        shape = shape,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = VinoComentarios,
                            unfocusedBorderColor = BordeComentarios,
                            focusedLabelColor = VinoComentarios,
                            focusedTextColor = TextoComentarios,
                            unfocusedTextColor = TextoComentarios,
                            cursorColor = VinoComentarios
                        )
                    )

                    if (invalidId) {
                        Text(
                            "Escribe un número entero mayor que cero.",
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Button(
                        onClick = {
                            val id = input.trim().toIntOrNull()
                            invalidId = id == null || id <= 0
                            if (id != null && id > 0) {
                                selectedPost = id
                                focus.clearFocus()
                            }
                        },
                        modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                        shape = shape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = VinoComentarios,
                            contentColor = Color.White
                        )
                    ) {
                        Text("Buscar")
                    }
                }
            }

            selectedPost?.let { postId ->
                Text(
                    text = "Publicación #$postId",
                    color = VinoComentarios,
                    fontFamily = FontFamily.Serif,
                    fontSize = 23.sp
                )
                RemoteData(
                    key = postId,
                    load = { ApiClient.comments.getCommentsByPost(postId).comments }
                ) { comments ->
                    CommentList(comments, onOpenDetail)
                }
            }
        }
    }
}
