package com.example.deliveryapp.presentation.boarding

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.deliveryapp.R
import com.example.deliveryapp.presentation.components.ButtonNav
import com.example.deliveryapp.ui.theme.orange

@Composable
fun BoardingSecond(
    onSkipAuth: () -> Unit,
    onSignIn: () -> Unit,
    onSignUp: () -> Unit,
    navigateToPrevious: () -> Unit,
    modifier: Modifier = Modifier
) {

    BackHandler { navigateToPrevious() }

    Box(modifier = modifier.fillMaxSize().background(orange)){

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(R.drawable.illustration),
                contentDescription = "boarding image 2",
                modifier = Modifier.fillMaxWidth().weight(1f)
            )

            Spacer(modifier = Modifier.height(71.dp))

            Row {
                ButtonNav(
                    onAction = { onSignIn() },
                    buttonContent = "Sign in",
                    fontSize = 24,
                    contentColor = Color.Black,
                    buttonColor = Color.White,
                    width = 158,
                    height = 69
                )

                Spacer(modifier = Modifier.width(15.dp))

                ButtonNav(
                    onAction = { onSignUp() },
                    buttonContent = "Sign in",
                    fontSize = 24,
                    contentColor = Color.Black,
                    buttonColor = Color.White,
                    width = 158,
                    height = 69
                )
            }

            Spacer(modifier = Modifier.height(41.dp))

            Row {
                Image(
                    painter = painterResource(R.drawable.pag),
                    contentDescription = "unchecked pag",
                    modifier = Modifier.size(10.dp).clickable(onClick = {navigateToPrevious})
                )

                Spacer(modifier = Modifier.width(8.dp))

                Image(
                    painter = painterResource(R.drawable.selected_pag),
                    contentDescription = "selected pag",
                    modifier = Modifier.size(10.dp)
                )
            }

            Spacer(modifier = Modifier.height(29.dp))

            Text(
                text = "Skip authorization",
                fontSize = 18.sp,
                color = Color.Black,
                modifier = Modifier.clickable(onClick = {onSkipAuth()})
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Preview
@Composable
private fun BoardingSecondPrev() {
    BoardingSecond(
        {},{}, {},{}
    )
}