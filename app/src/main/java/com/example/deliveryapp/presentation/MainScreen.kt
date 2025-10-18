package com.example.deliveryapp.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.deliveryapp.navigation.bottom.BottomNavigationGraph
import com.example.deliveryapp.presentation.components.bars.BottomBar
import com.example.deliveryapp.ui.theme.white

@Composable
fun MainScreen(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()
    Scaffold(
        bottomBar ={
            BottomBar(
                navController = navController
            )
        },
        modifier = Modifier.background(white)
    ) {
        BottomNavigationGraph(
            paddingValues = it
        )
    }
}

@Preview
@Composable
private fun MainScreenPrev() {
    MainScreen()
}