package com.example.deliveryapp.presentation.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun InputField(
    fieldDescr: String,
    value: String,
    onValueChanged:(value: String) -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
    ) {
        Text(
            text = fieldDescr,
            fontSize = 15.sp,
            color = Color.Black.copy(alpha = 0.4f)
        )

        Spacer(modifier = Modifier.height(9.dp))

        BasicTextField(
            value =value,
            onValueChange = { onValueChanged(it) },
            textStyle = TextStyle(
                color = Color.Black,
                fontSize = 17.sp
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        HorizontalDivider(
            thickness = 1.dp,
            color = Color.Black
        )
    }
}

@Preview
@Composable
private fun InputFieldPrev() {
    InputField(
        fieldDescr = "email",
        value = "somethibg",
        onValueChanged = {},
    )
}