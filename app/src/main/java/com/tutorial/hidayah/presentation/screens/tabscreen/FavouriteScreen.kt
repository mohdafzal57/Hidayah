package com.tutorial.hidayah.presentation.screens.tabscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.tutorial.hidayah.R

@Composable
fun FavouriteScreen() {
    Box(
        Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Column {
            Image(painter = painterResource(R.drawable.b1),null,
                modifier = Modifier.size(80.dp).align(Alignment.CenterHorizontally))
            Spacer(Modifier.height(16.dp))
            Text(text = "No Favourite yet")
        }
    }
}
