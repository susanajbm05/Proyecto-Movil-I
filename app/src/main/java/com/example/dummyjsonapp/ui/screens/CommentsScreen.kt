package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dummyjsonapp.data.remote.ApiClient
import com.example.dummyjsonapp.data.remote.Comment
import kotlinx.coroutines.CancellationException

internal val VinoComentarios = Color(0xFF641A32)
internal val CremaComentarios = Color(0xFFFFF8EF)
internal val RosaComentarios = Color(0xFFF5E1E6)
internal val BordeComentarios = Color(0xFFDDBBC5)
internal val TextoComentarios = Color(0xFF34272B)

@Composable
fun CommentsScreen(
    onOpenDetail: (Int) -> Unit,
    onOpenByPost: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(CremaComentarios)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = VinoComentarios,
                    shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
                )
                .padding(start = 24.dp, end = 24.dp, top = 8.dp, bottom = 22.dp)
        ) {
            TextButton(
                onClick = onBack,
                colors = ButtonDefaults.textButtonColors(contentColor = Color.White),
                contentPadding = PaddingValues(horizontal = 0.dp)
            ) {
                Text("← Volver")
            }
            Text(
                text = "Comentarios",
                color = Color.White,
                fontFamily = FontFamily.Serif,
                fontSize = 32.sp,
                lineHeight = 38.sp
            )
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Spacer(Modifier.height(2.dp))

            OutlinedButton(
                onClick = onOpenByPost,
                modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = RosaComentarios,
                    contentColor = VinoComentarios
                ),
                border = BorderStroke(1.dp, BordeComentarios)
            ) {
                Text("Buscar por publicación", fontWeight = FontWeight.SemiBold)
            }

            RemoteData(
                key = Unit,
                load = { ApiClient.comments.getComments().comments }
            ) { comments ->
                CommentList(comments, onOpenDetail)
            }
        }
    }
}

@Composable
internal fun CommentList(comments: List<Comment>, onOpenDetail: (Int) -> Unit) {
    if (comments.isEmpty()) {
        Text("No hay comentarios para mostrar.", color = TextoComentarios)
        return
    }

    LazyColumn(
        contentPadding = PaddingValues(bottom = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(comments, key = { it.id }) { comment ->
            val name = comment.user.fullName.ifBlank { comment.user.username }
            val initials = name.trim().split(Regex("\\s+"))
                .take(2).joinToString("") { it.take(1) }.uppercase()

            Card(
                onClick = { onOpenDetail(comment.id) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, BordeComentarios)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(42.dp)
                            .background(RosaComentarios, CircleShape)
                            .clearAndSetSemantics { },
                        contentAlignment = Alignment.Center
                    ) {
                        Text(initials, color = VinoComentarios, fontWeight = FontWeight.Bold)
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Text(
                            name,
                            color = VinoComentarios,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            comment.body,
                            color = TextoComentarios,
                            style = MaterialTheme.typography.bodyMedium,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            "Publicación #${comment.postId} · ${comment.likes} Me gusta",
                            color = VinoComentarios,
                            style = MaterialTheme.typography.labelMedium
                        )
                    }

                    Text(
                        text = "›",
                        color = VinoComentarios,
                        fontSize = 24.sp,
                        modifier = Modifier
                            .align(Alignment.CenterVertically)
                            .clearAndSetSemantics { }
                    )
                }
            }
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
        current == null -> CircularProgressIndicator(color = VinoComentarios)
        current.isFailure -> {
            Text("No se pudieron cargar los datos.", color = TextoComentarios)
            Button(
                onClick = { attempt++ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = VinoComentarios,
                    contentColor = Color.White
                )
            ) {
                Text("Reintentar")
            }
        }
        else -> content(current.getOrThrow())
    }
}

@Composable
internal fun EncabezadoComentarios(titulo: String, onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = VinoComentarios,
                shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
            )
            .padding(start = 24.dp, end = 24.dp, top = 8.dp, bottom = 22.dp)
    ) {
        TextButton(
            onClick = onBack,
            colors = ButtonDefaults.textButtonColors(contentColor = Color.White),
            contentPadding = PaddingValues(horizontal = 0.dp)
        ) {
            Text("← Volver")
        }
        Text(
            text = titulo,
            color = Color.White,
            fontFamily = FontFamily.Serif,
            fontSize = 30.sp,
            lineHeight = 36.sp
        )
    }
}
