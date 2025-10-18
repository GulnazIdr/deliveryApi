package com.example.deliveryapp.domain

import com.example.deliveryapp.data.modules.Category
import com.example.deliveryapp.data.modules.Product
import com.example.deliveryapp.presentation.common.CategoryInfoUi
import com.example.deliveryapp.presentation.common.ProductInfoUi

abstract class LocalMapper {
    protected fun Product.toProductUi(): ProductInfoUi{
        return ProductInfoUi(
            id = id,
            image = imageUrl,
            name = title,
            price = price,
            categoryId = categoryId
        )
    }

    protected fun Category.toCategoryUi(): CategoryInfoUi{
        return CategoryInfoUi(
            id = id,
            title = title
        )
    }
}