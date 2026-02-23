package com.example.dvtandroidassessment.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.example.dvtandroidassessment.R

private val interFontFamily = FontFamily(
    Font(R.font.inter_variable, FontWeight.Normal),
    Font(R.font.inter_italics, FontWeight.Normal),

    )

// Default Material 3 typography values
val baseline = Typography()

val Typography = with(baseline) {
    Typography(
        displayLarge = displayLarge.copy(fontFamily = interFontFamily),
        displayMedium = displayMedium.copy(fontFamily = interFontFamily),
        displaySmall = displaySmall.copy(fontFamily = interFontFamily),
        headlineLarge = headlineLarge.copy(fontFamily = interFontFamily),
        headlineMedium = headlineMedium.copy(fontFamily = interFontFamily),
        headlineSmall = headlineSmall.copy(fontFamily = interFontFamily),
        titleLarge = titleLarge.copy(fontFamily = interFontFamily),
        titleMedium = titleMedium.copy(fontFamily = interFontFamily),
        titleSmall = titleSmall.copy(fontFamily = interFontFamily),
        bodyLarge = bodyLarge.copy(fontFamily = interFontFamily),
        bodyMedium = bodyMedium.copy(fontFamily = interFontFamily),
        bodySmall = bodySmall.copy(fontFamily = interFontFamily),
        labelLarge = labelLarge.copy(fontFamily = interFontFamily),
        labelMedium = labelMedium.copy(fontFamily = interFontFamily),
        labelSmall = labelSmall.copy(fontFamily = interFontFamily),
    )
}
