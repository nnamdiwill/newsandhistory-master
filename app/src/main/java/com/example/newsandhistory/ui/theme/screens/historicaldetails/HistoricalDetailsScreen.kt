package com.example.newsandhistory.ui.theme.screens.historicaldetails

import android.annotation.SuppressLint
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withLink
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.newsandhistory.dataclasses.LocItem
import com.example.newsandhistory.repositories.HistoricalRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoricalDetailsScreen(
    itemUrl: String,
    viewModel: HistoricalDetailsViewModel,
    onNavigateUp: () -> Unit,
) {
    val state by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                colors = topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary,
                ),
                title = {
                    Text(
                        text = viewModel.historyItem?.title ?: "History Detail",
                        textAlign = TextAlign.Center,
                        maxLines = 1
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateUp) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Back",
                        )
                    }
                }
            )
        },
    ) { padding ->
        when (state) {
            is HistoricalDetailsState.Loading -> {
                CircularProgressIndicator(modifier = Modifier.padding(padding).padding(16.dp))
            }
            is HistoricalDetailsState.Success -> {
                val item = (state as HistoricalDetailsState.Success).item
                HistoricalDetailsContent(item, padding)
            }
            is HistoricalDetailsState.Error -> {
                Text(
                    text = "Error: ${(state as HistoricalDetailsState.Error).error.message}",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(padding).padding(16.dp)
                )
            }
        }
    }
}

@Composable
fun HistoricalDetailsContent(item: LocItem, padding: PaddingValues) {
    LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
        item {
            val linkStyle = SpanStyle(
                color = MaterialTheme.colorScheme.primary,
                textDecoration = TextDecoration.Underline
            )
            val annotatedUrl = buildAnnotatedString {
                withLink(LinkAnnotation.Url(item.itemUrl, styles = TextLinkStyles(style = linkStyle))) {
                    append("Source URL: ${item.itemUrl}")
                }
            }
            Text(text = annotatedUrl, style = MaterialTheme.typography.bodyMedium)
        }
        item {
            Text(
                text = "Date: ${item.date ?: "Unknown"}",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
        item {
            val description = item.description?.joinToString("\n") ?: "No description available"
            val linkifyDescription = linkify(description, MaterialTheme.colorScheme.primary)
            
            Text(
                text = linkifyDescription,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }

        item {
            item.imageUrls?.firstOrNull()?.let { imageUrl ->
                AsyncImage(
                    model = ImageRequest.Builder(LocalContext.current)
                        .data(imageUrl)
                        .crossfade(true)
                        .build(),
                    contentDescription = "Historical Image",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.border(1.dp, color = MaterialTheme.colorScheme.primary)
                )
            }
        }
    }
}

fun linkify(text: String, linkColor: Color): AnnotatedString {
    val urlPattern = Regex("(https?://[\\w\\d:#@%/\\$()~_?\\+-=\\.\\&]*)")
    val linkStyle = SpanStyle(
        color = linkColor,
        textDecoration = TextDecoration.Underline
    )
    
    return buildAnnotatedString {
        var lastIndex = 0
        urlPattern.findAll(text).forEach { match ->
            append(text.substring(lastIndex, match.range.first))
            withLink(LinkAnnotation.Url(match.value, styles = TextLinkStyles(style = linkStyle))) {
                append(match.value)
            }
            lastIndex = match.range.last + 1
        }
        append(text.substring(lastIndex))
    }
}

@SuppressLint("SuspiciousIndentation")
@Preview
@Composable
fun HistoricalDetailPreview() {
    val mockRepo = object : HistoricalRepository {
        override val searchResults: StateFlow<List<LocItem>> = MutableStateFlow(emptyList())
        override suspend fun search(query: String) {}
        override suspend fun getItemByUrl(url: String): LocItem = LocItem(
            itemUrl = "https://www.loc.gov/item/123",
            id = "123",
            title = "Preview Title",
            imageUrls = listOf("https://www.loc.gov/image.jpg"),
            description = listOf("This is a preview description with a link: https://google.com"),
            subjects = listOf("Test"),
            date = "2024-01-01"
        )
    }

    HistoricalDetailsScreen(
        itemUrl = "https://www.loc.gov/item/123",
        viewModel = viewModel(
            factory = object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return HistoricalDetailsViewModel("https://www.loc.gov/item/123", mockRepo) as T
                }
            }
        ),
        onNavigateUp = { }
    )
}
