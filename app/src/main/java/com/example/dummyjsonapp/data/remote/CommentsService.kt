package com.example.dummyjsonapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface CommentsService {
    @GET("comments")
    suspend fun getComments(@Query("limit") limit: Int = 0): CommentsResponse

    @GET("comments/{id}")
    suspend fun getComment(@Path("id") id: Int): Comment

    @GET("comments/post/{postId}")
    suspend fun getCommentsByPost(
        @Path("postId") postId: Int,
        @Query("limit") limit: Int = 0
    ): CommentsResponse
}
