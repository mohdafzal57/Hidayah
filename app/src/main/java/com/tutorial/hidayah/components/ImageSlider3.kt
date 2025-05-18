package com.tutorial.hidayah.components

import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerState
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay


@Composable
fun ImageSlider3(images: List<Int>) {
    val infinite = 1000000000
    // Create independent pager states for each pager
    val pagerState1 = rememberPagerState(
        initialPage = 0,
        initialPageOffsetFraction = 0f,
        pageCount = { infinite }
    )
    val pagerState2 = rememberPagerState(
        initialPage = 1,
        initialPageOffsetFraction = 0f,
        pageCount = { infinite }
    )
    val pagerState3 = rememberPagerState(
        initialPage = 2,
        initialPageOffsetFraction = 0f,
        pageCount = { infinite }
    )

    LaunchedEffect(true) {
        while (true) {
            delay(2000L) // delay before each scroll animation

            if (!pagerState1.isScrollInProgress) {
                pagerState1.animateScrollToPage(
                    pagerState1.currentPage + 1,
                    animationSpec = tween(600)
                )
            }

            if (!pagerState2.isScrollInProgress) {
                pagerState2.animateScrollToPage(
                    pagerState2.currentPage + 1,
                    animationSpec = tween(600)
                )
            }

            if (!pagerState3.isScrollInProgress) {
                pagerState3.animateScrollToPage(
                    pagerState3.currentPage + 1,
                    animationSpec = tween(600)
                )
            }
        }
    }


    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Use different pagerState for each SlidingImages3
        SlidingImages3(
            pagerState = pagerState1,
            images = images,
            modifier = Modifier.weight(2f)  // Ensures equal width for the first pager
        )
        Spacer(Modifier.padding(horizontal = 8.dp))
        SlidingImages3(
            pagerState = pagerState2,
            images = images,
            modifier = Modifier.weight(1f)  // Ensures equal width for the second pager
        )
        Spacer(Modifier.padding(horizontal = 8.dp))
        SlidingImages3(
            pagerState = pagerState3,
            images = images,
            modifier = Modifier.weight(1f)  // Ensures equal width for the third pager
        )
    }
}

@Composable
fun SlidingImages3(pagerState: PagerState, images: List<Int>, modifier: Modifier = Modifier) {
        HorizontalPager(
            state = pagerState,
            modifier = modifier.fillMaxWidth()  // Use the provided modifier (with weight)
        ) { page ->
            ImagePagerItem3(image = images[page % images.size])
        }
}

@Composable
fun ImagePagerItem3(image: Int) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
    ) {
        Image(
            painter = painterResource(id = image),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
    }
}
