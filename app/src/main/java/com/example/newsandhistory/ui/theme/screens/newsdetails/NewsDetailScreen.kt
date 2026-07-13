package com.example.newsandhistory.ui.theme.screens.newsdetails

import android.annotation.SuppressLint
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults.topAppBarColors
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.newsandhistory.repositories.NewsRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NewsDetailScreen(
    newsIndex:Int,
    viewModel: NewsDetailViewModel,
    onNavigateUp: () -> Unit,
) {
    val state = viewModel.uiState.collectAsState()
    val uriHandler = LocalUriHandler.current
    Scaffold(
        topBar = {

            TopAppBar(
                colors = topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {
                    Text(
                        text = viewModel.news?.title ?: "News Detail",
                        textAlign = TextAlign.Center,
                        maxLines = 1
                    )

                },
                navigationIcon = {
                    IconButton(onClick = {
                        onNavigateUp()
                    }) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Back",
                        )
                    }

                }
            )

        },
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
            item {
                Text(
                    text = "Source URL: ${viewModel.news?.news}",
                    modifier = Modifier.clickable {
                        viewModel.news?.news?.let { uriHandler.openUri(it) }
                    },
                    color = MaterialTheme.colorScheme.primary,
                    textDecoration = TextDecoration.Underline,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            item { Text(text = "Author: ${viewModel.news?.author ?: "Unknown"}", style = MaterialTheme.typography.bodySmall) }
            item { Text(text = "Description: ${viewModel.news?.description ?: "No description available"}", modifier = Modifier.padding(vertical = 8.dp)) }

            item {
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(viewModel.news?.news)
                        .crossfade(true)
                        .build(),
                    contentDescription = "current news",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.border(1.dp, color = MaterialTheme.colorScheme.primary)
                )
            }
        }
    }
}

@SuppressLint("SuspiciousIndentation")
@Preview
@Composable
fun NewsDetailPreview(){
    // Simplified preview that doesn't rely on Hilt's assisted factory
    // In a real app, you might want to use a mock repository or a dedicated preview ViewModel
    val repo: NewsRepository? = null
    NewsDetailScreen(
        newsIndex = 1,
        viewModel = viewModel(
            factory = object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    // This is a hack for preview purposes
                    return NewsDetailViewModel(1, repo!!) as T
                }
            }
        ),
        onNavigateUp = {  }
    )
}