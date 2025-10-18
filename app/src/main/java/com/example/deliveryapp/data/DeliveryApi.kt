package com.example.deliveryapp.data

import com.example.deliveryapp.data.modules.Category
import com.example.deliveryapp.data.modules.Product
import retrofit2.http.GET

interface DeliveryApi {

    @GET("categories")
    suspend fun getCategories(): List<Category>

    @GET("products")
    suspend fun getProducts(): List<Product>
}