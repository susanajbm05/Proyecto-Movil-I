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

    val auth: AuthService by lazy {
        retrofit.create(AuthService::class.java)
    }

    val posts: PostsService by lazy {
        retrofit.create(PostsService::class.java)
    }

    val recipes: RecipesService by lazy {
        retrofit.create(RecipesService::class.java)
    }
    val users: UsersService by lazy {
        retrofit.create(UsersService::class.java)
    }
}
