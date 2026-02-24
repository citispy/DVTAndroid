package com.example.dvtandroidassessment.core.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import com.example.dvtandroidassessment.ui.theme.PreviewTheme
import com.example.dvtandroidassessment.ui.theme.ThemePreviews

@Composable
fun PrimaryButton(
    modifier: Modifier = Modifier,
    text: String,
    onClick: () -> Unit,
    enabled: Boolean = true
) {
    Button(
        modifier = modifier,
        onClick = onClick,
        enabled = enabled
    ) {
        Text(text = text)
    }
}

@Composable
fun PrimaryTextButton(
    modifier: Modifier = Modifier,
    text: String,
    onClick: () -> Unit,
    enabled: Boolean = true
) {
    TextButton(
        modifier = modifier,
        onClick = onClick,
        enabled = enabled
    ) {
        Text(text = text)
    }
}

@Composable
fun PrimaryIconButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    painter: Painter
) {
    IconButton(
        modifier = modifier,
        onClick = onClick
    ) {
        Icon(
            painter = painter,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            contentDescription = null
        )
    }
}

@ThemePreviews
@Composable
private fun PrimaryButtonPreview() {
    PreviewTheme(Modifier.fillMaxWidth()) {
        PrimaryButton(
            modifier = Modifier.fillMaxWidth(),
            text = "Click me!",
            onClick = {}
        )
    }
}

@ThemePreviews
@Composable
private fun PrimaryTextButtonPreview() {
    PreviewTheme(Modifier.fillMaxWidth()) {
        PrimaryTextButton(
            modifier = Modifier.fillMaxWidth(),
            text = "Click me!",
            onClick = {}
        )
    }
}