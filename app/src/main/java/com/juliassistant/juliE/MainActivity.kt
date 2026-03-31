package com.juliassistant.juliE

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.juliassistant.juliE.core.ui.designsystem.JuliETheme
import com.juliassistant.juliE.navigation.JuliENavHost
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Install splash screen
        installSplashScreen()
        enableEdgeToEdge()
        setContent {
            JuliETheme {
                JuliENavHost()
            }
        }
    }
}
