package com.example.dummyjsonapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PostsService {
    @GET("posts")
    suspend fun getPosts(@Query("limit") limit: Int = 0): PostsResponse

    @GET("posts/{id}")
    suspend fun getPost(@Path("id") id: Int): Post
}
