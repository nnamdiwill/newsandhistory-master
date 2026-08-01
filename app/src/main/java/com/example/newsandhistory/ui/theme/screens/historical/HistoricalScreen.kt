package com.example.newsandhistory.ui.theme.screens.historical

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.newsandhistory.dataclasses.LocItem

@Composable
fun HistoricalScreen(
    viewModel: HistoricalViewModel,
    onNavigateUp: () -> Unit,
    onNewsTap: () -> Unit,
    onHistoricalItemTap: (LocItem) -> Unit,
) {
    val state by viewModel.uiState.collectAsState()
    var query by remember { mutableStateOf("") }

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = false,
                    onClick = onNewsTap,
                    icon = { Icon(Icons.Filled.Newspaper, contentDescription = "News") },
                    label = { Text("News") }
                )
                NavigationBarItem(
                    selected = true,
                    onClick = { /* Already here */ },
                    icon = { Icon(Icons.Filled.History, contentDescription = "Historical") },
                    label = { Text("History") }
                )
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                label = { Text("Search Library of Congress") },
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = { viewModel.search(query) },
                modifier = Modifier.align(Alignment.End).padding(top = 8.dp)
            ) {
                Text("Search")
            }

            when (state) {
                is HistoricalState.Initial -> {
                    Text("Enter a search term to find historical items.", modifier = Modifier.padding(top = 16.dp))
                }
                is HistoricalState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally).padding(top = 16.dp))
                }
                is HistoricalState.Success -> {
                    val items = (state as HistoricalState.Success).items
                    LazyColumn(modifier = Modifier.fillMaxWidth().padding(top = 16.dp)) {
                        items(items) { item ->
                            HistoricalItemRow(item, onHistoricalItemTap)
                        }
                    }
                }
                is HistoricalState.Error -> {
                    Text("Error: ${(state as HistoricalState.Error).error.message}", color = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

@Composable
fun HistoricalItemRow(item: LocItem, onItemTap: (LocItem) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).clickable { onItemTap(item) }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = item.title ?: "No Title", style = MaterialTheme.typography.titleMedium)
            Text(text = item.date ?: "No Date", style = MaterialTheme.typography.bodySmall)
            item.description?.firstOrNull()?.let {
                Text(text = it, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(top = 4.dp))
            }
        }
    }
}
