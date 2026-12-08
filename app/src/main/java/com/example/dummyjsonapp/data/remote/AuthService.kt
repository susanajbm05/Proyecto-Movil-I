package com.example.dummyjsonapp.data.remote

import kotlinx.serialization.Serializable
import retrofit2.http.Body
import retrofit2.http.POST

@Serializable
data class LoginRequest(
    val username: String,
    val password: String
)

@Serializable
data class LoginResponse(
    val id: Int = 0,
    val username: String = "",
    val email: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val gender: String = "",
    val image: String = ""
)

@Serializable
data class RegisterRequest(
    val firstName: String,
    val lastName: String
)

@Serializable
data class RegisterResponse(
    val firstName: String,
    val lastName: String
)

interface AuthService {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse

    @POST("users/add")
    suspend fun register(@Body request: RegisterRequest): RegisterResponse
}