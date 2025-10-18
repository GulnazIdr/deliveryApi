package com.example.deliveryapp.presentation.registration

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.deliveryapp.presentation.components.ButtonNav
import com.example.deliveryapp.presentation.components.InputField
import com.example.deliveryapp.presentation.components.WhiteBox
import com.example.deliveryapp.ui.theme.orange
import com.example.deliveryapp.ui.theme.white

@Composable
fun LoginScreen(
    onLogin: () -> Unit,
    modifier: Modifier = Modifier
) {
    var email by remember { mutableStateOf("deliver@mail.r") }
    var password by remember { mutableStateOf("********") }
    Scaffold(
        modifier = modifier
    ) { padding ->
        Column(
            modifier = Modifier.padding(horizontal = 17.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            WhiteBox(
                height = 360,
                roundedCornerShape = RoundedCornerShape(0.dp, 0.dp, 30.dp, 30.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(68.dp))

            InputField(
                fieldDescr = "E-mail",
                value = email,
                onValueChanged = {email = it}
            )

            Spacer(modifier = Modifier.height(37.dp))

            InputField(
                fieldDescr = "Password",
                value = password,
                onValueChanged = {password = it}
            )

            Spacer(modifier = Modifier.height(53.dp))

            Text(
                text = "Forgot password?",
                color = orange,
                fontSize = 17.sp,
                modifier = Modifier.clickable(onClick = {}).align(Alignment.Start)
            )

            Spacer(modifier = Modifier.height(30.dp))

            ButtonNav(
                onAction = {onLogin()},
                buttonContent = "Login",
                modifier = Modifier.fillMaxWidth(),
                height = 70,
                buttonColor = orange,
                contentColor = white,
                fontSize = 17
            )
        }
    }
}

@Preview
@Composable
private fun LoginScreenPreview() {
    LoginScreen(
        {}
    )
}