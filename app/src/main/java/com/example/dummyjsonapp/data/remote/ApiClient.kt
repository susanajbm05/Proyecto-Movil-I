package com.example.dummyjsonapp.data.remote

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object ApiClient {
    private val json = Json { ignoreUnknownKeys = true }

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://dummyjson.com/")
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    val comments: CommentsService by lazy {
        retrofit.create(CommentsService::class.java)
    }
    val users: UsersService by lazy {
        retrofit.create(UsersService::class.java)
    }
    val todos: TodosService by lazy {
        retrofit.create(TodosService::class.java)
    }
}
