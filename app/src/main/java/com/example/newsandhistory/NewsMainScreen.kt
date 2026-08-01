package com.example.newsandhistory

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import kotlinx.coroutines.launch

@Composable
fun NewsAppMainScreen() {
    val tabs = listOf("Current News", "Historical Context")
    // Creates a state object to track the current page
    val pagerState = rememberPagerState(pageCount = { tabs.size })
    val coroutineScope = rememberCoroutineScope()

    Column(modifier = Modifier.fillMaxSize()) {
        // 1. The Tab Bar
        PrimaryTabRow(
            selectedTabIndex = pagerState.currentPage
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = pagerState.currentPage == index,
                    onClick = {
                        // Animate the pager to the selected tab when clicked
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(index)
                        }
                    },
                    text = { Text(title) }
                )
            }
        }

        // 2. The Swipeable Content Area
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            when (page) {
                0 -> NewsContentScreen() // Load your standard news UI here
                1 -> HistoryContentScreen() // Load your Loc.gov API UI here
            }
        }
    }
}

// Placeholder for your News screen
@Composable
fun NewsContentScreen() {
    Text(text = "Today's Headlines...")
}

// Placeholder for your History screen
@Composable
fun HistoryContentScreen() {
    Text(text = "100 Years Ago Today...")
}