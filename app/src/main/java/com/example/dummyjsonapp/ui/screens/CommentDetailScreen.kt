package com.example.dummyjsonapp.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dummyjsonapp.data.remote.ApiClient

@Composable
fun CommentDetailScreen(commentId: Int, onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(CremaComentarios)
    ) {
        EncabezadoComentarios("Detalle del comentario", onBack)

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            RemoteData(
                key = commentId,
                load = { ApiClient.comments.getComment(commentId) }
            ) { comment ->
                OutlinedCard(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.outlinedCardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, BordeComentarios)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(RosaComentarios)
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = comment.user.fullName,
                            color = VinoComentarios,
                            fontFamily = FontFamily.Serif,
                            fontSize = 24.sp
                        )
                        Text(
                            text = "@${comment.user.username}",
                            color = TextoComentarios,
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }

                    Column(
                        modifier = Modifier.fillMaxWidth().padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = comment.body,
                            color = TextoComentarios,
                            fontSize = 18.sp,
                            lineHeight = 27.sp
                        )

                        HorizontalDivider(color = BordeComentarios)

                        Text(
                            text = "Comentario #${comment.id} · Publicación #${comment.postId}",
                            color = TextoComentarios,
                            style = MaterialTheme.typography.bodySmall
                        )
                        Text(
                            text = "${comment.likes} Me gusta",
                            color = VinoComentarios,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
    }
}
