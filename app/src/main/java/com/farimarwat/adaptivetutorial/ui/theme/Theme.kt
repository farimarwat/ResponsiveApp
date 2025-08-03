package com.farimarwat.adaptivetutorial.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFEF8354),       // Orange Coral
    onPrimary = Color.White,
    secondary = Color(0xFF4F5D75),     // Cool Slate Blue
    onSecondary = Color.White,
    tertiary = Color(0xFFBFC0C0),      // Light Grey
    onTertiary = Color.Black,
    background = Color(0xFF2D3142),    // Deep Navy
    onBackground = Color.White,
    surface = Color(0xFF1C1F2A),       // Very dark surface
    onSurface = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFFEF8354),       // Orange Coral
    onPrimary = Color.White,
    secondary = Color(0xFF4F5D75),     // Cool Slate Blue
    onSecondary = Color.White,
    tertiary = Color(0xFFBFC0C0),      // Light Grey
    onTertiary = Color.Black,
    background = Color(0xFFF6F6F6),    // Soft light grey background
    onBackground = Color.Black,
    surface = Color.White,
    onSurface = Color.Black
)


@Composable
fun AdaptiveTutorialTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}