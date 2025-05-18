package com.tutorial.hidayah.components
/*
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import com.bumptech.glide.Glide
import com.tutorial.hidayah.R
import java.io.File
import java.io.FileOutputStream

@Composable
fun OverlayAndShareScreen() {
    val context = LocalContext.current

    // Image and icon state
    val images = listOf("R.drawable.dua", "R.drawable.dua","R.drawable.dua","R.drawable.dua",) // Replace with real image paths
    var selectedImage by remember { mutableStateOf<String?>(null) }
    val iconPath = "icon.svg" // Replace with the real SVG path

    // Display selection UI
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Select an Image", style = MaterialTheme.typography.headlineSmall)

        // Display 4 images for selection
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            images.forEach { imagePath ->
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clickable { selectedImage = imagePath }
                        .padding(4.dp)
                ) {
                    Image(
                        painter = painterResource(R.drawable.notes_icon),
                        contentDescription = "Image",
                        modifier = Modifier.size(80.dp),
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (selectedImage != null) {
            Button(onClick = {
                selectedImage?.let {
                    val combinedImage = overlaySvgOnImage(context, it, iconPath)
                    combinedImage?.let { bitmap ->
                        shareImage(context, bitmap)
                    }
                }
            }) {
                Text(text = "Generate and Share")
            }
        }
    }
}

fun overlaySvgOnImage(context: Context, imagePath: String, svgPath: String): Bitmap {
    // Load image as Bitmap
    val imageBitmap = Glide.with(context)
        .asBitmap()
        .load(imagePath)
        .submit()
        .get()

    // Overlay SVG icon
    val canvasBitmap = Bitmap.createBitmap(imageBitmap.width, imageBitmap.height, Bitmap.Config.ARGB_8888)
    val canvas = Canvas(canvasBitmap)
    canvas.drawBitmap(imageBitmap, 0f, 0f, null)

    // Load SVG as Bitmap and draw it
    val svgBitmap = Glide.with(context)
        .asBitmap()
        .load(svgPath)
        .submit()
        .get()

    val iconSize = imageBitmap.width / 4
    val left = imageBitmap.width - iconSize - 20
    val top = imageBitmap.height - iconSize - 20
    canvas.drawBitmap(
        Bitmap.createScaledBitmap(svgBitmap, iconSize, iconSize, true),
        left.toFloat(),
        top.toFloat(),
        null
    )

    return canvasBitmap
}

fun shareImage(context: Context, bitmap: Bitmap) {
    // Save bitmap to cache directory
    val file = File(context.cacheDir, "shared_image.png")
    FileOutputStream(file).use { out ->
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, out)
    }

    val uri = FileProvider.getUriForFile(context, "${context.packageName}.provider", file)

    // Share via Intent
    val shareIntent = Intent(Intent.ACTION_SEND).apply {
        type = "image/png"
        putExtra(Intent.EXTRA_STREAM, uri)
        flags = Intent.FLAG_GRANT_READ_URI_PERMISSION
    }
    context.startActivity(Intent.createChooser(shareIntent, "Share Image"))
}*/
