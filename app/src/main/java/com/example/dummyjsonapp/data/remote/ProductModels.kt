package com.example.dummyjsonapp.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class ProductsResponse(
    val products: List<ProductDto> = emptyList(),
    val total: Int = 0,
    val skip: Int = 0,
    val limit: Int = 0
)

@Serializable
data class ProductDto(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val category: String,
    val thumbnail: String = ""
)