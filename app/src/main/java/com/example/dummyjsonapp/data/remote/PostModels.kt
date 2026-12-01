package com.example.dummyjsonapp.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class PostsResponse(val posts: List<Post>)

@Serializable
data class Post(
    val id: Int,
    val title: String,
    val body: String,
    val tags: List<String> = emptyList(),
    val reactions: PostReactions,
    val views: Int,
    val userId: Int
)

@Serializable
data class PostReactions(
    val likes: Int,
    val dislikes: Int
)

