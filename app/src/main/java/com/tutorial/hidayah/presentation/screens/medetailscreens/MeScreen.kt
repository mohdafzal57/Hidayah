package com.tutorial.hidayah.presentation.screens.medetailscreens

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.tutorial.hidayah.R
import com.tutorial.hidayah.components.CustomGradientButton
import com.tutorial.hidayah.components.ImageSlider3

data class MenuItem(
    val icon: ImageVector,
    val title: String,
)

val menuItems = listOf(
    MenuItem(Icons.Default.Favorite, "Favorites"),
    MenuItem(Icons.Default.Star, "Support Us"),
    MenuItem(Icons.Default.Settings, "Settings"),
    MenuItem(Icons.Default.MailOutline, "FAQ & Feedback"),
    MenuItem(Icons.Default.ThumbUp, "Rate Us"),
    MenuItem(Icons.Default.Share, "Invite Friends")
)

@Composable
fun MeScreen(navController: NavHostController) {
    Scaffold {
        Surface(
            modifier = Modifier
                .fillMaxSize().padding(it).padding(bottom = 80.dp),
            color = MaterialTheme.colorScheme.background

        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp)
            ) {
                item {
                    ProfileSection { }
                    Spacer(modifier = Modifier.height(8.dp))
                    AdCard()
                    Spacer(modifier = Modifier.height(8.dp))
                    /*WalletSection(
                        wallet = Wallet(10),
                        onRechargeClick = {}
                    )*/
                    StoreSection()
                    HorizontalDivider(
                        modifier = Modifier.padding(bottom = 8.dp),
                        color = Color.Gray.copy(0.1f),
                        thickness = 6.dp
                    )
                }

                items(menuItems) { menuItem ->
                    MenuItemRow(menuItem = menuItem,)
                }
            }
        }
    }
}


@Composable
fun AdCard() {
    val cardColor = if(!isSystemInDarkTheme()){
        listOf(Color(0xFFD2F0FF), Color(0xDC96BDFF))
    } else {listOf(Color(0xFF1A5C78), Color(0x3C2A538D))}
    val cardColor2 = if(!isSystemInDarkTheme()){
        listOf(Color(0xFFD2F0FF), Color(0xDC96BDFF))
    } else {listOf(Color(0xFF2481A8), Color(0x3C2A538D))}
    Card(
        border = BorderStroke(1.2.dp, brush = Brush.linearGradient(cardColor2)),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        ),
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Color.Transparent
            ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier
                .background(
                    brush = Brush.horizontalGradient(
                        colors = cardColor
                    )
                )
                .padding(8.dp)
                .fillMaxWidth()
        ) {
            // First row with icon, marquee text, and button
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.sitara),
                    contentDescription = "Icon",
                    modifier = Modifier.size(50.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    // First inner row - Marquee text
                    Text(
                        text = "Plant the Tree of Good Deeds and win rewards",
                        modifier = Modifier.basicMarquee()
                    )
                    // Second inner row - Text and IconButton
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Exquisite rewards are waiting for you",
                            modifier = Modifier.weight(1f),
                            fontSize = 16.sp
                        )
                        CustomGradientButton(
                            onClick = {},
                            buttonHeight = 33,
                            modifier = Modifier.width(70.dp)
                        ) {
                            Text("Go", color = Color.White)
                            Icon(
                                Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = "Forward Arrow",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Second row - Image gallery
            val adImages = listOf(
                R.drawable.backpack,
                R.drawable.engine,
                R.drawable.rocket,
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            ) {
                ImageSlider3(adImages)
            }
        }
    }
}
/*

@Composable
fun WalletSection(wallet: Wallet, onRechargeClick: () -> Unit) {
    Row(
        modifier = Modifier
            .clickable(onClick = onRechargeClick)
            .fillMaxWidth()
            .padding(vertical = 16.dp)
            ,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row {
            Image(
                painter = painterResource(id = R.drawable.sitara),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Wallet")
        }
        Row(modifier = Modifier.padding(vertical = 4.dp)) {
            Image(
                painter = painterResource(id = R.drawable.engine),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = */
/*"Recharge Bonus: ${wallet.coin} Coins"*//*
 "Free Golds",
                color = MaterialTheme.colorScheme.onSurface
            )
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight, // Use the ArrowBack icon
                contentDescription = "Back Button",
                modifier = Modifier.size(24.dp), // Just display the icon without clickable
                tint = Color.Gray
            )
        }

    }
    HorizontalDivider(
        color = Color.Gray.copy(0.1f),
        thickness = 1.dp
    )
}
*/

@Composable
fun StoreSection() {
    Row(
        modifier = Modifier
            .clickable { /* Handle store item click */ }
            .padding(vertical = 16.dp)
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
        ) {
            Image(
                painter = painterResource(id = R.drawable.rocket),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Store")
        }
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight, // Use the ArrowBack icon
            contentDescription = "Back Button",
            modifier = Modifier.size(24.dp), // Just display the icon without clickable
            tint = Color.Gray
        )
    }

}

@SuppressLint("QueryPermissionsNeeded")
@Composable
fun MenuItemRow(menuItem: MenuItem) {
    val context = LocalContext.current
    Row(
        modifier = Modifier.clickable {
            if(menuItem.title == "FAQ & Feedback"){
                val intent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:") // Only email apps should handle this
                    putExtra(Intent.EXTRA_EMAIL, arrayOf("mohdafzal5754@gmail.com"))
                    putExtra(Intent.EXTRA_SUBJECT, "Feedback for Your App")
                    putExtra(
                        Intent.EXTRA_TEXT,  """
                                Dear Developer,
                                
                                I hope this email finds you well. I wanted to provide some feedback regarding your app:
                                
                                - [What I liked about the app]
                                - [Issues I faced]
                                - [Suggestions for improvement]
                                
                                Thank you for your efforts in creating this app. Please feel free to contact me if you need further details.
                                
                                Best regards,
                                [Your Name]
                                [Optional Contact Information]
                            """.trimIndent())
                }
                context.startActivity(intent)
            }
            if(menuItem.title == "Support Us"){
                    val instagramUri = Uri.parse("https://www.instagram.com/mufakkirah_mind/")
                    val intent = Intent(Intent.ACTION_VIEW, instagramUri)

                    // Check if Instagram is installed
                    intent.resolveActivity(context.packageManager)?.let {
                        context.startActivity(intent) // Open Instagram app if installed
                    } ?: run {
                        // If Instagram is not installed, open in a browser
                        context.startActivity(Intent(Intent.ACTION_VIEW, instagramUri))
                    }
            }
        }
            .fillMaxWidth()
            .padding(vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = menuItem.icon,
            contentDescription = menuItem.title,
            modifier = Modifier.padding(end = 16.dp)
        )
        Text(
            text = menuItem.title,
            style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.weight(1f))
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = "Arrow",
            modifier = Modifier.size(24.dp)
        )
    }
    HorizontalDivider(
        color = Color.Gray.copy(0.1f),
        thickness = 1.dp
    )
}

@Composable
fun MenuList(menuItems: List<MenuItem>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(menuItems) { menuItem ->
            MenuItemRow(menuItem = menuItem,)
        }
        items(10) { Text("hello $it") }
    }
}

@Composable
fun TopBarContent() {
    val rainbowColors = Brush.horizontalGradient(
        listOf(
            Color(0xFF1F7477),
            Color(0xFF268F92)
        )
    )
    val brush = rainbowColors
    val blackBrush =
        Brush.horizontalGradient(listOf(MaterialTheme.colorScheme.onSurface, Color.Gray))
    val annotatedString = buildAnnotatedString {
        withStyle(
            SpanStyle(
                brush = blackBrush, alpha = .8f
            )
        ) {
            append("Salam, tap to ")
        }
        withStyle(
            SpanStyle(
                brush = brush, alpha = 1f
            )
        ) {
            append("Log in")
        }
    }

    Row(
        modifier = Modifier
            .wrapContentSize() // Prevent stretching
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = R.drawable.man),
            contentDescription = null,
            modifier = Modifier.height(30.dp)
                .clip(CircleShape)
        )
        Spacer(Modifier.width(10.dp))
        Column {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = annotatedString, fontWeight = FontWeight.Bold)
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight, // Use the ArrowBack icon
                    contentDescription = "Back Button",
                    modifier = Modifier
                        .size(14.dp)
                        .clickable { }, // Just display the icon without clickable
                    tint = Color.Gray
                )
            }
        }
    }

}
//
//val nestedScrollConnection = remember {
//    object : NestedScrollConnection {
//        override fun onPreScroll(available: androidx.compose.ui.geometry.Offset, source: NestedScrollSource): androidx.compose.ui.geometry.Offset {
//            scrolledY += available.y
//            return if (scrolledY < scrollThreshold) {
//                // Prevent scrolling until threshold is reached
//                available
//            } else {
//                // Allow scrolling once threshold is met
//                androidx.compose.ui.geometry.Offset.Zero
//            }
//        }
//    }
//}