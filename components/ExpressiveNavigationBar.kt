package com.filbanfi.designpack.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.FloatingToolbarDefaults
import androidx.compose.material3.HorizontalFloatingToolbar
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.filbanfi.designpack.ui.motion.AppMotion
import com.filbanfi.designpack.ui.theme.ExpressiveShapes

/**
 * M3 Expressive expanding pill navigation dock.
 *
 * Active item expands to show icon + label; inactive items show icon only.
 * Uses HorizontalFloatingToolbar for the floating pill container,
 * with proper accessibility (selectableGroup + Role.Tab).
 *
 * Colour logic: dark mode uses primary for the active chip,
 * light mode uses surfaceContainer. This avoids secondaryContainer
 * which can rotate off-seed on dynamic colour schemes.
 */
data class NavItem(
    val icon: ImageVector,
    val label: String
)

private val DOCK_HEIGHT = 72.dp
private val ITEM_HEIGHT = 56.dp
private val ICON_SIZE = 24.dp

@Composable
fun ExpressiveDock(
    items: List<NavItem>,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f

    HorizontalFloatingToolbar(
        expanded = true,
        colors = if (isDark) {
            FloatingToolbarDefaults.standardFloatingToolbarColors(
                toolbarContainerColor = MaterialTheme.colorScheme.surfaceContainerHighest,
                toolbarContentColor = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            FloatingToolbarDefaults.vibrantFloatingToolbarColors()
        },
        expandedShadowElevation = 6.dp,
        collapsedShadowElevation = 6.dp,
        modifier = modifier
            .selectableGroup()
            .height(DOCK_HEIGHT)
    ) {
        items.forEachIndexed { index, item ->
            DockItem(
                item = item,
                selected = index == selectedIndex,
                isDark = isDark,
                onClick = { onItemSelected(index) }
            )
        }
    }
}

@Composable
private fun DockItem(
    item: NavItem,
    selected: Boolean,
    isDark: Boolean,
    onClick: () -> Unit
) {
    val scheme = MaterialTheme.colorScheme

    val containerColor = when {
        !selected -> Color.Transparent
        isDark -> scheme.primary
        else -> scheme.surfaceContainer
    }

    val contentColor = when {
        !selected -> LocalContentColor.current
        isDark -> scheme.onPrimary
        else -> scheme.onSurface
    }

    Row(
        modifier = Modifier
            .height(ITEM_HEIGHT)
            .clip(ExpressiveShapes.extraLarge)
            .background(containerColor)
            .selectable(
                selected = selected,
                role = Role.Tab,
                onClick = onClick
            )
            .defaultMinSize(minWidth = ITEM_HEIGHT)
            .padding(horizontal = if (selected) 16.dp else 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = if (selected) null else item.label,
            tint = contentColor,
            modifier = Modifier.size(ICON_SIZE)
        )

        AnimatedVisibility(
            visible = selected,
            enter = fadeIn(animationSpec = AppMotion.component) +
                    expandHorizontally(
                        animationSpec = AppMotion.component,
                        clip = false
                    ),
            exit = fadeOut(animationSpec = AppMotion.component) +
                    shrinkHorizontally(
                        animationSpec = AppMotion.component,
                        clip = false
                    )
        ) {
            Text(
                text = item.label,
                style = MaterialTheme.typography.labelLarge,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Clip
            )
        }
    }
}
