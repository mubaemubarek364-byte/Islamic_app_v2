package com.example.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Royal Sanctuary — Deep Emerald & Burnished Gold visual system.
 * Harmonizes with the ornate mosque clock Home screen and the custom emerald-and-gold app icon.
 */
object SanctuaryPalette {
    // Deep Atmospheric Emerald Backdrop
    val DeepNight = Color(0xFF052118)
    val EmeraldCanvas = Color(0xFF093225)
    val EmeraldMid = Color(0xFF0C3E2E)

    // Layered Elevated Emerald Surfaces
    val Surface = Color(0xFF0F4433)
    val SurfaceElevated = Color(0xFF155440)
    val SurfaceActive = Color(0xFF1A624B)
    val SubtleTint = Color(0xFF0C382A)

    // Burnished Gold Accents (never harsh neon yellow)
    val Gold = Color(0xFFD9B454)
    val GoldBright = Color(0xFFF0D483)
    val GoldMuted = Color(0xFFB5923D)
    val GoldSoft = Color(0xFFF7E7B8)
    val GoldBorder = Color(0x47D9B454)       // ~28% alpha delicate gold rim
    val GoldBorderStrong = Color(0x88E8C76A) // ~53% alpha active gold rim
    val GoldSubtleBg = Color(0x22D9B454)     // ~13% alpha golden wash

    // Semantic Tints
    val Primary = Gold
    val PrimaryLight = EmeraldMid
    val PrimaryDark = DeepNight
    val Canvas = EmeraldCanvas
    val Hairline = Color(0x2ED9B454)         // delicate gold-tinted divider

    // Crisp Readable Typography Colors
    val TextPrimary = Color(0xFFFAF5E8)      // Warm Ivory
    val TextSecondary = Color(0xFFB7C9BF)    // Soft Sage-Ivory
    val TextOnGold = Color(0xFF06241B)       // Deep Emerald ink for gold buttons

    // Status Colors (harmonized to dark emerald)
    val Success = Color(0xFF6CE5A0)
    val SuccessBg = Color(0x266CE5A0)
    val Warning = Color(0xFFF4B662)
    val WarningBg = Color(0x24F4B662)
    val Danger = Color(0xFFFF7A70)
    val DangerBg = Color(0x24FF7A70)

    // Backward-compatible Allah highlight on dark parchment-emerald
    val AllahHighlight = Color(0xFFFF6E6E)
}

/**
 * Rich deep-emerald gradient canvas with soft golden ambient glow and subtle 8-point
 * Islamic geometric watermark drawn behind screen content.
 */
@Composable
fun SanctuaryBackdrop(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        SanctuaryPalette.DeepNight,
                        SanctuaryPalette.EmeraldCanvas,
                        Color(0xFF072A1F),
                        SanctuaryPalette.DeepNight
                    )
                )
            )
            .drawBehind {
                // Soft warm golden glow near top-right corner
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            SanctuaryPalette.Gold.copy(alpha = 0.14f),
                            Color.Transparent
                        ),
                        center = Offset(size.width * 0.85f, size.height * 0.08f),
                        radius = size.width * 0.72f
                    ),
                    center = Offset(size.width * 0.85f, size.height * 0.08f),
                    radius = size.width * 0.72f
                )

                // Soft emerald glow near lower-left for depth
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFF1A7355).copy(alpha = 0.18f),
                            Color.Transparent
                        ),
                        center = Offset(size.width * 0.15f, size.height * 0.78f),
                        radius = size.width * 0.65f
                    ),
                    center = Offset(size.width * 0.15f, size.height * 0.78f),
                    radius = size.width * 0.65f
                )

                // Delicate 8-point Islamic star watermark in upper corner
                val cx = size.width * 0.90f
                val cy = size.height * 0.14f
                val outerR = size.minDimension * 0.24f
                val innerR = outerR * 0.72f
                val starColor = SanctuaryPalette.Gold.copy(alpha = 0.055f)

                val starPath = Path().apply {
                    for (i in 0 until 16) {
                        val r = if (i % 2 == 0) outerR else innerR
                        val angle = (i * 22.5 - 90.0) * PI / 180.0
                        val x = cx + (r * cos(angle)).toFloat()
                        val y = cy + (r * sin(angle)).toFloat()
                        if (i == 0) moveTo(x, y) else lineTo(x, y)
                    }
                    close()
                }
                drawPath(path = starPath, color = starColor, style = Stroke(width = 1.6.dp.toPx()))
                drawCircle(
                    color = starColor,
                    radius = outerR * 0.48f,
                    center = Offset(cx, cy),
                    style = Stroke(width = 1.2.dp.toPx())
                )
            },
        content = content
    )
}

/**
 * Refined dark-emerald card with delicate burnished-gold border.
 */
@Composable
fun SanctuaryCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(18.dp),
    color: Color = SanctuaryPalette.Surface,
    borderColor: Color = SanctuaryPalette.GoldBorder,
    borderWidth: Dp = 1.dp,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = shape,
        color = color,
        border = BorderStroke(borderWidth, borderColor),
        tonalElevation = 0.dp
    ) {
        Column(modifier = Modifier.fillMaxWidth(), content = content)
    }
}
