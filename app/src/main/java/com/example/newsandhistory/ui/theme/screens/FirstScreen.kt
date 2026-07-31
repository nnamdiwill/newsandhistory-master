package com.example.newsandhistory.ui.theme.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview


sealed interface FirstScreen {
    val path: String

    data object List : FirstScreen {
        override val path = "list"
    }

    data object Details : FirstScreen {
        override val path = "details"
    }

    data object About : FirstScreen {
        override val path = "about"
    }

    data object Settings : FirstScreen {
        override val path = "settings"
    }

    data object Historical : FirstScreen {
        override val path = "historical"
    }

    data object HistoricalDetails : FirstScreen {
        override val path = "historical_details"
    }
}

@Preview(showBackground = true)
@Composable
fun FirstScreenPreview() {
    FirstScreen.List
}
