package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

private val HekayatiLightColorScheme = lightColorScheme(
    primary = DeepPurple,
    onPrimary = PureWhite,
    primaryContainer = DeepPurpleSoft,
    onPrimaryContainer = DeepPurple,
    secondary = SkyBlue,
    onSecondary = PureWhite,
    secondaryContainer = SkyBlueSoft,
    onSecondaryContainer = DeepNavy,
    tertiary = CoralPink,
    onTertiary = PureWhite,
    tertiaryContainer = CoralPinkSoft,
    onTertiaryContainer = DeepNavy,
    background = CreamBackground,
    onBackground = DeepNavy,
    surface = CreamSurface,
    onSurface = DeepNavy,
    surfaceVariant = CreamSurfaceVariant,
    onSurfaceVariant = SoftNavy,
    outline = CreamBorder,
    outlineVariant = CreamSurfaceVariant,
)

val HekayatiShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(32.dp),
)

@Composable
fun HekayatiTheme(
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = HekayatiLightColorScheme,
            typography = HekayatiTypography,
            shapes = HekayatiShapes,
            content = content
        )
    }
}
