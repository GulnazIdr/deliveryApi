package com.example.deliveryapp.data

import android.util.Log
import com.example.deliveryapp.domain.DeliveryRepository
import com.example.deliveryapp.domain.LocalMapper
import com.example.deliveryapp.presentation.common.CategoryInfoUi
import com.example.deliveryapp.presentation.common.ProductInfoUi
import javax.inject.Inject

class DeliveryRepoImpl @Inject constructor(
    private val api: DeliveryApi
): DeliveryRepository, LocalMapper() {
    override suspend fun getCategories(): List<CategoryInfoUi> {
        try {
            return api.getCategories().map { it.toCategoryUi() }
        }catch (e: Exception){
            Log.e("ERROR", e.message.toString())
            return emptyList()
        }
    }

    override suspend fun getProducts(): List<ProductInfoUi> {
        try {
            return api.getProducts().map { it.toProductUi() }
        }catch (e: Exception){
            Log.e("ERROR", e.message.toString())
            return emptyList()
        }
    }
}