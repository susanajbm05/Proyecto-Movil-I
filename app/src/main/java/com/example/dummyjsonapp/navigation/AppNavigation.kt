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
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.dummyjsonapp.ui.screens.CheckoutScreen
import com.example.dummyjsonapp.ui.screens.ContenidoBellezaScreen
import com.example.dummyjsonapp.ui.screens.DetalleContenidoBellezaScreen
import com.example.dummyjsonapp.ui.screens.guiasBelleza
import com.example.dummyjsonapp.ui.screens.novedadesBelleza
import androidx.navigation.toRoute
import com.example.dummyjsonapp.ui.screens.beautyProducts
import com.example.dummyjsonapp.ui.theme.BeautyShopTheme
import com.example.dummyjsonapp.ui.screens.BeautyProductItem
import com.example.dummyjsonapp.ui.screens.ProductDetailScreen
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.unit.dp
import com.example.dummyjsonapp.ui.screens.UsersScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    var cartItems by remember { mutableStateOf<List<CartItemUi>>(emptyList()) }
    val cartCount = cartItems.sumOf { it.quantity }
    var customerName by rememberSaveable { mutableStateOf<String?>(null) }
    var customerId by rememberSaveable { mutableStateOf<Int?>(null) }


    fun addToCart(product: BeautyProductItem) {
        cartItems = if (cartItems.any { it.id == product.id }) {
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


    NavHost(
        navController = navController,
        startDestination = Destination.Home,
        modifier = modifier
    ) {
        composable<Destination.Home> {
            HomeScreen(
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
                    onOpenAccount = {
                        if ((customerId ?: 0) > 0) {
                            navController.navigate(Destination.Users)
                        } else {
                            navController.navigate(Destination.Auth())
                        }
                    },
                    onOpenDetail = { id -> navController.navigate(Destination.ProductDetail(id)) },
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

        composable<Destination.ProductDetail> { entry ->
            val productId = entry.toRoute<Destination.ProductDetail>().productId

            BeautyShopTheme {
                ProductDetailScreen(
                    product = beautyProducts.find { it.id == productId },
                    onBack = { navController.popBackStack() },
                    onOpenCart = { navController.navigate(Destination.Carts) },
                    onAddToCart = ::addToCart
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
                        navController.navigate(Destination.Checkout)
                    }
                )
            }
        }
        composable<Destination.Users> {
            BeautyShopTheme {
                UsersScreen(
                    userId = customerId,
                    onBack = { navController.popBackStack() },
                    onLogout = {
                        customerName = null
                        customerId = null

                        navController.navigate(Destination.Auth()) {
                            popUpTo<Destination.Users> {
                                inclusive = true
                            }
                        }
                    }
                )
            }
        }

        composable<Destination.Auth> { entry ->
            val route = entry.toRoute<Destination.Auth>()

            AuthScreen(
                onBack = { navController.popBackStack() },
                forCheckout = route.forCheckout,
                onSignedIn = { name, id ->
                    customerName = name
                    customerId = id
                    navController.popBackStack()

                    if (route.forCheckout) {
                        navController.navigate(Destination.Checkout)
                    } else {
                        navController.navigate(Destination.Users)
                    }
                }
            )
        }

        composable<Destination.Checkout> {
            BeautyShopTheme {
                CheckoutScreen(
                    customerName = customerName.orEmpty(),
                    items = cartItems,
                    onBack = { navController.popBackStack() },
                    onConfirm = {
                        if (cartItems.isNotEmpty()) {
                            navController.navigate(Destination.OrderConfirmed) {
                                popUpTo<Destination.Carts> { inclusive = true }
                            }
                            cartItems = emptyList()
                        }
                    }
                )
            }
        }

        composable<Destination.OrderConfirmed> {
            BeautyShopTheme {
                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        text = "Pedido confirmado",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Button(onClick = {
                        navController.navigate(Destination.Products) {
                            popUpTo(navController.graph.startDestinationId)
                            launchSingleTop = true
                        }
                    }) {
                        Text("Volver al catálogo")
                    }
                }
            }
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
            ContenidoBellezaScreen(
                titulo = "Novedades",
                entradas = novedadesBelleza,
                onOpenDetail = { id ->
                    navController.navigate(Destination.PostDetail(id))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable<Destination.PostDetail> { entry ->
            val id = entry.toRoute<Destination.PostDetail>().postId

            DetalleContenidoBellezaScreen(
                titulo = "Novedades",
                entrada = novedadesBelleza.find { it.id == id },
                onOpenProduct = { productId ->
                    navController.navigate(Destination.ProductDetail(productId))
                },
                onBack = { navController.popBackStack() }
            )
        }


        composable<Destination.Recipes> {
            ContenidoBellezaScreen(
                titulo = "Guías de belleza",
                entradas = guiasBelleza,
                onOpenDetail = { id ->
                    navController.navigate(Destination.RecipeDetail(id))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable<Destination.RecipeDetail> { entry ->
            val id = entry.toRoute<Destination.RecipeDetail>().recipeId

            DetalleContenidoBellezaScreen(
                titulo = "Guías de belleza",
                entrada = guiasBelleza.find { it.id == id },
                onOpenProduct = { productId ->
                    navController.navigate(Destination.ProductDetail(productId))
                },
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



