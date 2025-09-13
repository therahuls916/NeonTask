// FileName: Theme.kt
package com.rahul.auric.neontask.ui.theme

import android.app.Activity
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = NeonGreen,
    onPrimary = Black, // Text on FAB/Buttons
    primaryContainer = NeonGreenDark,

    secondary = PurpleAccent,
    onSecondary = White,
    secondaryContainer = PurpleDark,

    background = Black,
    onBackground = White,

    surface = DarkSurface, // For Cards, Dialogs, etc.
    onSurface = White, // Main text on cards

    error = RedError,
    onError = White
)

@Composable
fun NeonTasksTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = DarkColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = Shapes,
        content = content
    )
}