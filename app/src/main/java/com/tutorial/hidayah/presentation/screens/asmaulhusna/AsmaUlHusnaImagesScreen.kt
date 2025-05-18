package com.tutorial.hidayah.presentation.screens.asmaulhusna

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import com.tutorial.hidayah.R

//val jantariImagesList = listOf(
//    R.drawable.jan,
//    R.drawable.fab,
//    R.drawable.mar,
//    R.drawable.april,
//    R.drawable.may,
//    R.drawable.june,
//    R.drawable.july,
//    R.drawable.aug,
//    R.drawable.sep,
//    R.drawable.oct,
//    R.drawable.nov,
//    R.drawable.dec,
//)

val AsmaUlHusnaImageList = listOf(
    R.drawable._9_names_of_allah_asma_ul_husna_urdu_page_0001,
    R.drawable._9_names_of_allah_asma_ul_husna_urdu_page_0002,
    R.drawable._9_names_of_allah_asma_ul_husna_urdu_page_0003,
    R.drawable._9_names_of_allah_asma_ul_husna_urdu_page_0004,
)

fun getAsmaUlHusnaImages(): List<Int> {
    return AsmaUlHusnaImageList
}


@Composable
fun AsmaUlHusnaImagesScreen(){
    val images = getAsmaUlHusnaImages()
    Scaffold{
        Column(Modifier.padding(it)) {
            ImageSlider(images = images)
        }
    }
}


@Composable
fun ImageSlider(images: List<Int>) {
    val pagerState = rememberPagerState { images.size }
    VerticalPager(
        pagerState
    ) {
        Box(modifier = Modifier.fillMaxSize(),contentAlignment = Alignment.Center) {
            ZoomableImage(images[it]){
            }
        }
    }

}
@Composable
fun ZoomableImage(image: Int,zoom: () -> Unit) {
    var scale by remember { mutableStateOf(1f) }
    val scaleAnimated by animateFloatAsState(
        targetValue = scale,
        animationSpec = tween(durationMillis = 300)
    )
    val isZoomedIn = scaleAnimated == 2f
    Image(
        painter = painterResource(id = image),
        contentDescription = null,
        modifier = Modifier
            .pointerInput(Unit) {
                detectTapGestures(
                    onDoubleTap = {
                        zoom()
                        scale = if (scale == 1f) 2f else 1f
                    }
                )
            }
            .graphicsLayer {
                scaleX = scaleAnimated
                scaleY = scaleAnimated
            }
    )
}

