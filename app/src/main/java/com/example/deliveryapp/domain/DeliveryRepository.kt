package com.example.deliveryapp.domain

import com.example.deliveryapp.presentation.common.CategoryInfoUi
import com.example.deliveryapp.presentation.common.ProductInfoUi

interface DeliveryRepository {
    suspend fun getCategories(): List<CategoryInfoUi>
    suspend fun getProducts(): List<ProductInfoUi>
}