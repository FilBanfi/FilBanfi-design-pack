package com.filbanfi.designpack.ui.theme

import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.foundation.shape.CornerSize
import androidx.compose.material3.Shapes
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.graphics.shapes.CornerRounding
import androidx.graphics.shapes.RoundedPolygon
import androidx.graphics.shapes.toPath

/**
 * Material 3 Expressive uses SQUIRCLES (superellipses), not circular rounded corners.
 * This gives that "organic", "soft" look that defines M3 Expressive.
 * 
 * Based on: https://m3.material.io/foundations/adaptive-layout/large-screen/overview
 */

/**
 * A Shape that renders as a squircle (superellipse) using androidx.graphics.shapes.
 * @param rounding The corner rounding amount (0f = sharp, 1f = fully rounded)
 */
class SquircleShape(private val rounding: Float) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val cornerRadius = rounding * minOf(size.width, size.height) / 2f
        val polygon = RoundedPolygon(
            width = size.width,
            height = size.height,
            perVertexRounding = listOf(
                CornerRounding(cornerRadius),
                CornerRounding(cornerRadius),
                CornerRounding(cornerRadius),
                CornerRounding(cornerRadius)
            )
        )
        return Outline.Generic(polygon.toPath())
    }
}

// ── EXPRESSIVE SHAPE TOKENS ────────────────────────────────────────────────
// M3 Expressive uses variable corner radii: small elements = less round,
// large elements = more round. This creates visual hierarchy.

object ExpressiveShapes {
    val extraSmall: CornerBasedShape = androidx.compose.foundation.shape.RoundedCornerShape(4.dp)
    val small: CornerBasedShape = androidx.compose.foundation.shape.RoundedCornerShape(8.dp)
    val medium: Shape = SquircleShape(0.25f)      // ~12dp equivalent
    val large: Shape = SquircleShape(0.4f)        // ~16dp equivalent
    val extraLarge: Shape = SquircleShape(0.6f)   // ~24dp equivalent
    val pill: Shape = SquircleShape(1.0f)         // Fully rounded (for chips, FAB)
}
