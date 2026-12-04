package com.example.dummyjsonapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.dummyjsonapp.ui.screens.AuthScreen
import com.example.dummyjsonapp.ui.screens.CommentDetailScreen
import com.example.dummyjsonapp.ui.screens.CommentsByPostScreen
import com.example.dummyjsonapp.ui.screens.CommentsScreen
import com.example.dummyjsonapp.ui.screens.HomeScreen
import com.example.dummyjsonapp.ui.screens.PostDetailScreen
import com.example.dummyjsonapp.ui.screens.PostsScreen
import com.example.dummyjsonapp.ui.screens.QuoteDetailScreen
import com.example.dummyjsonapp.ui.screens.QuotesScreen
import com.example.dummyjsonapp.ui.screens.RecipeDetailScreen
import com.example.dummyjsonapp.ui.screens.RecipesScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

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
                onOpenQuotes = { navController.navigate(Destination.Quotes) }
            )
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
