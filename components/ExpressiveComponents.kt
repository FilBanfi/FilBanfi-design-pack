package com.filbanfi.designpack.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.filbanfi.designpack.ui.motion.AppMotion
import com.filbanfi.designpack.ui.theme.expressiveBounce

// ── BUTTON (pill shape, bouncy) ────────────────────────────────────────────
@Composable
fun ExpressiveButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    
    Button(
        onClick = onClick,
        modifier = modifier.expressiveBounce(interactionSource),
        enabled = enabled,
        interactionSource = interactionSource,
        shape = MaterialTheme.shapes.extraLarge,  // Squircle pill
        content = content
    )
}

// ── CARD (bouncy, with tonal elevation) ────────────────────────────────────
@Composable
fun ExpressiveCard(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    
    Surface(
        onClick = onClick,
        modifier = modifier.expressiveBounce(interactionSource),
        interactionSource = interactionSource,
        shape = MaterialTheme.shapes.large,
        tonalElevation = 2.dp
    ) {
        content()
    }
}

// ── FAB (squircle, with scale animation) ───────────────────────────────────
@Composable
fun ExpressiveFAB(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: ImageVector,
    contentDescription: String?
) {
    val interactionSource = remember { MutableInteractionSource() }
    
    FloatingActionButton(
        onClick = onClick,
        modifier = modifier.expressiveBounce(interactionSource),
        interactionSource = interactionSource,
        shape = MaterialTheme.shapes.extraLarge,
        containerColor = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
    ) {
        Icon(imageVector = icon, contentDescription = contentDescription)
    }
}

// ── SWITCH (con thumb che si allunga durante il toggle - signature M3E) ────
@Composable
fun ExpressiveSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    
    // Il thumb si allunga quando premuto (signature M3 Expressive)
    val thumbWidth by animateDpAsState(
        targetValue = when {
            isPressed -> 28.dp  // Allungato
            checked -> 24.dp
            else -> 16.dp
        },
        animationSpec = AppMotion.component,
        label = "switchThumb"
    )
    
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier,
        interactionSource = interactionSource,
        enabled = enabled,
        thumbContent = {
            Box(
                modifier = Modifier
                    .width(thumbWidth)
                    .height(16.dp)
            )
        }
    )
}

// ── ANIMATED ICON (morph con scale + fade) ─────────────────────────────────
@Composable
fun AnimatedIcon(
    imageVector: ImageVector,
    contentDescription: String?,
    modifier: Modifier = Modifier
) {
    AnimatedContent(
        targetState = imageVector,
        transitionSpec = {
            fadeIn(tween(AppMotion.DURATION_COMPONENT, easing = ExpressiveEasing.EmphasizedDecelerate)) +
                scaleIn(
                    initialScale = 0.7f,
                    animationSpec = spring(dampingRatio = 0.5f, stiffness = 500f)
                ) togetherWith
                fadeOut(tween(AppMotion.DURATION_COMPONENT / 2))
        },
        label = "iconMorph"
    ) { targetIcon ->
        Icon(imageVector = targetIcon, contentDescription = contentDescription, modifier = modifier)
    }
}

// ── SUCCESS ANIMATION (bouncy check) ───────────────────────────────────────
@Composable
fun SuccessAnimation(
    visible: Boolean,
    modifier: Modifier = Modifier
) {
    val scale by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = AppMotion.playful,  // Molto bouncy
        label = "successScale"
    )
    
    if (visible || scale > 0.01f) {
        Icon(
            imageVector = Icons.Default.Check,
            contentDescription = "Success",
            tint = MaterialTheme.colorScheme.primary,
            modifier = modifier.size(48.dp).scale(scale)
        )
    }
}

// ── LOADING PULSE (con spring, non tween) ──────────────────────────────────
@Composable
fun LoadingPulse(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "loading")
    
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.85f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = spring(dampingRatio = 0.6f, stiffness = 300f),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )
    
    Box(
        modifier = modifier
            .size(24.dp)
            .scale(scale)
            .background(
                color = MaterialTheme.colorScheme.primary,
                shape = MaterialTheme.shapes.pill
            )
    )
}
