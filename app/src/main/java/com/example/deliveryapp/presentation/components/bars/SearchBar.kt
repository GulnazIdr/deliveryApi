package com.example.deliveryapp.presentation.components.bars

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.deliveryapp.R
import com.example.deliveryapp.ui.theme.grey

@Composable
fun SearchBar(
    onValueChanged: (value: String) -> Unit,
    onCross: () -> Unit,
    onSearch:() -> Unit,
    modifier: Modifier = Modifier
) {
    var value by remember { mutableStateOf("") }
    var isHintVisible by remember { mutableStateOf(true) }

    Box(
        modifier = modifier
            .height(40.dp)
            .fillMaxWidth().clip(RoundedCornerShape(30.dp)).background(Color.White)
    )
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        BasicTextField(
            value = value,
            onValueChange = {
                value = it
                onValueChanged(it)},
            textStyle = TextStyle(
                fontSize = 17.sp,
                color = grey
            ),
            modifier  = Modifier.width(IntrinsicSize.Min)
                .onFocusChanged{isHintVisible = !it.isFocused},
            singleLine = true
        )

        if (isHintVisible)
        Text(
            text = "Search",
            fontSize = 17.sp,
            color = grey,
            modifier  = Modifier.padding(start = 17.dp)
        )

        Row{
            IconButton(
                onClick = {onCross()}
            ) {
                Icon(
                    painter = painterResource(R.drawable.cross),
                    contentDescription = "cross icon",
                    modifier = Modifier.size(24.dp),
                    tint = Color.Unspecified
                )
            }

            IconButton(
                onClick = {onSearch()}
            ) {
                Icon(
                    painter = painterResource(R.drawable.search_icon),
                    contentDescription = "search icon",
                    modifier = Modifier.size(24.dp),
                    tint = Color.Unspecified
                )
            }
        }
    }
}

@Preview
@Composable
private fun SearchBarPrev() {
    SearchBar(
        onValueChanged = {},
        {},{}
    )
}