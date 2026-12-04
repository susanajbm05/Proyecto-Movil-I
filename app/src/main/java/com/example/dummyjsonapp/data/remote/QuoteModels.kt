package com.example.dummyjsonapp.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class QuotesResponse(
    val quotes: List<Quote>
)

@Serializable
data class Quote(
    val id: Int,
    val quote: String,
    val author: String
)