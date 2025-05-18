package com.tutorial.hidayah.presentation.screens.asmaulhusna

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.tutorial.hidayah.components.SvgImage
import com.tutorial.hidayah.domain.model.AsmaUlHusnaItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AsmaUlHusnaListScreen() {
    val tabItems = listOf("English", "Hindi")
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val pagerState = rememberPagerState {
        2
    }
    LaunchedEffect(selectedTabIndex) {
        pagerState.animateScrollToPage(selectedTabIndex)
    }
    LaunchedEffect(pagerState.currentPage, pagerState.isScrollInProgress) {
        if (!pagerState.isScrollInProgress)
            selectedTabIndex = pagerState.currentPage
    }
    Scaffold { pd ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(pd),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(Modifier.fillMaxSize()) {
                PrimaryTabRow(
                    indicator = {
                        TabRowDefaults.PrimaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(
                                selectedTabIndex,
                                matchContentSize = true
                            ),
                            color = Color(0xFF1F7477)
                        )
                    },
                    selectedTabIndex = selectedTabIndex,
                    divider = {
                        HorizontalDivider(
                            color = Color.Gray.copy(0.1f)
                        )
                    }
                ) {
                    tabItems.forEachIndexed { index, item ->
                        val tabIndicatorColor =
                            if (index == selectedTabIndex) Color(0xFF1F7477) else Color.Gray
                        Tab(
                            modifier = Modifier.fillMaxWidth(),
                            selected = index == selectedTabIndex,
                            onClick = {
                                selectedTabIndex = index
                            },
                            text = {
                                Text(
                                    item,
                                    fontSize = 17.sp,
                                    letterSpacing = 1.sp,
                                    color = tabIndicatorColor
                                )
                            },
                        )
                    }
                }

                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier
                        .fillMaxWidth(),
                    beyondViewportPageCount = 1
                ) {
                    when (it) {
                        0 -> AsmaCardList("english",onFavoriteClick = {})
                        1 -> AsmaCardList("hindi", onFavoriteClick = {})
                        else -> Box(Modifier.fillMaxSize())
                    }
                }
            }
        }
    }
}

@Composable
fun AsmaCardList(
    language: String,
    viewModel: AsmaNameLoadViewModel = hiltViewModel(),
    onFavoriteClick: () -> Unit
) {
    val state = rememberLazyListState()
    val allah_name_list  by viewModel.allahNames.collectAsState()
    if (allah_name_list.isEmpty()) {
        Text("Loading...")
    } else {
        LazyColumn(
            state = state,
            modifier = Modifier
                .fillMaxSize()
        ) {
            items(allah_name_list) { item ->
                AsmaCard(item,language, onFavoriteClick = onFavoriteClick)
            }
        }
    }
}

@Composable
fun AsmaCard(asma : AsmaUlHusnaItem, language: String, onFavoriteClick:()->Unit) {
    var primaryColor = if (isSystemInDarkTheme()) Color(0xFF4ABCC7) else  MaterialTheme.colorScheme.onSurface
    val context = LocalContext.current
    val resId = context.resources.getIdentifier(
        "allah_name_${asma.number}",  // Resource name
        "raw",                        // Resource type
        context.packageName            // Package name
    )
    Box(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 16.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(MaterialTheme.colorScheme.surface)
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = asma.number.toString(), modifier = Modifier
                        .background(MaterialTheme.colorScheme.background, RoundedCornerShape(10.dp))
                        .padding(vertical = 4.dp, horizontal = 10.dp),
                )
                Icon(
                    Icons.Default.Share,
                    contentDescription = null,
                    modifier = Modifier.alpha(0.5f).clickable(
                        indication = null,
                        interactionSource = null
                    ){
                        val shareIntent = Intent().apply {
                            action = Intent.ACTION_SEND
                            putExtra(Intent.EXTRA_TEXT, "hello")  // Share the text
                            type = "text/plain"  // Specify the MIME type
                        }

                        // Launch the share dialog
                        context.startActivity(Intent.createChooser(shareIntent, "Share via"))
                    },
                )
            }
            Row(
                Modifier
                    .fillMaxWidth()
                    .padding(top = 22.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        text = if (language == "english") asma.transliteration else asma.hindiTransliteration,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = MaterialTheme.typography.titleLarge.fontSize,
                        modifier = Modifier.padding(bottom = 8.dp),
                        color = MaterialTheme.colorScheme.onBackground.copy(0.9f)
                    )
                    Text(text = if (language == "english") asma.meaning else asma.hindiMeaning, lineHeight = 20.sp,
                        fontSize = MaterialTheme.typography.labelLarge.fontSize,
                        color = primaryColor.copy(0.9f))
                }
                Row(Modifier.padding(start = 8.dp), horizontalArrangement = Arrangement.End) {
                    Box(modifier = Modifier.size(60.dp)) {
                        SvgImage(
                            context = LocalContext.current,
                            resId = resId,
                            maxWidth = 200f,  // Set maximum width
                            maxHeight = 200f, // Set maximum height
                            modifier = Modifier.wrapContentSize()
                        )
                    }
                }
            }
        }
    }
}

