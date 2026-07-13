package com.example.newsandhistory

import android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
import android.content.pm.ActivityInfo.SCREEN_ORIENTATION_SENSOR
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import com.example.newsandhistory.nav.NewsInfoNavHost
import com.example.newsandhistory.prefs.NewsPrefs
import com.example.newsandhistory.ui.theme.NewsAndHistoryTheme
import com.example.newsandhistory.ui.theme.screens.splash.SplashScreenContent
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject
import dagger.hilt.android.AndroidEntryPoint


@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    // <---  <style name="Theme.NewsAndHistory" parent="android:Theme.Material.Light.NoActionBar" /> -->
    // <item name="windowSplashScreenBackground">@color/light_blue</item>
    @Inject
    lateinit var prefs: NewsPrefs

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)

        var showSplash by mutableStateOf(true)

        // Custom exit animation to transition to our Compose splash
        splashScreen.setOnExitAnimationListener { splashScreenView ->
            splashScreenView.remove()
        }

        lifecycleScope.launch {
            // Wait for 3 seconds to show branding
            delay(3000L)
            showSplash = false
        }

        lifecycleScope.launch {
            prefs.getRotationEnabled()
                .collect { rotationEnabled ->
                    requestedOrientation = if (rotationEnabled) {
                        SCREEN_ORIENTATION_SENSOR
                    } else {
                        SCREEN_ORIENTATION_PORTRAIT
                    }
                }
        }
        setContent {
            NewsAndHistoryTheme {
                if (showSplash) {
                    SplashScreenContent()
                } else {
                    NewsInfoNavHost()
                }
            }
        }
    }
}


// https://github.com/nnamdiwill/newsandhistory