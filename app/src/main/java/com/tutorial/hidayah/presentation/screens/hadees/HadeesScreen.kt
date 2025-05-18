package com.tutorial.hidayah.presentation.screens.hadees

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tutorial.hidayah.R


val hadithList = listOf(
    Hadith("Importance of Intention", "The reward of deeds depends upon the intentions..."),
    Hadith("Kindness to Parents", "The Prophet (ﷺ) said, 'The one who severs the ties..."),
    Hadith("Significance of Prayer", "The Prophet (ﷺ) said, 'The most beloved deeds to Allah..."),
    Hadith(
        "Truthfulness and Lying",
        "The Prophet (ﷺ) said, 'Truthfulness leads to righteousness..."
    ),
    Hadith("The Reward for Patience", "The Prophet (ﷺ) said, 'No fatigue, nor disease..."),
    Hadith("Supplication for Forgiveness", "The Prophet (ﷺ) said, 'Whoever says, 'Subhan Allah..."),
    Hadith("The Best Charity", "The Prophet (ﷺ) said, 'The best charity is that which is given..."),
    Hadith("Good Manners", "The Prophet (ﷺ) said, 'The best among you are those who have..."),
    Hadith("The Power of Dua", "The Prophet (ﷺ) said, 'Nothing is more honorable in the sight..."),
    Hadith(
        "Love for the Prophet",
        "The Prophet (ﷺ) said, 'None of you will have faith till he loves me..."
    )
)

data class Hadith(val title: String, val text: String)

@Composable
fun DuaSection() {
    val gradient = Brush.verticalGradient(
        colors = listOf(Color.Transparent, Color.Black), // Transparent to solid black
        startY = 0f, // Start at the top (opaque)
        endY = Float.POSITIVE_INFINITY // End at the bottom (transparent)
    )
    Box(Modifier.fillMaxWidth()) {
        Image(
            painterResource(R.drawable.masjid_hero_dua3), null,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .alpha(0.7f)
                .size(230.dp)
                .padding(bottom = 70.dp)
        )
        Text(
            "Dua & Zikr", fontSize = 18.sp, fontFamily = FontFamily(Font(R.font.poppins_medium)),
            modifier = Modifier.padding(top = 8.dp, start = 10.dp), fontWeight = FontWeight.Bold
        )
        LazyRow(
            modifier = Modifier.padding(top = 45.dp),
            contentPadding = PaddingValues(horizontal = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(hadithList) { hadith ->
                Column(
                    modifier = Modifier
                        .shadow(
                            elevation = 2.dp,
                            shape = RoundedCornerShape(10.dp),
                            spotColor = Color(0x402A2A2A)
                        )
                        .clip(
                            RoundedCornerShape(10.dp)
                        )
                        .width(300.dp)
                        .background(
                            MaterialTheme.colorScheme.surface
                        )
                        .padding(vertical = 8.dp, horizontal = 16.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        text = hadith.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = hadith.text,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface

                    )
                }
            }
        }

    }
}
