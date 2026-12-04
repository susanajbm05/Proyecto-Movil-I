package com.example.dummyjsonapp.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Destination {
    @Serializable
    data object Home : Destination

    @Serializable
    data object Auth : Destination
    @Serializable
    data object Posts : Destination

    @Serializable
    data class PostDetail(val postId: Int) : Destination

    @Serializable
    data object Recipes : Destination

    @Serializable
    data class RecipeDetail(val recipeId: Int) : Destination
    @Serializable
    data object Comments : Destination

    @Serializable
    data object CommentsByPost : Destination

    @Serializable
    data class CommentDetail(val commentId: Int) : Destination

    @Serializable
    data object Quotes : Destination


    @Serializable
    data object Products : Destination

    @Serializable
    data object Carts : Destination
    @Serializable
    data class QuoteDetail(val quoteId: Int) : Destination
}
