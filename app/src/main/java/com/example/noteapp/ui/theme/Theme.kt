@file:Suppress("DEPRECATION")

package com.example.noteapp.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme // Import lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// Define your dark color scheme
private val DarkColorScheme = darkColorScheme(
    primary = Color.White,
    background = DarkGray,
    onBackground = Color.White,
    surface = LightBlue,
    onSurface = DarkGray
)

// Define a corresponding light color scheme
private val LightColorScheme = lightColorScheme(
    primary = Color.Black,
    background = Color.White,
    onBackground = Color.Black,
    surface = LightBlue, // You can customize these colors for light mode
    onSurface = Color.Black

    /* Other default colors can be overridden here for the light theme */
)

@Composable
fun NoteAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(), // Default to system setting
    content: @Composable () -> Unit
) {
    // 1. Select the color scheme based on the darkTheme flag
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    // This is optional but good practice for setting the system status bar color
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    // 2. Apply the selected color scheme to MaterialTheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}
