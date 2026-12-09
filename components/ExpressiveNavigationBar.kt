package com.filbanfi.designpack.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import com.filbanfi.designpack.ui.motion.AppMotion
import com.filbanfi.designpack.ui.motion.ExpressiveEasing

@Composable
fun ExpressiveNavigationBar(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    NavigationBar(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surfaceColorAtElevation(2.dp),
        content = content
    )
}

@Composable
fun ExpressiveNavigationBarItem(
    selected: Boolean,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    selectedIcon: @Composable (() -> Unit)? = null,
    label: @Composable (() -> Unit)? = null,
    alwaysShowLabel: Boolean = true
) {
    val interactionSource = remember { MutableInteractionSource() }
    
    val iconScale by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (selected) 1.1f else 1f,
        animationSpec = AppMotion.micro,
        label = "navIconScale"
    )

    NavigationBarItem(
        selected = selected,
        onClick = onClick,
        icon = {
            AnimatedContent(
                targetState = selected,
                transitionSpec = {
                    fadeIn(tween(AppMotion.DURATION_COMPONENT, easing = ExpressiveEasing.EmphasizedDecelerate)) +
                        scaleIn(initialScale = 0.8f, animationSpec = AppMotion.micro) togetherWith
                        fadeOut(tween(AppMotion.DURATION_COMPONENT / 2))
                },
                label = "navIconTransition"
            ) { isSelected ->
                val currentIcon = if (isSelected && selectedIcon != null) selectedIcon else icon
                Box(modifier = Modifier.scale(iconScale)) {
                    currentIcon()
                }
            }
        },
        label = label,
        alwaysShowLabel = alwaysShowLabel,
        interactionSource = interactionSource,
        modifier = modifier,
        colors = NavigationBarItemDefaults.colors(
            selectedIconColor = MaterialTheme.colorScheme.onSecondaryContainer,
            selectedTextColor = MaterialTheme.colorScheme.onSecondaryContainer,
            indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
        )
    )
}
