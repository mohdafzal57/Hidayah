package com.tutorial.hidayah.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun CustomGradientButton(
    onClick: () -> Unit,
    buttonHeight: Int = 40,
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit
) {
    Box(
        modifier = Modifier
            .height(buttonHeight.dp) // Custom height
            .clip(RoundedCornerShape(30.dp)) // Rounded corners
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFF3FF374),   // Dark Green
                        Color(0xFF00C853)    // Light Green
                    )
                )
            )
            .clickable(onClick = onClick), // Clickable for button behavior
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = modifier,
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            content = content // Pass the content lambda here
        )
    }
}
