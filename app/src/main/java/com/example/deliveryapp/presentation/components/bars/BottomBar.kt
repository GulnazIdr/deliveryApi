package com.example.deliveryapp.presentation.components.bars

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.deliveryapp.R
import com.example.deliveryapp.navigation.bottom.Home
import com.example.deliveryapp.presentation.components.BottomIconButton

@Composable
fun BottomBar(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val iconsList = listOf(
        painterResource(R.drawable.home_icon),
        painterResource(R.drawable.cart_icon),
        painterResource(R.drawable.account_icon),
        painterResource(R.drawable.time_icon)
    )

    val iconsDestinations = listOf(Home)

    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 17.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(59.dp)
        ) {
            items(iconsList.size) {
                BottomIconButton(
                    icon = iconsList[it],
                    destination = iconsDestinations[0],
                    navHostController = navController
                )
            }
        }
    }
}

