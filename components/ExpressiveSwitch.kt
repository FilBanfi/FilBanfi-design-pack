package com.filbanfi.designpack.ui.components

import androidx.compose.animation.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.filbanfi.designpack.ui.motion.AppMotion
import com.filbanfi.designpack.ui.theme.expressiveBounce

@Composable
fun ExpressiveSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    
    val thumbWidth by animateDpAsState(
        targetValue = when {
            isPressed -> 28.dp
            checked -> 24.dp
            else -> 16.dp
        },
        animationSpec = AppMotion.component,
        label = "expressiveSwitchThumb"
    )
    
    Switch(
        checked = checked,
        onCheckedChange = onCheckedChange,
        modifier = modifier.expressiveBounce(interactionSource),
        interactionSource = interactionSource,
        enabled = enabled,
        colors = SwitchDefaults.colors(
            checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
            checkedTrackColor = MaterialTheme.colorScheme.primary,
            uncheckedThumbColor = MaterialTheme.colorScheme.outline,
            uncheckedTrackColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        thumbContent = {
            Box(
                modifier = Modifier
                    .width(thumbWidth)
                    .height(16.dp)
                    .background(
                        color = if (checked) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.surface,
                        shape = CircleShape
                    )
            )
        }
    )
}
