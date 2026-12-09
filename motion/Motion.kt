package com.filbanfi.designpack.ui.motion

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring

/**
 * Material 3 Expressive Motion Tokens
 * Based on: https://m3.material.io/foundations/motion/overview
 * 
 * Key principle: lower damping = more bounce, higher stiffness = snappier.
 * "Expressive" means playful, organic, alive — not rigid.
 */
object AppMotion {
    
    // ── SPRING PHYSICS ─────────────────────────────────────────────────────
    // DampingRatio: 0.4 = molto bouncy, 0.55 = medio, 0.75 = sottile
    // Stiffness: più alta = più rapida la risposta
    
    /** Micro-interazioni (hover, tap, icon toggle) - 100-200ms perceived */
    val micro = spring(
        dampingRatio = 0.55f,
        stiffness = Spring.StiffnessMediumHigh // ~500
    )
    
    /** Componenti (button press, card tap, chip select) - 200-300ms */
    val component = spring(
        dampingRatio = 0.45f,  // Più bouncy del micro
        stiffness = 400f
    )
    
    /** Transizioni di pagina (navigation, sheet, dialog) - 300-400ms */
    val page = spring(
        dampingRatio = 0.6f,
        stiffness = 250f
    )
    
    /** Grandi transizioni (hero, shared element) - 400-500ms */
    val large = spring(
        dampingRatio = 0.65f,
        stiffness = 180f
    )
    
    /** "Playful" - per success animations, celebrations, Easter eggs */
    val playful = spring(
        dampingRatio = 0.4f,   // Molto bouncy
        stiffness = 350f
    )
    
    // ── DURATIONS (per tween-based animations) ─────────────────────────────
    const val DURATION_MICRO = 100L
    const val DURATION_COMPONENT = 200L
    const val DURATION_PAGE = 300L
    const val DURATION_LARGE = 400L
    
    // ── STAGGER (per liste e grid animate) ─────────────────────────────────
    const val STAGGER_DELAY = 40L  // ms tra ogni elemento
}
