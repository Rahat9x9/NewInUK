package com.rahatgul.newinuk.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = Color(0xFF0B5563), onPrimary = Color.White,
    secondary = Color(0xFFF59E0B), onSecondary = Color(0xFF1A1200),
    tertiary = Color(0xFF2E7D5B), background = Color(0xFFF7F9F9),
    surface = Color.White, error = Color(0xFFB3261E),
)
private val DarkColors = darkColorScheme(
    primary = Color(0xFF7FD1DE), onPrimary = Color(0xFF00363F),
    secondary = Color(0xFFFBBF24), tertiary = Color(0xFF8FD6B4),
    background = Color(0xFF0E1517), surface = Color(0xFF162022),
)

/** Material 3 with dynamic colour on Android 12+, brand fallback below. */
@Composable
fun NewInUKTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val context = LocalContext.current
    val colors = when {
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.S ->
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        darkTheme -> DarkColors
        else -> LightColors
    }
    MaterialTheme(colorScheme = colors, typography = Typography(), content = content)
}
