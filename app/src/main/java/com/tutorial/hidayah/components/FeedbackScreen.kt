package com.tutorial.hidayah.components

/*
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.ModalBottomSheetLayout
import androidx.compose.material.ModalBottomSheetValue
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.painterResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.app.R // Replace with your package name

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RatingBottomSheet()
        }
    }
}

@Composable
fun RatingBottomSheet() {
    var showBottomSheet by remember { mutableStateOf(false) }
    var selectedRating by remember { mutableStateOf(0) }

    // Open BottomSheet when button is clicked
    Button(onClick = { showBottomSheet = true }) {
        Text(text = "Rate Us")
    }

    // Modal Bottom Sheet
    if (showBottomSheet) {
        ModalBottomSheetLayout(
            sheetState = rememberModalBottomSheetState(ModalBottomSheetValue.Hidden),
            sheetContent = {
                RatingSheetContent(
                    selectedRating = selectedRating,
                    onRatingChanged = { rating ->
                        selectedRating = rating
                    },
                    onDismissRequest = { showBottomSheet = false }
                )
            }
        )
    }
}

@Composable
fun RatingSheetContent(
    selectedRating: Int,
    onRatingChanged: (Int) -> Unit,
    onDismissRequest: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        // Title of Bottom Sheet
        Text(
            text = "Rate Us",
            fontSize = 20.sp,
            color = Color.Black,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Star rating section
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Loop to create 5 clickable stars
            for (i in 1..5) {
                Star(
                    isSelected = i <= selectedRating,
                    onClick = { onRatingChanged(i) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Submit button
        Button(
            onClick = {
                // Handle rating submission
                onDismissRequest() // Close the bottom sheet
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Submit Rating")
        }
    }
}

@Composable
fun Star(isSelected: Boolean, onClick: () -> Unit) {
    val starIcon = if (isSelected) {
        painterResource(id = R.drawable.ic_star_filled) // Replace with your filled star drawable
    } else {
        painterResource(id = R.drawable.ic_star_empty) // Replace with your empty star drawable
    }

    Image(
        painter = starIcon,
        contentDescription = "Star Rating",
        modifier = Modifier
            .size(40.dp)
            .padding(4.dp)
            .clickable(onClick = onClick)
    )
}
*/
