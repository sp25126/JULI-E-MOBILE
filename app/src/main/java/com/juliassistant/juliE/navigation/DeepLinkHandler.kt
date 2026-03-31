package com.juliassistant.juliE.navigation

import androidx.navigation.NavDeepLink
import androidx.navigation.navDeepLink

object DeepLinkHandler {
    const val SCHEME = "juliE"
    const val HOST = "app"
    
    fun getNavDeepLinks(route: String): List<NavDeepLink> = listOf(
        navDeepLink { uriPattern = "$SCHEME://$route" }
    )
}
