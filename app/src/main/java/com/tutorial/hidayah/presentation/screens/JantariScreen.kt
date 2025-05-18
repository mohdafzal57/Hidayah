package com.tutorial.hidayah.presentation.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.toSize
import com.tutorial.hidayah.R

val captions = listOf(
    "January",
    "February",
    "March",
    "April",
    "May",
    "June",
    "July",
    "August",
    "September",
    "October",
    "November",
    "December"
)
val jantariImagesList = listOf(
    R.drawable.jan,
    R.drawable.fab,
    R.drawable.mar,
    R.drawable.april,
    R.drawable.may,
    R.drawable.june,
    R.drawable.july,
    R.drawable.aug,
    R.drawable.sep,
    R.drawable.oct,
    R.drawable.nov,
    R.drawable.dec,
)

//val jantariImagesList = listOf(
//    R.drawable.lucknow_jantari_2025_page_0001,
//    R.drawable.lucknow_jantari_2025_page_0002,
//    R.drawable.lucknow_jantari_2025_page_0003,
//    R.drawable.lucknow_jantari_2025_page_0004,
//    R.drawable.lucknow_jantari_2025_page_0005,
//    R.drawable.lucknow_jantari_2025_page_0006,
//    R.drawable.lucknow_jantari_2025_page_0007,
//    R.drawable.lucknow_jantari_2025_page_0008,
//)

@Composable
fun JantariScreen() {
    var offset by remember { mutableStateOf(Offset.Zero) }
    var scale by remember { mutableFloatStateOf(1f) }
    val imageSize = remember { mutableStateOf(Size.Zero) } // Store
    var isZoomed by remember { mutableStateOf(false) }
    val animatedScale by animateFloatAsState(targetValue = scale)
    Scaffold {
        Surface(
            color = MaterialTheme.colorScheme.background,
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            Box(
                modifier = Modifier
                    .pointerInput(Unit) {
                        detectTransformGestures { _, pan, zoom, _ ->
                            scale *= zoom
                            scale = scale.coerceIn(1f, 3f)

                            // Calculate constrained offset
                            val maxX = (imageSize.value.width * (scale - 1)) / 2
                            val maxY = (imageSize.value.height * (scale - 1)) / 2
                            offset = Offset(
                                (offset.x + pan.x).coerceIn(-maxX, maxX),
                                (offset.y + pan.y).coerceIn(-maxY, maxY)
                            )
                        }
                    }.pointerInput(Unit){
                        detectTapGestures(
                            onDoubleTap = {
                                isZoomed = !isZoomed
                                if (isZoomed) {
                                    scale = 2f // Zoom in
                                } else {
                                    scale = 1f // Zoom out
                                    offset = Offset.Zero // Reset offset
                                }
                            }
                        )
                    }
            ) {
                LazyColumn(
                    modifier = Modifier
                        .onGloballyPositioned { coordinates ->
                            imageSize.value = coordinates.size.toSize() // Get image size
                        }
                        .graphicsLayer {
                            scaleX = animatedScale
                            scaleY = animatedScale // if man na k are to -> scale
                            translationX = offset.x
                            translationY = offset.y
                        }
                ) {
                    items(jantariImagesList.size) {
                        JantariCard(caption = captions[it], image = jantariImagesList[it])
                    }
                }
            }

        }
    }
}

@Composable
fun JantariCard(caption: String, image: Int) {
    Column {
        JantariCaption(caption)
        JantariImage(image)
    }
}

@Composable
fun JantariImage(image: Int) {
    Image(
        painter = painterResource(id = image),
        contentDescription = null,
    )
}

@Composable
fun JantariCaption(caption: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        Arrangement.Center
    ) {
        Text(text = caption, fontFamily = FontFamily.SansSerif)
    }
}


