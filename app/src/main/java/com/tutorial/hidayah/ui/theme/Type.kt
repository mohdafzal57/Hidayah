package com.tutorial.hidayah.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.tutorial.hidayah.R

val ArabicCalligraphyFont = FontFamily(
    Font(R.font.sura_names) // Replace with your actual font file name
)

//nastaliq khoob badhiya hai for urdu

val Typography2 = Typography(
    bodyLarge = TextStyle(
        fontFamily = ArabicCalligraphyFont,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp
    )
    // Add other styles as needed
)


// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)
//
//Display Large: 57sp
//Display Medium: 45sp
//Display Small: 36sp
//Headline Large: 32sp
//Headline Medium: 28sp
//Headline Small: 24sp
//Title Large: 22sp
//Title Medium: 16sp
//Title Small: 14sp
//Label Large: 14sp
//Label Medium: 12sp
//Label Small: 11sp
//Body Large: 16sp
//Body Medium: 14sp
//Body Small: 12sp