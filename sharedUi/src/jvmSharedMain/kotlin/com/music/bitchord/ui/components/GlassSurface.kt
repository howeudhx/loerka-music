package com.music.bitchord.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CornerBasedShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color

/**
 * The app's liquid glass surface, provided by the app shell so shared screens
 * can draw the same glass as the floating bottom bar. Null when glass is off
 * or unavailable — [glassSurface] then falls back to the flat fill.
 */
val LocalGlassSurface =
    staticCompositionLocalOf<(@Composable (Modifier, CornerBasedShape) -> Modifier)?> { null }

/** Draws this surface as liquid glass sampling the app backdrop, or the flat fallback. */
@Composable
fun Modifier.glassSurface(shape: CornerBasedShape, fallback: Color): Modifier {
    val glass = LocalGlassSurface.current
    return if (glass != null) glass(this, shape) else this.clip(shape).background(fallback)
}
