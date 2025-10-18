package com.example.deliveryapp.presentation.registration

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.deliveryapp.R
import com.example.deliveryapp.presentation.components.ButtonNav
import com.example.deliveryapp.presentation.components.InputField
import com.example.deliveryapp.presentation.components.WhiteBox
import com.example.deliveryapp.ui.theme.orange
import com.example.deliveryapp.ui.theme.white

@Composable
fun RegisterScreen(
    onRegister: () -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier
) {

    var email by remember { mutableStateOf("deliver@mail.ru") }
    var password by remember { mutableStateOf("*********") }
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("+7 (777) 777-77-77") }

    Scaffold(
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(it).padding(horizontal = 17.dp)
        ) {
            WhiteBox(
                height = 146,
                roundedCornerShape = RoundedCornerShape(0.dp, 0.dp, 30.dp, 30.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Image(
                    painter = painterResource(R.drawable.main_icon),
                    contentDescription = "main icon",
                    modifier = Modifier.align(Alignment.CenterHorizontally).size(120.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            InputField(
                fieldDescr = "E-mail",
                value = email,
                onValueChanged = {email = it}
            )

            Spacer(modifier = Modifier.height(38.dp))

            InputField(
                fieldDescr = "Password",
                value = password,
                onValueChanged = {password = it}
            )

            Spacer(modifier = Modifier.height(38.dp))

            InputField(
                fieldDescr = "Full name",
                value = name,
                onValueChanged = {name = it}
            )

            Spacer(modifier = Modifier.height(38.dp))

            InputField(
                fieldDescr = "Phone number",
                value = phone,
                onValueChanged = {phone = it}
            )

            Spacer(modifier = Modifier.height(48.dp))

            ButtonNav(
                onAction = {onRegister()},
                buttonContent = "Register now",
                fontSize = 17,
                contentColor = white,
                buttonColor = orange,
                height = 70,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(17.dp))

            ButtonNav(
                onAction = {onCancel()},
                buttonContent = "Cancel",
                fontSize = 17,
                contentColor = white,
                buttonColor = orange,
                height = 70,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Preview
@Composable
private fun RegisterScreenPrev() {
    RegisterScreen(
        onRegister = {},
        onCancel = {}
    )
}