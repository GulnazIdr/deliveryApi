package com.example.deliveryapp.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.deliveryapp.data.modules.Product
import com.example.deliveryapp.presentation.common.ProductInfoUi
import com.example.deliveryapp.presentation.components.ProductCard
import kotlin.collections.listOf

@Composable
fun ProductScreen(
    listProducts: List<ProductInfoUi>,
    currentCategoryId: Int,
    modifier: Modifier = Modifier
) {

    Scaffold(
        modifier = modifier.fillMaxSize()
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.padding(it),
            verticalArrangement = Arrangement.spacedBy(30.dp)
        ) {
            items(listProducts.size) {
                val currentProductCategoryList = listProducts.filter{
                    it.categoryId == currentCategoryId
                }

                if (currentProductCategoryList.isNotEmpty())
                    ProductCard(
                        productInfoUi = currentProductCategoryList[it]
                    )
            }
        }
    }
}

@Preview
@Composable
private fun ProductScreenPrev() {
    ProductScreen(
        currentCategoryId = 0,
        listProducts = listOf(
            ProductInfoUi(
                id = 0,
                image = "",
                name = "veggie tomato",
                price = 1.900f,
                categoryId = 0
            ),
    ProductInfoUi(
        id = 1,
        image = "",
        name = "veggie tomato",
        price = 1.900f,
        categoryId = 0
    ),
    ProductInfoUi(
        id = 2,
        image = "",
        name = "veggie tomato",
        price = 1.900f,
        categoryId = 0
    )
    )
    )
}