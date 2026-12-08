package com.example.dummyjsonapp.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface Destination {

    @Serializable
    data object Checkout : Destination

    @Serializable
    data object Home : Destination

    @Serializable
    data class Auth(val forCheckout: Boolean = false) : Destination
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
    data object OrderConfirmed : Destination
    @Serializable
    data class ProductDetail(val productId: Int) : Destination
    @Serializable
    data object Carts : Destination
    @Serializable
    data object Users : Destination
    @Serializable
    data class QuoteDetail(val quoteId: Int) : Destination
}
