package com.example.dummyjsonapp.data.remote


import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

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
}