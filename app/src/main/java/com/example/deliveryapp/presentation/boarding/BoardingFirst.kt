package com.example.deliveryapp.presentation.boarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.deliveryapp.R
import com.example.deliveryapp.ui.theme.orange

@Composable
fun BoardingFirst(
    navigateToNext: () -> Unit,
    modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize().background(orange)
    ){
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
         //   verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.onboarding1),
                contentDescription = "boarding image 1",
                modifier = Modifier.fillMaxWidth().weight(1f)
            )

            Text(
                text = "Fastest Delivery 24/7",
                modifier = Modifier.width(293.dp),
                fontSize = 40.sp,
                color = Color.Black,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(28.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.selected_pag),
                    contentDescription = "selected page icon",
                    modifier = Modifier.size(11.dp)
                )

                Spacer(modifier = Modifier.width(7.dp))

                Image(
                    painter = painterResource(R.drawable.pag),
                    contentDescription = "not selected page icon",
                    modifier = Modifier.size(11.dp).clickable(onClick = {navigateToNext()})
                )
            }

        }

    }
}

@Preview
@Composable
private fun BoardingFirstPrev() {
    BoardingFirst(
        {}
    )
}