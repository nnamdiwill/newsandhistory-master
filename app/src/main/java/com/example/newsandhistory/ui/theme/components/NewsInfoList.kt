package com.example.newsandhistory.ui.theme.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.newsandhistory.R
import com.example.newsandhistory.dataclasses.CurrentNews

@Composable
fun NewsInfoList(
    news: List<CurrentNews>,
    onRefreshTap: () -> Unit,
    onNewsRowTap: (CurrentNews) -> Unit,
    onNewsRowFavorite: ((CurrentNews) -> Unit)?,
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
        ) {
            Button(onClick = onRefreshTap) {
                Text(text = stringResource(id = R.string.news_info_refresh_button_text))
            }
        }

        LazyColumn(modifier = Modifier.fillMaxWidth()) {
            itemsIndexed(news) { _, currentNews ->
                NewsInfoRow(
                    currentNews = currentNews,
                    onTap = {
                        onNewsRowTap(currentNews)
                    },
                    onFavorite = {
                        onNewsRowFavorite?.invoke(currentNews)
                    }
                )
            }
        }
    }
}
