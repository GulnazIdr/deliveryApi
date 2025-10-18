package com.example.deliveryapp.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import coil.compose.AsyncImage
import coil.compose.SubcomposeAsyncImage
import coil.request.ImageRequest
import com.example.deliveryapp.R
import com.example.deliveryapp.presentation.common.ProductInfoUi
import com.example.deliveryapp.ui.theme.orange

@Composable
fun ProductCard(
    productInfoUi: ProductInfoUi,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(270.dp)
            .width(156.dp)
            .zIndex(0f)
    ) {
        Image(
            painter = painterResource(R.drawable.food),
            contentDescription = "",
            modifier = Modifier.scale(2.5f).zIndex(1f).offset(y = 25.dp).align(Alignment.TopCenter)
        )

        //SubcomposeAsyncImage(
//                model = ImageRequest.Builder(LocalContext.current)
//                    .data(productInfoUi.image)
//                    .diskCacheKey(productInfoUi.name)
//                    .build(),
//                contentDescription = productInfoUi.name,
//                loading = {
//                    CircleLoading()
//                },
//        modifier = Modifier.scale(2.5f).zIndex(1f).offset(y = 25.dp).align(Alignment.TopCenter)
//            )

        Box(
            modifier = Modifier
                .height(212.dp)
                .width(156.dp)
                .clip(RoundedCornerShape(30.dp))
                .background(Color.White)
                .align(Alignment.BottomCenter)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .align(Alignment.BottomCenter),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = productInfoUi.name,
                    textAlign = TextAlign.Center,
                    fontSize = 22.sp,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(36.dp))

                Text(
                    text = "N" + productInfoUi.price.toString().replace('.', ','),
                    textAlign = TextAlign.Center,
                    fontSize = 17.sp,
                    color = orange
                )

                Spacer(modifier = Modifier.height(13.dp))
            }
        }
    }
}

@Preview
@Composable
private fun ProductCardPreview() {
    ProductCard(
        productInfoUi = ProductInfoUi(
            id = 0,
            image = "",
            name = "veggie tomato",
            price = 1.900f,
            categoryId = 1
        )
    )
}