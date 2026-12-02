package com.example.dummyjsonapp.data.remote

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface RecipesService {
    @GET("recipes")
    suspend fun getRecipes(@Query("limit") limit: Int = 0): RecipesResponse

    @GET("recipes/{id}")
    suspend fun getRecipe(@Path("id") id: Int): Recipe
}
