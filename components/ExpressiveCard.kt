package com.filbanfi.designpack.ui.components

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.filbanfi.designpack.ui.theme.expressiveBounce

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
