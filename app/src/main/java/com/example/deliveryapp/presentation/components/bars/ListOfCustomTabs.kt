package com.example.deliveryapp.presentation.components.bars

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.deliveryapp.presentation.common.CategoryInfoUi

@Composable
fun ListOfCustomTabs(
    categoryList: List<CategoryInfoUi>,
    onCategory: (id: Int) -> Unit,
    modifier: Modifier = Modifier
) {

    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(11.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items(categoryList.size) {
            CustomTab(
                title = categoryList[it].title,
                modifier = Modifier.clickable(onClick = {onCategory(categoryList[it].id)}),
            )
        }
    }
}

@Preview
@Composable
private fun ListOfCustomTabsPrev() {
    ListOfCustomTabs(
        categoryList = listOf(
            CategoryInfoUi(
                id = 0,
                title = "Foods"
            ),
            CategoryInfoUi(
                id = 1,
                title = "Drinks"
            )
        ),
        onCategory = {}
    )
}