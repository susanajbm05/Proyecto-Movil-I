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
import com.example.dummyjsonapp.ui.screens.CartItemUi
import com.example.dummyjsonapp.ui.screens.CartsScreen
import com.example.dummyjsonapp.ui.screens.CommentDetailScreen
import com.example.dummyjsonapp.ui.screens.CommentsByPostScreen
import com.example.dummyjsonapp.ui.screens.CommentsScreen
import com.example.dummyjsonapp.ui.screens.HomeScreen
import com.example.dummyjsonapp.ui.screens.ProductsScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    var cartItems by remember { mutableStateOf<List<CartItemUi>>(emptyList()) }
    val cartCount = cartItems.sumOf { it.quantity }

    NavHost(navController, startDestination = Destination.Home, modifier = modifier) {
        composable<Destination.Home> {
            HomeScreen(
                onOpenComments = { navController.navigate(Destination.Comments) },
                onOpenProducts = { navController.navigate(Destination.Products) }
            )
        }

        composable<Destination.Products> {
            ProductsScreen(
                cartCount = cartCount,
                onBack = { navController.popBackStack() },
                onOpenCart = { navController.navigate(Destination.Carts) },
                onAddToCart = { product ->
                    val existing = cartItems.find { it.id == product.id }
                    cartItems = if (existing != null) {
                        cartItems.map {
                            if (it.id == product.id) it.copy(quantity = it.quantity + 1) else it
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

        composable<Destination.Carts> {
            CartsScreen(
                items = cartItems,
                onIncreaseQuantity = { id ->
                    cartItems = cartItems.map {
                        if (it.id == id) it.copy(quantity = it.quantity + 1) else it
                    }
                },
                onDecreaseQuantity = { id ->
                    cartItems = cartItems.mapNotNull {
                        when {
                            it.id != id -> it
                            it.quantity > 1 -> it.copy(quantity = it.quantity - 1)
                            else -> null
                        }
                    }
                },
                onRemoveItem = { id ->
                    cartItems = cartItems.filterNot { it.id == id }
                },
                onBackClick = { navController.popBackStack() },
                onCheckoutClick = { total ->
                    cartItems = emptyList()
                    navController.popBackStack()
                }
            )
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
            val route = entry.toRoute<Destination.CommentDetail>()
            CommentDetailScreen(
                commentId = route.commentId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}