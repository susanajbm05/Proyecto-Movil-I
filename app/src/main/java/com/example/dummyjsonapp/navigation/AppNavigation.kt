package com.example.dummyjsonapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.dummyjsonapp.ui.screens.AuthScreen
import com.example.dummyjsonapp.ui.screens.CartItemUi
import com.example.dummyjsonapp.ui.screens.CartsScreen
import com.example.dummyjsonapp.ui.screens.CommentDetailScreen
import com.example.dummyjsonapp.ui.screens.CommentsByPostScreen
import com.example.dummyjsonapp.ui.screens.CommentsScreen
import com.example.dummyjsonapp.ui.screens.HomeScreen
import com.example.dummyjsonapp.ui.screens.PostDetailScreen
import com.example.dummyjsonapp.ui.screens.PostsScreen
import com.example.dummyjsonapp.ui.screens.ProductsScreen
import com.example.dummyjsonapp.ui.screens.QuoteDetailScreen
import com.example.dummyjsonapp.ui.screens.QuotesScreen
import com.example.dummyjsonapp.ui.screens.RecipeDetailScreen
import com.example.dummyjsonapp.ui.screens.RecipesScreen
import com.example.dummyjsonapp.ui.theme.BeautyShopTheme

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    var cartItems by remember { mutableStateOf<List<CartItemUi>>(emptyList()) }
    val cartCount = cartItems.sumOf { it.quantity }

    NavHost(
        navController = navController,
        startDestination = Destination.Home,
        modifier = modifier
    ) {
        composable<Destination.Home> {
            HomeScreen(
                onOpenComments = { navController.navigate(Destination.Comments) },
                onOpenAuth = { navController.navigate(Destination.Auth) },
                onOpenPosts = { navController.navigate(Destination.Posts) },
                onOpenRecipes = { navController.navigate(Destination.Recipes) },
                onOpenQuotes = { navController.navigate(Destination.Quotes) },
                onOpenProducts = { navController.navigate(Destination.Products) },
                onOpenCart = { navController.navigate(Destination.Carts) }
            )
        }

        composable<Destination.Products> {
            BeautyShopTheme {
                ProductsScreen(
                    cartCount = cartCount,
                    onBack = { navController.popBackStack() },
                    onOpenCart = { navController.navigate(Destination.Carts) },
                    onAddToCart = { product ->
                        val existing = cartItems.find { it.id == product.id }

                        cartItems = if (existing != null) {
                            cartItems.map { item ->
                                if (item.id == product.id) {
                                    item.copy(quantity = item.quantity + 1)
                                } else {
                                    item
                                }
                            }
                        } else {
                            cartItems + CartItemUi(
                                id = product.id,
                                name = product.name,
                                subtitle = product.category,
                                price = product.price,
                                quantity = 1,
                                imageRes = product.imageRes
                            )
                        }
                    }
                )
            }
        }

        composable<Destination.Carts> {
            BeautyShopTheme {
                CartsScreen(
                    items = cartItems,
                    onIncreaseQuantity = { id ->
                        cartItems = cartItems.map { item ->
                            if (item.id == id) item.copy(quantity = item.quantity + 1) else item
                        }
                    },
                    onDecreaseQuantity = { id ->
                        cartItems = cartItems.mapNotNull { item ->
                            when {
                                item.id != id -> item
                                item.quantity > 1 -> item.copy(quantity = item.quantity - 1)
                                else -> null
                            }
                        }
                    },
                    onRemoveItem = { id ->
                        cartItems = cartItems.filterNot { it.id == id }
                    },
                    onBackClick = { navController.popBackStack() },
                    onCheckoutClick = {
                        cartItems = emptyList()
                        navController.popBackStack()
                    }
                )
            }
        }

        composable<Destination.Auth> {
            AuthScreen(onBack = { navController.popBackStack() })
        }

        composable<Destination.Comments> {
            CommentsScreen(
                onOpenDetail = { id -> navController.navigate(Destination.CommentDetail(id)) },
                onOpenByPost = { navController.navigate(Destination.CommentsByPost) },
                onBack = { navController.popBackStack() }
            )
        }

        composable<Destination.CommentsByPost> {
            CommentsByPostScreen(
                onOpenDetail = { id -> navController.navigate(Destination.CommentDetail(id)) },
                onBack = { navController.popBackStack() }
            )
        }

        composable<Destination.CommentDetail> { entry ->
            CommentDetailScreen(
                commentId = entry.toRoute<Destination.CommentDetail>().commentId,
                onBack = { navController.popBackStack() }
            )
        }

        composable<Destination.Posts> {
            PostsScreen(
                onOpenDetail = { id -> navController.navigate(Destination.PostDetail(id)) },
                onBack = { navController.popBackStack() }
            )
        }

        composable<Destination.PostDetail> { entry ->
            PostDetailScreen(
                postId = entry.toRoute<Destination.PostDetail>().postId,
                onBack = { navController.popBackStack() }
            )
        }

        composable<Destination.Recipes> {
            RecipesScreen(
                onOpenDetail = { id -> navController.navigate(Destination.RecipeDetail(id)) },
                onBack = { navController.popBackStack() }
            )
        }

        composable<Destination.RecipeDetail> { entry ->
            RecipeDetailScreen(
                recipeId = entry.toRoute<Destination.RecipeDetail>().recipeId,
                onBack = { navController.popBackStack() }
            )
        }

        composable<Destination.Quotes> {
            QuotesScreen(
                onOpenDetail = { id -> navController.navigate(Destination.QuoteDetail(id)) },
                onBack = { navController.popBackStack() }
            )
        }

        composable<Destination.QuoteDetail> { entry ->
            QuoteDetailScreen(
                quoteId = entry.toRoute<Destination.QuoteDetail>().quoteId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
