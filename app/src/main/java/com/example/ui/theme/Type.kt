package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

val BlabelooFontFamily = FontFamily(
    Font(R.font.blabeloo, FontWeight.Normal),
    Font(R.font.blabeloo, FontWeight.Medium),
    Font(R.font.blabeloo, FontWeight.SemiBold),
    Font(R.font.blabeloo, FontWeight.Bold),
    Font(R.font.blabeloo, FontWeight.ExtraBold),
)

val HekayatiTypography = Typography(
    displayLarge = TextStyle(
        fontFamily = BlabelooFontFamily,
        fontWeight = FontWeight.ExtraBold,
        fontSize = 34.sp,
        lineHeight = 46.sp,
        color = DeepNavy
    ),
    displayMedium = TextStyle(
        fontFamily = BlabelooFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 28.sp,
        lineHeight = 38.sp,
        color = DeepNavy
    ),
    headlineLarge = TextStyle(
        fontFamily = BlabelooFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 34.sp,
        color = DeepNavy
    ),
    headlineMedium = TextStyle(
        fontFamily = BlabelooFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 30.sp,
        color = DeepNavy
    ),
    headlineSmall = TextStyle(
        fontFamily = BlabelooFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        lineHeight = 28.sp,
        color = DeepNavy
    ),
    titleLarge = TextStyle(
        fontFamily = BlabelooFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        lineHeight = 26.sp,
        color = DeepNavy
    ),
    titleMedium = TextStyle(
        fontFamily = BlabelooFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        color = DeepNavy
    ),
    titleSmall = TextStyle(
        fontFamily = BlabelooFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        color = DeepNavy
    ),
    bodyLarge = TextStyle(
        fontFamily = BlabelooFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 28.sp,
        color = DeepNavy
    ),
    bodyMedium = TextStyle(
        fontFamily = BlabelooFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 22.sp,
        color = SoftNavy
    ),
    bodySmall = TextStyle(
        fontFamily = BlabelooFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 18.sp,
        color = SoftNavy
    ),
    labelLarge = TextStyle(
        fontFamily = BlabelooFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        color = DeepNavy
    ),
    labelMedium = TextStyle(
        fontFamily = BlabelooFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        color = DeepNavy
    ),
    labelSmall = TextStyle(
        fontFamily = BlabelooFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 15.sp,
        color = SoftNavy
    )
)
