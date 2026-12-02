package com.example.dummyjsonapp.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class CommentsResponse(val comments: List<Comment>)

@Serializable
data class Comment(
    val id: Int,
    val body: String,
    val postId: Int,
    val likes: Int,
    val user: CommentUser
)

@Serializable
data class CommentUser(
    val username: String,
    val fullName: String
)