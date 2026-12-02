package com.example.dummyjsonapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val BeautyLightColorScheme = lightColorScheme(
    primary = WinePrimary,
    onPrimary = OnWinePrimary,
    primaryContainer = BlushContainer,
    onPrimaryContainer = OnBlushContainer,
    secondary = GoldAccent,
    onSecondary = OnCreamBackground,
    background = CreamBackground,
    onBackground = OnCreamBackground,
    surface = CardSurface,
    onSurface = OnCardSurface,
    surfaceVariant = BlushContainer,
    onSurfaceVariant = TextMuted,
    outline = CardBorder
)

@Composable
fun DummyJSONAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = BeautyLightColorScheme,
        typography = Typography,
        content = content
    )
}