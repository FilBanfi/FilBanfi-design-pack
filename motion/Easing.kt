package com.filbanfi.designpack.ui.motion

import androidx.compose.animation.core.CubicBezierEasing

/**
 * Material 3 Expressive Easing Curves
 * Official values from: https://m3.material.io/foundations/motion/easing
 */
object ExpressiveEasing {
    
    /** The signature M3 Expressive curve - dramatic acceleration, soft landing */
    val Emphasized = CubicBezierEasing(0.2f, 0f, 0f, 1f)
    
    /** Entering elements (fast start, gentle stop) */
    val EmphasizedDecelerate = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1f)
    
    /** Exiting elements (gentle start, fast exit) */
    val EmphasizedAccelerate = CubicBezierEasing(0.3f, 0f, 0.8f, 0.15f)
    
    /** Standard curve for most UI transitions */
    val Standard = CubicBezierEasing(0.2f, 0f, 0f, 1f)
    
    val StandardDecelerate = CubicBezierEasing(0f, 0f, 0f, 1f)
    val StandardAccelerate = CubicBezierEasing(0.3f, 0f, 1f, 1f)
    
    /** Extra bouncy curve for playful moments (success, celebrations) */
    val Playful = CubicBezierEasing(0.1f, 0.8f, 0.2f, 1.2f)
}
