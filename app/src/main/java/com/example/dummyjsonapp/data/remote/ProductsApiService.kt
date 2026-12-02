package com.example.dummyjsonapp.data.remote

import retrofit2.http.GET

interface ProductsApiService {
    @GET("products")
    suspend fun getProducts(): ProductsResponse
}