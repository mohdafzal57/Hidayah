package com.tutorial.hidayah.presentation.screens.tabscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun JuzScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        JuzScreenHome()
    }
}

data class Juz(
    val number: Int,
    val arabicName: String,
    val englishName: String,
)

val juzList = listOf(
    Juz(1, "الٓمٓ", "Alif Lam Meem"),
    Juz(2, "سَيَقُولُ", "Sayaqulu"),
    Juz(3, "تِلۡكَ ٱلرُّسُلُ", "Tilkal Rusul"),
    Juz(4, "لَن تَنَالُواْ", "Lan Tanaaloo"),
    Juz(5, "وَٱلۡمُحۡصَنَـٰتُ", "Wal Mohsanat"),
    Juz(6, "لَا يُحِبُّ ٱللَّهُ", "La Yuhibbullah"),
    Juz(7, "وَإِذَا سَمِعُواْ", "Wa Iza Sami'uu"),
    Juz(8, "وَلَوۡ أَنَّنَا", "Wa Lau Annana"),
    Juz(9, "قَالَ ٱلۡمَلَأُ", "Qaalal Mala"),
    Juz(10, "وَٱعۡلَمُواْ", "Wa A'lamu"),
    Juz(11, "يَعۡتَذِرُونَ", "Yatazeroon"),
    Juz(12, "وَمَا مِن دَآبَّةٍ", "Wa Mamin Da'abat"),
    Juz(13, "وَمَا أُبَرِّئُ", "Wa Ma Ubarri'u"),
    Juz(14, "رُبَمَا", "Rubama"),
    Juz(15, "سُبۡحَٰنَ ٱلَّذِي", "Subhana-l-Ladhi"),
    Juz(16, "قَالَ أَلَمۡ", "Qaal Alam"),
    Juz(17, "ٱقۡتَرَبَ", "Iqtarabat"),
    Juz(18, "قَدۡ أَفۡلَحَ", "Qad Aflaha"),
    Juz(19, "وَقَالَ ٱلَّذِينَ", "Wa Qalalladhina"),
    Juz(20, "عَمَّنۡ خَلَقَ", "Amman Khalaq"),
    Juz(21, "أُتۡلُ", "Utlu"),
    Juz(22, "وَمَن يَقۡنُتۡ", "Wa Manyaqnut"),
    Juz(23, "وَمَا لِيَ", "Wa Mali"),
    Juz(24, "فَمَنۡ أَظۡلَمُ", "Faman Azlam"),
    Juz(25, "إِلَيۡهِ يُرَدُّ", "Ilaihi Yuraddu"),
    Juz(26, "حَمٓ", "Ha Meem"),
    Juz(27, "قَالَ فَمَا خَطۡبُكُم", "Qaal Fama Khatbukum"),
    Juz(28, "قَدۡ سَمِعَ ٱللَّهُ", "Qad Sami'a Allah"),
    Juz(29, "تَبَٰرَكَ ٱلَّذِي", "Tabarakalladhi"),
    Juz(30, "عَمَّ", "Amma")
)


@Composable
fun JuzScreenHome() {
    LazyColumn {
        items(juzList) { juz ->
            Box(
                modifier = Modifier.fillMaxWidth()
            ) {
                JuzItem(juz = juz)
            }
        }
    }
}

@Composable
fun JuzItem(juz: Juz) {
    val cardColor = Brush.linearGradient(
        listOf(
            MaterialTheme.colorScheme.background.copy(0.5f),
            MaterialTheme.colorScheme.primary.copy(0.03f)
        )
    ) /*0xFFE8F7FA*/
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .border(1.dp, cardColor, MaterialTheme.shapes.large)
            .clip(MaterialTheme.shapes.large)
            .background(cardColor)
    ) { /*Color(0xFFDBEEF6)*/
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = juz.arabicName, fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.headlineLarge.copy(
                        shadow = Shadow(
                            color = MaterialTheme.colorScheme.primary.copy(0.2f), // Shadow color
                            offset = Offset(0f, 8f), // X and Y offsets
                            blurRadius = 5f // Blur radius
                        )
                    ),
                )
                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 4.dp).height(1.dp).width(150.dp).background(
                        Brush.linearGradient(
                            listOf(Color.Transparent, Color.Gray.copy(0.2f)),
                            )),
                        color = Color.Transparent
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = juz.englishName,
                        color = Color.Gray,
                        fontSize = MaterialTheme.typography.labelSmall.fontSize
                    )
                    Spacer(Modifier.width(8.dp))

                    Box(
                        modifier = Modifier
                            .clip(CircleShape)
                            .size(16.dp) // Set an equal width and height to make the Box circular
                            .background(MaterialTheme.colorScheme.primaryContainer.copy(0.1f)),
                    ) {
                        Text(
                            text = juz.number.toString(),
                            color = Color.Gray,
                            lineHeight = 1.sp,
                            fontSize = MaterialTheme.typography.labelSmall.fontSize,
                            modifier = Modifier.align(Alignment.Center),

                            )
                    }
                }
            }
        }
    }
}