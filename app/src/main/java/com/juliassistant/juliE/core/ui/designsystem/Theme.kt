package com.juliassistant.juliE.core.ui.designsystem

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = JuliPrimaryLight,
    onPrimary = JuliOnPrimaryLight,
    primaryContainer = JuliPrimaryContainerLight,
    onPrimaryContainer = JuliOnPrimaryContainerLight,
    secondary = JuliSecondaryLight,
    onSecondary = JuliOnSecondaryLight,
    secondaryContainer = JuliSecondaryContainerLight,
    onSecondaryContainer = JuliOnSecondaryContainerLight,
    tertiary = JuliTertiaryLight,
    onTertiary = JuliOnTertiaryLight,
    tertiaryContainer = JuliTertiaryContainerLight,
    onTertiaryContainer = JuliOnTertiaryContainerLight,
    error = JuliErrorLight,
    onError = JuliOnErrorLight,
    errorContainer = JuliErrorContainerLight,
    onErrorContainer = JuliOnErrorContainerLight,
    background = JuliBackgroundLight,
    onBackground = JuliOnBackgroundLight,
    surface = JuliSurfaceLight,
    onSurface = JuliOnSurfaceLight,
    surfaceVariant = JuliSurfaceVariantLight,
    onSurfaceVariant = JuliOnSurfaceVariantLight,
    outline = JuliOutlineLight,
    outlineVariant = JuliOutlineVariantLight,
    scrim = JuliScrimLight,
    inverseSurface = JuliInverseSurfaceLight,
    inverseOnSurface = JuliInverseOnSurfaceLight,
    inversePrimary = JuliInversePrimaryLight,
    surfaceTint = JuliSurfaceTintLight
)

private val DarkColorScheme = darkColorScheme(
    primary = JuliPrimaryDark,
    onPrimary = JuliOnPrimaryDark,
    primaryContainer = JuliPrimaryContainerDark,
    onPrimaryContainer = JuliOnPrimaryContainerDark,
    secondary = JuliSecondaryDark,
    onSecondary = JuliOnSecondaryDark,
    secondaryContainer = JuliSecondaryContainerDark,
    onSecondaryContainer = JuliOnSecondaryContainerDark,
    tertiary = JuliTertiaryDark,
    onTertiary = JuliOnTertiaryDark,
    tertiaryContainer = JuliTertiaryContainerDark,
    onTertiaryContainer = JuliOnTertiaryContainerDark,
    error = JuliErrorDark,
    onError = JuliOnErrorDark,
    errorContainer = JuliErrorContainerDark,
    onErrorContainer = JuliOnErrorContainerDark,
    background = JuliBackgroundDark,
    onBackground = JuliOnBackgroundDark,
    surface = JuliSurfaceDark,
    onSurface = JuliOnSurfaceDark,
    surfaceVariant = JuliSurfaceVariantDark,
    onSurfaceVariant = JuliOnSurfaceVariantDark,
    outline = JuliOutlineDark,
    outlineVariant = JuliOutlineVariantDark,
    scrim = JuliScrimDark,
    inverseSurface = JuliInverseSurfaceDark,
    inverseOnSurface = JuliInverseOnSurfaceDark,
    inversePrimary = JuliInversePrimaryDark,
    surfaceTint = JuliSurfaceTintDark
)

val LocalSpacing = staticCompositionLocalOf { JuliESpacing }

@Composable
fun JuliETheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // We prioritize brand consistency
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(LocalSpacing provides JuliESpacing) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = JuliETypography,
            shapes = JuliEShapes,
            content = content
        )
    }
}
