package com.tutorial.hidayah.components

import android.content.Context
import android.graphics.Picture
import android.graphics.drawable.PictureDrawable
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.nativeCanvas
import com.caverock.androidsvg.SVG

@Composable
fun SvgImage(
    context: Context,
    resId: Int,
    modifier: Modifier = Modifier,
    maxWidth: Float,
    maxHeight: Float
) {
    // Load the SVG from res/raw
    val svg = SVG.getFromResource(context, resId)
    val picture: Picture = svg.renderToPicture()

    Canvas(modifier = modifier) {
        drawContext.canvas.nativeCanvas.apply {
            // Calculate scale factor to fit within maxWidth and maxHeight
            val scaleX = maxWidth / picture.width
            val scaleY = maxHeight / picture.height
            val scale = minOf(scaleX, scaleY)

            // Save the canvas state
            save()

            // Apply scaling and center the SVG
            translate(
                (size.width - (picture.width * scale)) / 2,
                (size.height - (picture.height * scale)) / 2
            )
            scale(scale, scale)

            // Draw the SVG
            val drawable = PictureDrawable(picture)
            drawable.setBounds(0, 0, picture.width, picture.height)
            drawable.draw(this)

            // Restore the canvas state
            restore()
        }
    }
}

