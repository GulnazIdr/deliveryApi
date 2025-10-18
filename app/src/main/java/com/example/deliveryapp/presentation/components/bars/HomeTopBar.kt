package com.example.deliveryapp.presentation.components.bars

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun HomeTopBar(
    onValueChanged: (value: String) -> Unit,
    onSearch: () -> Unit,
    onLocation: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isLocation by remember { mutableStateOf(true) }

    if (isLocation)
        SelectLocationBar(
            onLocation = {onLocation()},
            onSearch = {isLocation = false},
            onValueChanged = {it}
        )
    else
        SearchBar(
            onValueChanged = {onValueChanged(it)},
            onCross = {isLocation = true},
            onSearch = {onSearch()}
        )
}

@Preview
@Composable
private fun HomeTopBarPrev() {
    HomeTopBar(
        onValueChanged = {},
        {},{}
    )
}