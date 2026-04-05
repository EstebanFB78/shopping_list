package com.estebanfb.shopping_list.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = DarkGreenPrimary,
    onPrimary = OnBrightGreen,
    primaryContainer = BrightGreen,
    onPrimaryContainer = OnBrightGreen,
    secondary = DarkGreenSecondary,
    tertiary = DarkGreenTertiary
)

private val LightColorScheme = lightColorScheme(
    // Los botones (primary) serán verde claro
    primary = LightGreen, 
    onPrimary = OnLightGreen,
    
    // La Top Bar (primaryContainer) será verde brillante
    primaryContainer = BrightGreen,
    onPrimaryContainer = OnBrightGreen,
    
    secondary = LightGreen,
    onSecondary = OnLightGreen,
    tertiary = DarkGreenTertiary,
    onTertiary = LightMagenta40,
    onError = PowerRed


    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun Shopping_listTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Forzamos false para que se aplique nuestra paleta personalizada
    dynamicColor: Boolean = false,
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