package com.example.deliveryapp.presentation.components

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.deliveryapp.ui.theme.orange

@Composable
fun ButtonNav(
    onAction: () -> Unit,
    buttonContent: String,
    fontSize: Int,
    contentColor: Color,
    buttonColor: Color,
    width: Int = 0,
    height: Int,
    modifier: Modifier = Modifier
) {

    Button(
        onClick = {onAction()},
        colors = ButtonColors(
            containerColor = buttonColor,
            contentColor = contentColor,
            disabledContentColor = Color.Gray,
            disabledContainerColor = Color.Black
        ),
        modifier = modifier.clip(RoundedCornerShape(30.dp)).width(width.dp).height(height.dp)
    ) {
        Text(
            text = buttonContent,
            fontSize = fontSize.sp,
            color = contentColor
        )
    }
}

@Preview
@Composable
private fun ButtonNavPreview() {
    ButtonNav(
        onAction = {},
        fontSize = 10,
        contentColor = Color.White,
        buttonColor = orange,
        width = 100,
        height = 30,
        buttonContent = "sign up"
    )
}