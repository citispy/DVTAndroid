package com.example.dvtandroidassessment.core.presentation.components

import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.painter.Painter

@Composable
fun RotatingIcon(
    modifier: Modifier = Modifier,
    initialValue: Float = 0f,
    targetValue: Float = 360f,
    durationMillis: Int = 5000,
    icon: Painter,
    tint: Color = MaterialTheme.colorScheme.onSurfaceVariant
) {
    val infiniteTransition = rememberInfiniteTransition(label = "rotation")
    val rotation by infiniteTransition.animateFloat(
        initialValue = initialValue,
        targetValue = targetValue,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = durationMillis, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )
    Icon(
        modifier = modifier
            .graphicsLayer {
                rotationZ = rotation
            },
        painter = icon,
        contentDescription = null,
        tint = tint
    )
}

@Composable
fun PulsatingIcon(
    modifier: Modifier = Modifier,
    initialValue: Float = 0.8f,
    targetValue: Float = 1f,
    durationMillis: Int = 1000,
    icon: Painter,
    tint: Color = MaterialTheme.colorScheme.onSurfaceVariant
) {
    val infiniteTransition = rememberInfiniteTransition(label = "scale")
    val scale by infiniteTransition.animateFloat(
        initialValue = initialValue,
        targetValue = targetValue,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = durationMillis, easing = FastOutLinearInEasing),
            repeatMode = RepeatMode.Reverse
        )
    )
    Icon(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
        painter = icon,
        contentDescription = null,
        tint = tint
    )
}