package com.example.deliveryapp.presentation.components

import androidx.compose.foundation.focusable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.deliveryapp.navigation.bottom.BottomDestination
import com.example.deliveryapp.navigation.top.TopDestination
import com.example.deliveryapp.ui.theme.orange

@Composable
fun BottomIconButton(
    icon: Painter,
    destination: BottomDestination,
    navHostController: NavHostController,
    modifier: Modifier = Modifier
) {
    val focusRequester = remember { FocusRequester() }
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused = interactionSource.collectIsFocusedAsState().value

    val iconColor = if (isFocused) orange else Color.Unspecified

    IconButton(
        onClick = {
            focusRequester.requestFocus()
            navHostController.navigate(destination)
        }
    ) {
        Icon(
            painter = icon,
            contentDescription = "bottom icon",
            modifier = Modifier.size(28.dp)
                .focusRequester(focusRequester)
                .focusable(interactionSource= interactionSource),
            tint = iconColor
        )
    }
}