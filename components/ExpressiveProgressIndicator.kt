package com.filbanfi.designpack.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.filbanfi.designpack.ui.motion.AppMotion

@Composable
fun ExpressiveLinearProgressIndicator(
    progress: () -> Float,
    modifier: Modifier = Modifier,
    trackColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.surfaceVariant,
    color: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.primary
) {
    // Animate the progress value with a smooth, slightly bouncy spring
    val animatedProgress by animateFloatAsState(
        targetValue = progress(),
        animationSpec = tween(
            durationMillis = 300,
            easing = AppMotion.component // Uses the spring spec
        ),
        label = "progressAnim"
    )

    LinearProgressIndicator(
        progress = { animatedProgress },
        modifier = modifier
            .fillMaxWidth()
            .height(8.dp), // Slightly thicker than default for better visibility
        trackColor = trackColor,
        color = color,
        drawStopIndicator = { }, // Removes the sharp stop line for a cleaner look
    )
}
