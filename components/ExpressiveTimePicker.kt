package com.filbanfi.designpack.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerDefaults
import androidx.compose.material3.TimePickerDialog
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.filbanfi.designpack.ui.theme.ExpressiveShapes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpressiveTimePickerDialog(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    onConfirmClick: () -> Unit,
    modifier: Modifier = Modifier,
    timePickerState = rememberTimePickerState(),
    confirmButton: @Composable () -> Unit,
    dismissButton: @Composable (() -> Unit)? = null
) {
    if (visible) {
        TimePickerDialog(
            onDismissRequest = onDismissRequest,
            confirmButton = confirmButton,
            dismissButton = dismissButton,
            modifier = modifier,
            shape = ExpressiveShapes.large,
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = 6.dp,
            enterTransition = fadeIn(animationSpec = spring(dampingRatio = 0.6f, stiffness = 300f)) +
                    scaleIn(
                        initialScale = 0.9f,
                        animationSpec = spring(dampingRatio = 0.6f, stiffness = 300f)
                    ),
            exitTransition = fadeOut() + scaleOut(targetScale = 0.9f),
        ) {
            TimePicker(
                state = timePickerState,
                colors = TimePickerDefaults.colors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    clockDialColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    clockDialSelectedContentColor = MaterialTheme.colorScheme.onPrimary,
                    clockDialUnselectedContentColor = MaterialTheme.colorScheme.onSurface,
                    timeSelectorSelectedContainerColor = MaterialTheme.colorScheme.primary,
                    timeSelectorSelectedContentColor = MaterialTheme.colorScheme.onPrimary,
                    timeSelectorUnselectedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    timeSelectorUnselectedContentColor = MaterialTheme.colorScheme.onSurface,
                    periodSelectorSelectedContainerColor = MaterialTheme.colorScheme.primary,
                    periodSelectorSelectedContentColor = MaterialTheme.colorScheme.onPrimary,
                    periodSelectorUnselectedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    periodSelectorUnselectedContentColor = MaterialTheme.colorScheme.onSurface,
                    periodSelectorBorderColor = MaterialTheme.colorScheme.outline,
                    clockDialSelectorContentColor = MaterialTheme.colorScheme.primary,
                    timeSelectorBorderColor = MaterialTheme.colorScheme.outline,
                )
            )
        }
    }
}package com.filbanfi.designpack.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerDefaults
import androidx.compose.material3.TimePickerDialog
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.filbanfi.designpack.ui.theme.ExpressiveShapes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpressiveTimePickerDialog(
    visible: Boolean,
    onDismissRequest: () -> Unit,
    onConfirmClick: () -> Unit,
    modifier: Modifier = Modifier,
    timePickerState = rememberTimePickerState(),
    confirmButton: @Composable () -> Unit,
    dismissButton: @Composable (() -> Unit)? = null
) {
    if (visible) {
        TimePickerDialog(
            onDismissRequest = onDismissRequest,
            confirmButton = confirmButton,
            dismissButton = dismissButton,
            modifier = modifier,
            shape = ExpressiveShapes.large,
            containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
            tonalElevation = 6.dp,
            enterTransition = fadeIn(animationSpec = spring(dampingRatio = 0.6f, stiffness = 300f)) +
                    scaleIn(
                        initialScale = 0.9f,
                        animationSpec = spring(dampingRatio = 0.6f, stiffness = 300f)
                    ),
            exitTransition = fadeOut() + scaleOut(targetScale = 0.9f),
        ) {
            TimePicker(
                state = timePickerState,
                colors = TimePickerDefaults.colors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    clockDialColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    clockDialSelectedContentColor = MaterialTheme.colorScheme.onPrimary,
                    clockDialUnselectedContentColor = MaterialTheme.colorScheme.onSurface,
                    timeSelectorSelectedContainerColor = MaterialTheme.colorScheme.primary,
                    timeSelectorSelectedContentColor = MaterialTheme.colorScheme.onPrimary,
                    timeSelectorUnselectedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    timeSelectorUnselectedContentColor = MaterialTheme.colorScheme.onSurface,
                    periodSelectorSelectedContainerColor = MaterialTheme.colorScheme.primary,
                    periodSelectorSelectedContentColor = MaterialTheme.colorScheme.onPrimary,
                    periodSelectorUnselectedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    periodSelectorUnselectedContentColor = MaterialTheme.colorScheme.onSurface,
                    periodSelectorBorderColor = MaterialTheme.colorScheme.outline,
                    clockDialSelectorContentColor = MaterialTheme.colorScheme.primary,
                    timeSelectorBorderColor = MaterialTheme.colorScheme.outline,
                )
            )
        }
    }
}
