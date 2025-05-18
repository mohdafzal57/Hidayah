package com.tutorial.hidayah.presentation.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Dua(val title: String, val description: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DuasScreen() {
    val textColor = Color(0xFF25888D)
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Dua's Importance", fontSize = 20.sp) },
                navigationIcon = {
                    IconButton(onClick = { /* Handle back navigation */ }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Handle play action */ },
                containerColor = Color(0xFF4690A3)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.width(96.dp).padding(horizontal = 16.dp)
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = "Play", tint = Color.White)
                    Icon(
                        Icons.AutoMirrored.Filled.List,
                        contentDescription = "List",
                        tint = Color.White
                    )
                }
            }
        },
//        containerColor = Color(0xFFE8F5F4)
    ) {    Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .padding(it)
            ) {
                // First Card
                Card(
                    shape = RoundedCornerShape(8.dp),
//                border = BorderStroke(1.dp, Color(0x80A8E4E6)),
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors().copy(
                        containerColor = Color.White
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Section:",
                            color = textColor,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "The servant is dependent on his Lord",
                            color = Color.Black
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Second Card
                Card(
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors().copy(
                        containerColor = Color.White
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .background(Color(0xFF4C98AF), CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(text = "1", color = Color.White, fontWeight = FontWeight.Bold,)
                            }

                            Spacer(modifier = Modifier.width(8.dp))

                            Text(
                                text = "The servant is dependent on his Lord #1",
                                color = textColor,
                                fontWeight = FontWeight.Medium,
                                fontSize = 17.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = "Here goes a descriptive paragraph detailing the religious passage...",
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Text(
                            text = "Reference:",
                            color = textColor
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Surah Al-Fatir 35:15",
                            color = Color.Gray
                        )
                    }
//                Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(
                        color = Color.Gray.copy(0.2f),
                        thickness = 1.dp,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                    // Icon Row
                    Row(
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        IconButton(onClick = { }) {
                            Icon(Icons.Default.CheckCircle, contentDescription = "Copy", tint = Color.Gray)
                        }
                        IconButton(onClick = {  }) {
                            Icon(Icons.Default.ThumbUp, contentDescription = "Bookmark", tint = Color.Gray)
                        }
                        IconButton(onClick = {  }) {
                            Icon(
                                Icons.Default.Notifications,
                                contentDescription = "Set Reminder",
                                tint = Color.Gray
                            )
                        }
                    }
                }


        ExpandableDuaCard()
    }
    }

}

@Composable
fun ExpandableDuaCard(/*pd: PaddingValues*/) {
    var expanded by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier
            .fillMaxWidth().padding(top = 16.dp)
            /*.padding(16.dp)*//*.padding(pd)*/
            .background(MaterialTheme.colorScheme.background),
        shadowElevation = 0.5.dp,
        shape = RoundedCornerShape(5.dp),
        color = Color.White
    ) {
        Column(
            modifier = Modifier
                .clickable(interactionSource = null,indication = null) { expanded = !expanded }
                .padding(16.dp)
                .fillMaxWidth()
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF4497AD)), // Green circle color
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "1",
                        color = Color.White,
                        fontSize = 18.sp
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = "The servant is dependent on his Lord",
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Total 3 Duas",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
            }
            // Collapsible content
            AnimatedVisibility(
                visible = expanded,
                enter = expandVertically(),
                exit = shrinkVertically()
            ) {
                Column(modifier = Modifier.padding(top = 16.dp, start = 16.dp)) {
                    DuaItem(number = "1", text = "The servant is dependent on his Lord #1")
                    DuaItem(number = "2", text = "The servant is dependent on his Lord #2")
                    DuaItem(number = "3", text = "The reward of freeing of a slave")
                }
            }
        }
    }
}

@Composable
fun DuaItem(number: String, text: String) {
    Row(
        modifier = Modifier.padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(Color(0xFFE0E0E0)), // Gray circle color
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = number,
                color = Color.Black,
                fontSize = 14.sp
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

