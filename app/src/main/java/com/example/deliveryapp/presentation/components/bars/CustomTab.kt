package com.example.deliveryapp.presentation.components.bars

import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.deliveryapp.ui.theme.grey
import com.example.deliveryapp.ui.theme.orange

@Composable
fun CustomTab(
    title: String,
    modifier: Modifier = Modifier
) {
    val focusRequester = remember { FocusRequester() }
    val interactionSource = remember { MutableInteractionSource() }
    var isFocused = interactionSource.collectIsFocusedAsState().value

    LaunchedEffect(Unit) {
        isFocused = if (title == "Foods") true else false
    }

    val textColor = if (isFocused ) orange else grey

    Column (
        modifier = modifier
            .width(IntrinsicSize.Max)
            .focusRequester(focusRequester)
            .focusable(interactionSource = interactionSource)
            .clickable(onClick = {focusRequester.requestFocus()})
    ){
        Text(
            text = title,
            color = textColor,
            fontSize = 17.sp
        )

        if (isFocused)
        HorizontalDivider(
            thickness = 3.dp,
            color = orange,
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview
@Composable
private fun CustomTabPrev() {
    CustomTab(
        title = "Foods"
    )
}