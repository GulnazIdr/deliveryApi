package com.example.deliveryapp.presentation.common

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.deliveryapp.domain.DeliveryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DeliveryViewmodel @Inject constructor(
    private val repository: DeliveryRepository
): ViewModel() {

    var categoryList = emptyList<CategoryInfoUi>()
    var productList = emptyList<ProductInfoUi>()

    init {
        getCategories()
        getProducts()
    }

    fun getCategories(){
        viewModelScope.launch {
            categoryList = repository.getCategories()
        }
    }

    fun getProducts(){
        viewModelScope.launch {
            productList = repository.getProducts()
        }
    }
}