package com.echoid.app.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = EchoIDPrimary,
    onPrimary = TextOnPrimary,
    primaryContainer = Purple40,
    onPrimaryContainer = Purple80,
    secondary = EchoIDSecondary,
    onSecondary = EchoIDBackground,
    secondaryContainer = EchoIDSecondary,
    onSecondaryContainer = EchoIDBackground,
    tertiary = EchoIDAccent,
    onTertiary = EchoIDBackground,
    tertiaryContainer = EchoIDAccent,
    onTertiaryContainer = EchoIDBackground,
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = EchoIDBackground,
    onBackground = TextPrimary,
    surface = EchoIDSurface,
    onSurface = TextPrimary,
    onSurfaceVariant = TextSecondary,
    outline = TextTertiary,
    outlineVariant = TextTertiary,
    surfaceContainer = EchoIDSurfaceLight,
    surfaceContainerHigh = EchoIDSurfaceCard,
    inverseSurface = Color(0xFFE1E2E9),
    inverseOnSurface = Color(0xFF303038),
    inversePrimary = Color(0xFF6C63FF)
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    onPrimary = Color.White,
    primaryContainer = Purple80,
    onPrimaryContainer = Purple40,
    secondary = Color(0xFF00897B),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFB2DFDB),
    onSecondaryContainer = Color(0xFF004D40),
    tertiary = Pink40,
    onTertiary = Color.White,
    tertiaryContainer = Pink80,
    onTertiaryContainer = Pink40,
    error = Color(0xFFB3261E),
    onError = Color.White,
    errorContainer = Color(0xFFF9DEDC),
    onErrorContainer = Color(0xFF410E0B),
    background = EchoIDBackgroundLight,
    onBackground = Color(0xFF1A1A2E),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1A1A2E),
    onSurfaceVariant = Color(0xFF49454F),
    outline = Color(0xFF79747E),
    outlineVariant = Color(0xFFCAC4D0),
    surfaceContainer = Color(0xFFF3F3F3),
    surfaceContainerHigh = Color(0xFFE8E8E8),
    inverseSurface = Color(0xFF303038),
    inverseOnSurface = Color(0xFFF3EFF4),
    inversePrimary = Color(0xFFD0BCFF)
)

@Composable
fun EchoIDTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    amoled: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) {
                if (amoled) {
                    darkColorScheme(
                        primary = EchoIDPrimary,
                        onPrimary = TextOnPrimary,
                        secondary = EchoIDSecondary,
                        background = AmoledBlack,
                        surface = AmoledSurface,
                        surfaceContainer = AmoledCard
                    )
                } else {
                    dynamicDarkColorScheme(context).copy(
                        background = EchoIDBackground,
                        surface = EchoIDSurface,
                        surfaceContainer = EchoIDSurfaceLight
                    )
                }
            } else {
                dynamicLightColorScheme(context).copy(
                    primary = Purple40,
                    background = EchoIDBackgroundLight
                )
            }
        }
        darkTheme -> if (amoled) {
            darkColorScheme(
                primary = EchoIDPrimary, onPrimary = TextOnPrimary,
                secondary = EchoIDSecondary, background = AmoledBlack,
                surface = AmoledSurface, surfaceContainer = AmoledCard
            )
        } else {
            DarkColorScheme
        }
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = EchoIDTypography,
        shapes = EchoIDShapes,
        content = content
    )
}