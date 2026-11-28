package ru.mirea.module3.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.ExperimentalTextApi
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontVariation
import androidx.compose.ui.text.font.FontWeight
import ru.mirea.module3.R

@OptIn(ExperimentalTextApi::class)
private val manrope = FontFamily(
    Font(R.font.manrope, FontWeight.Normal,
        variationSettings = FontVariation.Settings(FontVariation.weight(400))),
    Font(R.font.manrope, FontWeight.Medium,
        variationSettings = FontVariation.Settings(FontVariation.weight(500))),
    Font(R.font.manrope, FontWeight.Bold,
        variationSettings = FontVariation.Settings(FontVariation.weight(700)))
)

private val baseline = Typography()

val AppTypography = Typography(
    displayLarge = baseline.displayLarge.copy(fontFamily = manrope),
    displayMedium = baseline.displayMedium.copy(fontFamily = manrope),
    displaySmall = baseline.displaySmall.copy(fontFamily = manrope),
    headlineLarge = baseline.headlineLarge.copy(fontFamily = manrope),
    headlineMedium = baseline.headlineMedium.copy(
        fontFamily = manrope,
        fontWeight = FontWeight.Bold
    ),
    headlineSmall = baseline.headlineSmall.copy(fontFamily = manrope),
    titleLarge = baseline.titleLarge.copy(fontFamily = manrope),
    titleMedium = baseline.titleMedium.copy(fontFamily = manrope),
    titleSmall = baseline.titleSmall.copy(fontFamily = manrope),
    bodyLarge = baseline.bodyLarge.copy(fontFamily = manrope),
    bodyMedium = baseline.bodyMedium.copy(fontFamily = manrope),
    bodySmall = baseline.bodySmall.copy(fontFamily = manrope),
    labelLarge = baseline.labelLarge.copy(fontFamily = manrope),
    labelMedium = baseline.labelMedium.copy(fontFamily = manrope),
    labelSmall = baseline.labelSmall.copy(fontFamily = manrope),
)
