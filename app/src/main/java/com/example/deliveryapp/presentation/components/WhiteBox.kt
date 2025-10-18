package com.example.deliveryapp.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun WhiteBox(
    height: Int,
    width: Int = 0,
    roundedCornerShape: RoundedCornerShape,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit = {}) {
    Box(
        modifier = modifier
            .height(height.dp)
            .width(width.dp)
            .clip(roundedCornerShape)
            .background(Color.White)
    ){
        content()
    }
}