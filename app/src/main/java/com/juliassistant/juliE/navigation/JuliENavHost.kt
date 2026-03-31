package com.juliassistant.juliE.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Chat : Screen("chat")
    object Settings : Screen("settings")
    object DeviceLink : Screen("device_link/{provider}") {
        fun createRoute(provider: String) = "device_link/$provider"
    }
    object RagCorpus : Screen("rag_corpus")
}

@Composable
fun JuliENavHost(
    navController: NavHostController = rememberNavController(),
    startDestination: String = determineStartDestination()
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        enterTransition = { slideInHorizontally(initialOffsetX = { it }) + fadeIn() },
        exitTransition = { slideOutHorizontally(targetOffsetX = { -it }) + fadeOut() },
        popEnterTransition = { slideInHorizontally(initialOffsetX = { -it }) + fadeIn() },
        popExitTransition = { slideOutHorizontally(targetOffsetX = { it }) + fadeOut() }
    ) {
        composable(
            route = Screen.Onboarding.route,
            deepLinks = DeepLinkHandler.getNavDeepLinks(Screen.Onboarding.route)
        ) {
            Text("Onboarding Screen — Phase 2")
        }
        
        composable(
            route = Screen.Chat.route,
            deepLinks = DeepLinkHandler.getNavDeepLinks(Screen.Chat.route)
        ) {
            Text("Chat Screen — Phase 3")
        }
        
        composable(
            route = Screen.Settings.route,
            deepLinks = DeepLinkHandler.getNavDeepLinks(Screen.Settings.route)
        ) {
            Text("Settings Screen — Phase 4")
        }
        
        composable(route = Screen.DeviceLink.route) {
            Text("Device Link Screen")
        }
        
        composable(route = Screen.RagCorpus.route) {
            Text("RAG Corpus Screen")
        }
    }
}

// Pseudo-implementation for determining start destination
fun determineStartDestination(): String {
    // Phase 2: Check shared preferences here
    return Screen.Onboarding.route
}
