package com.example.dummyjsonapp.data.remote


import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query
import retrofit2.http.Body
import retrofit2.http.PATCH
import com.example.dummyjsonapp.data.remote.UpdateUserRequest

interface UsersService {

    @GET("users")
    suspend fun getUsers(
        @Query("limit") limit: Int = 0
    ): UsersResponse

    @GET("users/{id}")
    suspend fun getUser(
        @Path("id") id: Int
    ): User

    @GET("users/search")
    suspend fun searchUsers(
        @Query("q") query: String
    ): UsersResponse

    @PATCH("users/{id}")
    suspend fun updateUser(
        @Path("id") id: Int,
        @Body request: UpdateUserRequest
    ): User
}