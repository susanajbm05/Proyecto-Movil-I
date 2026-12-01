package com.example.dummyjsonapp.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class TodosResponse(
    val todos: List<Todo>,
    val total: Int,
    val skip: Int,
    val limit: Int
)

@Serializable
data class Todo(
    val id: Int,
    val todo: String,
    val completed: Boolean,
    val userId: Int
)