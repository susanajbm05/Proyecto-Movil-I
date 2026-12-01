package com.example.dummyjsonapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface TodosService {

    @GET("todos")
    suspend fun getTodos(
        @Query("limit") limit: Int = 0
    ): TodosResponse

    @GET("todos/{id}")
    suspend fun getTodo(
        @Path("id") id: Int
    ): Todo

    @GET("todos/user/{userId}")
    suspend fun getTodosByUser(
        @Path("userId") userId: Int
    ): TodosResponse
}