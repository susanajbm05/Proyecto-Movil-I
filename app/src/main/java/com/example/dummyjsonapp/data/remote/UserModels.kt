package com.example.dummyjsonapp.data.remote


import kotlinx.serialization.Serializable

@Serializable
data class UsersResponse(
    val users: List<User>,
    val total: Int,
    val skip: Int,
    val limit: Int
)

@Serializable
data class User(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val maidenName: String,
    val age: Int,
    val gender: String,
    val email: String,
    val phone: String,
    val username: String,
    val image: String
)
@Serializable
data class UpdateUserRequest(
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val age: Int,
    val gender: String
)