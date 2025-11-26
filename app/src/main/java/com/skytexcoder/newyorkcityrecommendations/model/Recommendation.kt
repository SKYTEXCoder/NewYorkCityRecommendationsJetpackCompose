package com.skytexcoder.newyorkcityrecommendations.model

data class Recommendation(
    val id: Int,
    val category: Category,
    val name: String,
    val description: String,
    val address: String,
    val imageUrl: String
)
