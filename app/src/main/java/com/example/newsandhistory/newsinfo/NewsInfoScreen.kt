package com.example.newsandhistory.newsinfo

import androidx.compose.animation.Crossfade
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Help
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.newsandhistory.R
import com.example.newsandhistory.dataclasses.CurrentNews
import com.example.newsandhistory.ui.theme.components.AIconButton
import com.example.newsandhistory.ui.theme.components.Atext
import com.example.newsandhistory.ui.theme.components.ErrorMessage
import com.example.newsandhistory.ui.theme.components.NewsInfoList
import com.example.newsandhistory.ui.theme.components.NewsInfoLoadingList

@OptIn(ExperimentalMaterial3Api::class, ExperimentalAnimationApi::class)
@Composable
fun NewsInfoScreen(
    viewModel: NewsInfoViewModel,
    onCurrentNewsRowTap: (CurrentNews) -> Unit,
    onRefreshTap: () -> Unit,
    onCurrentNewsRowFavorite: (currentNews:  CurrentNews) -> Unit,
) {
    val state = viewModel.uiState.collectAsState()

    Scaffold( topBar = {
        TopAppBar(
            title = { Atext(text = stringResource(id = R.string.country_info_screen_title)) },
            actions = {
                AIconButton (
                    modifier = Modifier,
                    onClick = onCurrentNewsRowTap,
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Help,
                        contentDescription = stringResource(id = R.string.about_content_description),
                    )
                }
            }
        )
    },
    ){ padding ->
        val transition = updateTransition(
            targetState = state.value,
            label = "list_state_transition",
        )
        transition.Crossfade(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentKey = { it.javaClass },
        ) { stateValue ->
            when (stateValue) {
                is NewsInfoState.Loading -> NewsInfoLoadingList()
                is NewsInfoState.Success -> NewsInfoList(
                    news = stateValue.newsLinks,
                    onRefreshTap = onRefreshTap,
                    onNewsRowTap = onCurrentNewsRowTap,
                    onNewsRowFavorite = onCurrentNewsRowFavorite,
                )
                is NewsInfoState.Error -> ErrorMessage(
                    userFriendlyMessageText = stringResource(id = R.string.country_info_error),
                    error = stateValue.error,
                    onRetry = viewModel::fetchNews
                )
            }
        }
    }
}
