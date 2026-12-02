
package com.example.dummyjsonapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.dummyjsonapp.ui.screens.CommentDetailScreen
import com.example.dummyjsonapp.ui.screens.CommentsByPostScreen
import com.example.dummyjsonapp.ui.screens.CommentsScreen
import com.example.dummyjsonapp.ui.screens.HomeScreen
import com.example.dummyjsonapp.ui.screens.QuotesScreen
import com.example.dummyjsonapp.ui.screens.QuoteDetailScreen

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
                onOpenComments = {
                    navController.navigate(Destination.Comments)
                },
                onOpenQuotes = {
                    navController.navigate(Destination.Quotes)
                }
            )
        }

        composable<Destination.Comments> {
            CommentsScreen(
                onOpenDetail = { id ->
                    navController.navigate(Destination.CommentDetail(id))
                },
                onOpenByPost = {
                    navController.navigate(Destination.CommentsByPost)
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<Destination.CommentsByPost> {
            CommentsByPostScreen(
                onOpenDetail = { id ->
                    navController.navigate(Destination.CommentDetail(id))
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<Destination.CommentDetail> { entry ->
            val route = entry.toRoute<Destination.CommentDetail>()

            CommentDetailScreen(
                commentId = route.commentId,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<Destination.Quotes> {
            QuotesScreen(
                onOpenDetail = { id ->
                    navController.navigate(Destination.QuoteDetail(id))
                },
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<Destination.QuoteDetail> { entry ->
            val route = entry.toRoute<Destination.QuoteDetail>()

            QuoteDetailScreen(
                quoteId = route.quoteId,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
