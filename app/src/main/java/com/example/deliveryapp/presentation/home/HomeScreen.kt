package com.example.deliveryapp.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.deliveryapp.presentation.common.CategoryInfoUi
import com.example.deliveryapp.presentation.common.DeliveryViewmodel
import com.example.deliveryapp.presentation.components.bars.HomeTopBar
import com.example.deliveryapp.presentation.components.bars.ListOfCustomTabs
import com.example.deliveryapp.ui.theme.white

@Composable
fun HomeScreen(
    paddingValues: PaddingValues,
    deliveryViewmodel: DeliveryViewmodel = hiltViewModel(),
    modifier: Modifier = Modifier
) {

//    LaunchedEffect(Unit) {
//        deliveryViewmodel.getCategories()
//        deliveryViewmodel.getProducts()
//    }

    var currentCategoryId by remember { mutableIntStateOf(0) }

    val categoryList = deliveryViewmodel.categoryList
    val productList = deliveryViewmodel.productList

    Box(
        Modifier.fillMaxSize().background(white).padding(paddingValues),
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(horizontal = 17.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            HomeTopBar(
                onValueChanged = { it },
                onSearch = {},
                onLocation = {}
            )

            Spacer(modifier = Modifier.height(19.dp))

            ListOfCustomTabs(
                categoryList = categoryList,
                onCategory = { currentCategoryId = it },
                modifier = Modifier.align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(21.dp))

            ProductScreen(
                listProducts = productList,
                currentCategoryId = currentCategoryId
            )

        }
    }


}

@Preview
@Composable
private fun HomeScreenPreview() {
    HomeScreen(
        paddingValues = PaddingValues()
    )
}