package com.tutorial.hidayah.presentation.screens.medetailscreens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tutorial.hidayah.R

@Composable
fun MeScreenOld(navController: NavController) {
    val gradientBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0x341F7679), // Start color
            Color.Transparent,
            Color.Transparent,
            Color.Transparent,
            Color.Transparent,
            Color.Transparent,
            Color.Transparent, // Center color
        )
    )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
//            ProfileSection(){}
            MaalMera()
        }

}

@Composable
fun MaalMera() {
    ProfileSection(onLoginClick = { /* Handle login */ })
    AdRow()
//    WalletSection(wallet = Wallet(100), onRechargeClick = { /* Handle Recharge */ })
    HorizontalDivider()
    StoreSection()
    HorizontalDivider(thickness = 5.dp, color = Color.Gray.copy(alpha = 0.3f))
    /*IconRow()*/
    FAQSection(onFeedbackClick = { /* Handle Feedback */ })
    RateUsSection(onRateClick = { /* Handle Rate Us */ })
    InviteFriendsSection(onInviteClick = { /* Handle Invite */ })
}


@Composable
fun ProfileSection(onLoginClick: () -> Unit) {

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
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = R.drawable.man),
            contentDescription = null,
            modifier = Modifier
                .size(54.dp)
                .clip(CircleShape)
                .clickable(onClick = onLoginClick),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Row {
                Text(text = annotatedString, fontWeight = FontWeight.Bold)
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight, // Use the ArrowBack icon
                    contentDescription = "Back Button",
                    modifier = Modifier
                        .size(24.dp)
                        .clickable { onLoginClick() }, // Just display the icon without clickable
                    tint = Color.Gray
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
//            BadgesSection(badges = listOf(Badge("Badge 1"), Badge("Badge 2")))

        }
    }
}
/*

@Composable
fun BadgesSection(badges: List<Badge>) {
    Row(
        modifier = Modifier
            .border(0.4.dp, Color(0x7E919191), RoundedCornerShape(30.dp))
            .padding(start = 8.dp, top = 2.dp, bottom = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "My Badges",
            color = MaterialTheme.colorScheme.onSurface
        )
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight, // Use the ArrowBack icon
            contentDescription = "Back Button",
            modifier = Modifier.size(20.dp), // Just display the icon without clickable
            tint = Color.Gray
        )
    }
}
*/

/*
@Composable
fun BadgeItem(badge: Badge) {
    Card(modifier = Modifier.padding(4.dp)) {
        Text(text = badge.name, modifier = Modifier.padding(8.dp))
    }
}
*/

@Composable
fun AdRow() {
    // Placeholder for the Ad Row
    AdCard()
}

@Composable
fun IconRow() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Icon(
            painter = painterResource(id = R.drawable.baseline_favorite_24),
            contentDescription = null
        )

        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight, // Use the ArrowBack icon
            contentDescription = "Back Button",
            modifier = Modifier.size(24.dp), // Just display the icon without clickable
            tint = Color.Gray
        )
    }
}

@Composable
fun FAQSection(onFeedbackClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onFeedbackClick)
            .padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row {
            Icon(
                painter = painterResource(id = R.drawable.baseline_contact_support_24),
                contentDescription = null
            )
            Spacer(modifier = Modifier.padding(horizontal = 4.dp)) // Push the icon to the end
            Text(text = "FAQ & Feedback")
        }
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight, // Use the ArrowBack icon
            contentDescription = "Back Button",
            modifier = Modifier.size(24.dp), // Just display the icon without clickable
            tint = Color.Gray
        )
    }
}

@Composable
fun RateUsSection(onRateClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onRateClick)
            .padding(vertical = 16.dp)
    ) {
        Icon(
            painter = painterResource(id = R.drawable.baseline_star_rate_24),
            contentDescription = null
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(text = "Rate Us")
        Spacer(modifier = Modifier.weight(1f)) // Push the icon to the end
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight, // Use the ArrowBack icon
            contentDescription = "Back Button",
            modifier = Modifier.size(24.dp), // Just display the icon without clickable
            tint = Color.Gray
        )
    }
}

@Composable
fun InviteFriendsSection(onInviteClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onInviteClick)
            .padding(vertical = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row {
            Icon(
                painter = painterResource(id = R.drawable.user_profile_svgrepo_com),
                contentDescription = null
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Invite Friends")
        }
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight, // Use the ArrowBack icon
            contentDescription = "Back Button",
            modifier = Modifier.size(24.dp), // Just display the icon without clickable
            tint = Color.Gray
        )
    }
}
