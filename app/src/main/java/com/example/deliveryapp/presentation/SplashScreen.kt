package com.example.deliveryapp.presentation

import android.util.Log
import android.window.SplashScreen
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.deliveryapp.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    navigate: () -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(Unit) {
        delay(3000L)
        Log.d("happened", "")
        navigate()
    }
    Box(
        modifier = Modifier.fillMaxSize()
    ){
        Image(
            painter = painterResource(R.drawable.splash_image),
            contentDescription = "splash image",
            modifier = Modifier.fillMaxSize()
        )


    }
}

@Preview
@Composable
private fun SplashScreenPrev() {
    SplashScreen(
        navigate = {}
    )
}