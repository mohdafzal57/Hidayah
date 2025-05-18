package com.tutorial.hidayah.components

import android.annotation.SuppressLint
import android.content.Context
import android.os.VibrationEffect
import android.os.Vibrator
import android.widget.Toast
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun VibratingButton() {
    val context = LocalContext.current

    Button(
        onClick = {
            // Trigger a short vibration
            vibrateDevice(context)
        },
        modifier = Modifier.padding(16.dp)
    ) {
        Text("Press Me")
    }
}

// Function to vibrate the device
@SuppressLint("NewApi")
fun vibrateDevice(context: Context) {
    val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator

    // Check if the device has a vibrator
    if (vibrator.hasVibrator()) {
        // Use VibrationEffect for devices running Android O (API 26) or higher
        val vibrationEffect = VibrationEffect.createOneShot(50, VibrationEffect.DEFAULT_AMPLITUDE)
        vibrator.vibrate(vibrationEffect)
    } else {
        // Show a toast message if the device doesn't have a vibrator
        Toast.makeText(context, "Vibration not supported", Toast.LENGTH_SHORT).show()
    }
}
