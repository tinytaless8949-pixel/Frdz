package com.example.ui.theme

import android.os.Build
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val FrdzDarkColorScheme = darkColorScheme(
    primary = FrdzPrimaryLight,
    onPrimary = Color.White,
    primaryContainer = FrdzPrimaryContainer,
    onPrimaryContainer = FrdzOnPrimaryContainer,
    secondary = FrdzSecondary,
    onSecondary = Color(0xFF082F49),
    secondaryContainer = FrdzSecondaryContainer,
    onSecondaryContainer = FrdzOnSecondaryContainer,
    background = FrdzBackground,
    onBackground = FrdzOnBackground,
    surface = FrdzSurface,
    onSurface = FrdzOnBackground,
    surfaceVariant = FrdzSurfaceVariant,
    onSurfaceVariant = FrdzOnSurfaceVariant,
    outline = FrdzOutline,
    outlineVariant = FrdzOutlineVariant,
)

private val FrdzLightColorScheme = lightColorScheme(
    primary = FrdzPrimary,
    onPrimary = Color.White,
    background = FrdzLightBackground,
    onBackground = FrdzLightOnBackground,
    surface = FrdzLightSurface,
    onSurface = FrdzLightOnBackground,
)

@Composable
fun FrdzTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> FrdzDarkColorScheme
        else -> FrdzLightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = FrdzTypography,
        content = content,
    )
}
