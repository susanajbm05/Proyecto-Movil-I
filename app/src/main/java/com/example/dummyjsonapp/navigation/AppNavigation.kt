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
import com.example.dummyjsonapp.ui.screens.UsersScreen
import com.example.dummyjsonapp.ui.screens.TodosScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(navController, startDestination = Destination.Home, modifier = modifier) {
        composable<Destination.Home> {
            HomeScreen(
                onOpenComments = {
                    navController.navigate(Destination.Comments)
                },
                onOpenUsers = {
                    navController.navigate(Destination.Users)
                },
                onOpenTodos = {
                    navController.navigate(Destination.Todos)
                }
            )
        }
        composable<Destination.Todos> {
            TodosScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<Destination.Users> {
            UsersScreen(
                onBack = {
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