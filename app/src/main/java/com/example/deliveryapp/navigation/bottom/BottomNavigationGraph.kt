package com.example.deliveryapp.navigation.bottom

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.deliveryapp.presentation.home.HomeScreen

@Composable
fun BottomNavigationGraph(
    paddingValues: PaddingValues,
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Home
    ){
        composable<Home> {
            HomeScreen(
                paddingValues = paddingValues
            )
        }
    }
}