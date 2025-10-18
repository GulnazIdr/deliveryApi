package com.example.deliveryapp.presentation.components.bars

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
fun SelectLocationBar(
    onValueChanged: (value: String) -> Unit,
    onLocation: () -> Unit,
    onSearch: () -> Unit,
    modifier: Modifier = Modifier
) {
    var value by remember { mutableStateOf("") }
    var isHintVisible by remember { mutableStateOf(true) }
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        BasicTextField(
            value = value,
            onValueChange = {
                value = it
                onValueChanged(it)
                            },
            textStyle = TextStyle(
                fontSize = 17.sp,
                color = grey
            ),
            modifier  = Modifier.onFocusChanged{isHintVisible = !it.isFocused},
            singleLine = true
        )
        if (isHintVisible)
        Text(
            text = "Select the delivery address",
            fontSize = 18.sp,
            color = grey,
        )

        Spacer(modifier = Modifier.width(5.dp))

        IconButton(
            onClick = {onLocation()}
        ) {
            Icon(
                painter = painterResource(R.drawable.location_icon),
                contentDescription = "lcoation icon",
                modifier = Modifier.size(24.dp),
                tint = Color.Unspecified
            )
        }

        Spacer(modifier = Modifier.width(43.dp))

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

@Preview
@Composable
private fun SelectLocationBarPrev() {
    SelectLocationBar(
        onValueChanged = {},
        onLocation = {},
        onSearch = {}
    )
}