package com.example.deliveryapp.data.modules

data class Product(
    val id: Int,
    val title: String,
    val price: Float,
    val shopId: Int,
    val categoryId: Int,
    val imageUrl: String
)
