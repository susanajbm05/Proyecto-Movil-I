package com.example.dummyjsonapp.ui.theme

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
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    secondary = PurpleGrey80,
    tertiary = Pink80
)

private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    secondary = PurpleGrey40,
    tertiary = Pink40

    /* Other default colors to override
    background = Color(0xFFFFFBFE),
    surface = Color(0xFFFFFBFE),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Color(0xFF1C1B1F),
    onSurface = Color(0xFF1C1B1F),
    */
)

@Composable
fun DummyJSONAppTheme(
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

private val BeautyLightColorScheme = lightColorScheme(
    primary = Color(0xFF64162B),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF8E1E6),
    onPrimaryContainer = Color(0xFF531022),
    secondary = GoldAccent,
    onSecondary = Color(0xFF2B1A20),
    background = CreamBackground,
    onBackground = Color(0xFF2B1A20),
    surface = Color(0xFFFFFDFB),
    onSurface = Color(0xFF2B1A20),
    surfaceVariant = Color(0xFFF8E1E6),
    onSurfaceVariant = Color(0xFF4A3B40),
    outline = CardBorder
)

@Composable
fun BeautyShopTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = BeautyLightColorScheme,
        typography = Typography,
        content = content
    )
}