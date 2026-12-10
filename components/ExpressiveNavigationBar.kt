package com.filbanfi.designpack.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.expandHorizontally
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkHorizontally
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.FloatingToolbarDefaults
import androidx.compose.material3.HorizontalFloatingToolbar
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalFloatingToolbar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.filbanfi.designpack.ui.motion.AppMotion
import com.filbanfi.designpack.ui.theme.ExpressiveShapes

/**
 * M3 Expressive adaptive navigation component.
 *
 * Automatically switches layout based on screen width:
 * - Narrow screens (< 600dp): horizontal floating pill at the bottom (Dock pattern)
 * - Wide screens (>= 600dp): vertical floating bar on the left (Rail pattern)
 *
 * Both modes share the same expanding-chip logic:
 * active item shows icon + label, inactive items show icon only.
 *
 * Uses HorizontalFloatingToolbar / VerticalFloatingToolbar (M3 1.4+)
 * for the floating pill container, with proper accessibility.
 */
data class NavItem(
    val icon: ImageVector,
    val label: String
)

private const val WIDTH_BREAKPOINT_DP = 600

private val DOCK_HEIGHT = 72.dp
private val RAIL_WIDTH = 80.dp
private val ITEM_SIZE = 56.dp
private val ICON_SIZE = 24.dp

@Composable
fun ExpressiveAdaptiveNav(
    items: List<NavItem>,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints(modifier = modifier) {
        val isWide = maxWidth >= WIDTH_BREAKPOINT_DP.dp

        if (isWide) {
            ExpressiveNavRail(
                items = items,
                selectedIndex = selectedIndex,
                onItemSelected = onItemSelected
            )
        } else {
            ExpressiveNavDock(
                items = items,
                selectedIndex = selectedIndex,
                onItemSelected = onItemSelected
            )
        }
    }
}

// ─── HORIZONTAL DOCK (narrow screens) ──────────────────────────────────────

@Composable
private fun ExpressiveNavDock(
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
                isHorizontal = true,
                onClick = { onItemSelected(index) }
            )
        }
    }
}

// ─── VERTICAL RAIL (wide screens) ──────────────────────────────────────────

@Composable
private fun ExpressiveNavRail(
    items: List<NavItem>,
    selectedIndex: Int,
    onItemSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = MaterialTheme.colorScheme.surface.luminance() < 0.5f

    VerticalFloatingToolbar(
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
            .fillMaxHeight()
            .width(RAIL_WIDTH)
    ) {
        items.forEachIndexed { index, item ->
            DockItem(
                item = item,
                selected = index == selectedIndex,
                isDark = isDark,
                isHorizontal = false,
                onClick = { onItemSelected(index) }
            )
        }
    }
}

// ─── SHARED ITEM (adapts orientation) ──────────────────────────────────────

@Composable
private fun DockItem(
    item: NavItem,
    selected: Boolean,
    isDark: Boolean,
    isHorizontal: Boolean,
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

    // Micro "pop" on the icon when selected
    val iconScale by animateFloatAsState(
        targetValue = if (selected) 1.1f else 1f,
        animationSpec = AppMotion.micro,
        label = "navIconScale"
    )

    val orientationArrangement = if (isHorizontal) {
        Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
    } else {
        Arrangement.spacedBy(8.dp, Alignment.CenterVertically)
    }

    val orientationAlignment = if (isHorizontal) Alignment.CenterVertically else Alignment.CenterHorizontally

    Row(
        modifier = Modifier
            .then(if (isHorizontal) Modifier.height(ITEM_SIZE) else Modifier.width(ITEM_SIZE))
            .clip(ExpressiveShapes.extraLarge)
            .background(containerColor)
            .selectable(
                selected = selected,
                role = Role.Tab,
                onClick = onClick
            )
            .defaultMinSize(minWidth = ITEM_SIZE, minHeight = ITEM_SIZE)
            .padding(
                horizontal = if (isHorizontal && selected) 16.dp else 12.dp,
                vertical = if (!isHorizontal && selected) 16.dp else 12.dp
            ),
        verticalAlignment = orientationAlignment,
        horizontalArrangement = orientationArrangement
    ) {
        Icon(
            imageVector = item.icon,
            contentDescription = if (selected) null else item.label,
            tint = contentColor,
            modifier = Modifier
                .size(ICON_SIZE)
                .scale(iconScale)
        )

        AnimatedVisibility(
            visible = selected,
            enter = fadeIn(animationSpec = AppMotion.component) +
                    if (isHorizontal) expandHorizontally(
                        animationSpec = AppMotion.component,
                        clip = false
                    ) else expandVertically(
                        animationSpec = AppMotion.component,
                        clip = false
                    ),
            exit = fadeOut(animationSpec = AppMotion.component) +
                    if (isHorizontal) shrinkHorizontally(
                        animationSpec = AppMotion.component,
                        clip = false
                    ) else shrinkVertically(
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





/* HOW TO USE


val tabs = listOf(
    NavItem(Icons.Default.Home, "Home"),
    NavItem(Icons.Default.Search, "Search"),
    NavItem(Icons.Default.Settings, "Settings")
)
var selected by remember { mutableStateOf(0) }

// Un solo componente, si adatta da solo:
ExpressiveAdaptiveNav(
    items = tabs,
    selectedIndex = selected,
    onItemSelected = { selected = it }
)



*/
