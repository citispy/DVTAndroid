package com.example.dvtandroidassessment.ui.theme

import android.content.res.Configuration
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

private val DarkColorScheme = darkColorScheme(
    primary = Sunny,
    secondary = Cloudy,
    tertiary = Rainy,
    onSurfaceVariant = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = Sunny,
    secondary = Cloudy,
    tertiary = Rainy,
    onSurfaceVariant = Color.White
)

@Composable
fun DVTAndroidAssessmentTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

/**
 * Themed preview helper component.
 *
 * Uses [DVTAndroidAssessmentTheme] to provide a background color that is aware of dark mode changes.
 *
 * Dark theme is disabled because the app doesn't support it.
 */
@Composable
fun PreviewTheme(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    DVTAndroidAssessmentTheme(darkTheme = false) {
        Surface(
            modifier = modifier,
            color = MaterialTheme.colorScheme.background
        ) {
            content()
        }
    }
}

/**
 * Multipreview annotation that represents light and dark themes. Add this annotation to a
 * composable to render the both themes.
 */
@Preview(uiMode = Configuration.UI_MODE_NIGHT_NO, name = "Light")
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES, name = "Dark")
annotation class ThemePreviews