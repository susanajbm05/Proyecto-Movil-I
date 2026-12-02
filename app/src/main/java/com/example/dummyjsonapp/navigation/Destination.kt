package com.example.dummyjsonapp.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Destination {
    @Serializable
    data object Home : Destination

    @Serializable
    data object Auth : Destination

    @Serializable
    data object Comments : Destination

    @Serializable
    data object CommentsByPost : Destination

    @Serializable
    data class CommentDetail(val commentId: Int) : Destination
}