package com.example.newsandhistory.nav

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.newsandhistory.ui.theme.screens.FirstScreen
import com.example.newsandhistory.ui.theme.screens.about.AboutScreen
import com.example.newsandhistory.ui.theme.screens.historical.HistoricalScreen
import com.example.newsandhistory.ui.theme.screens.historicaldetails.HistoricalDetailsScreen
import com.example.newsandhistory.ui.theme.screens.historicaldetails.HistoricalDetailsViewModel
import com.example.newsandhistory.ui.theme.screens.newsList.NewsListScreen
import com.example.newsandhistory.ui.theme.screens.newsdetails.NewsDetailScreen
import com.example.newsandhistory.ui.theme.screens.newsdetails.NewsDetailViewModel
import com.example.newsandhistory.ui.theme.screens.settings.SettingsScreen
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@Composable
fun NewsInfoNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = FirstScreen.List.path ) {
        composable(FirstScreen.List.path) {
            NewsListScreen(
                viewModel = hiltViewModel(),
                onNewsRowTap = { newsIndex ->
                    navController.navigate("${FirstScreen.Details.path}/$newsIndex")
                },
                onSettingsTap = { navController.navigate(FirstScreen.Settings.path) },
                onAboutTap = { navController.navigate(FirstScreen.About.path) },
                onHistoricalTap = { navController.navigate(FirstScreen.Historical.path) },
            )
        }


        composable(
            route = "${FirstScreen.Details.path}/{newsIndex}",
            arguments = listOf(navArgument("newsIndex") { type = NavType.IntType }),
        ) { backStackEntry ->
            val newsIndex = backStackEntry.arguments!!.getInt("newsIndex")
            NewsDetailScreen(
                newsIndex = newsIndex,
                viewModel = hiltViewModel<NewsDetailViewModel, NewsDetailViewModel.Factory> { factory ->
                    factory.create(newsIndex)
                },
                onNavigateUp = { navController.navigateUp() },
            )

        }
        composable(FirstScreen.About.path) {
            AboutScreen(
                onNavigateUp = { navController.navigateUp() },
            )
        }

        composable(FirstScreen.Settings.path) {
            SettingsScreen(
                viewModel = hiltViewModel(),
                onNavigateUp = { navController.navigateUp() },
            )
        }

        composable(FirstScreen.Historical.path) {
            HistoricalScreen(
                viewModel = hiltViewModel(),
                onNavigateUp = { navController.navigateUp() },
                onNewsTap = {
                    navController.navigate(FirstScreen.List.path) {
                        popUpTo(FirstScreen.List.path) { inclusive = true }
                    }
                },
                onHistoricalItemTap = { item ->
                    val encodedUrl = URLEncoder.encode(item.itemUrl, StandardCharsets.UTF_8.toString())
                    navController.navigate("${FirstScreen.HistoricalDetails.path}/$encodedUrl")
                }
            )
        }

        composable(
            route = "${FirstScreen.HistoricalDetails.path}/{itemUrl}",
            arguments = listOf(navArgument("itemUrl") { type = NavType.StringType }),
        ) { backStackEntry ->
            val encodedUrl = backStackEntry.arguments!!.getString("itemUrl")!!
            val itemUrl = URLDecoder.decode(encodedUrl, StandardCharsets.UTF_8.toString())
            HistoricalDetailsScreen(
                itemUrl = itemUrl,
                viewModel = hiltViewModel<HistoricalDetailsViewModel, HistoricalDetailsViewModel.Factory> { factory ->
                    factory.create(itemUrl)
                },
                onNavigateUp = { navController.navigateUp() },
            )
        }
    }
}
