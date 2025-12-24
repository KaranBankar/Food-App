package com.karan.foodapp.data.model

data class Restaurant(
    val id: Int,
    val name: String,
    val cuisine: String,
    val rating: Double,
    val deliveryTime: String,
    val priceForOne: Int,
    val imageUrl: String
)

