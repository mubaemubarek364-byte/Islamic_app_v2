package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Physical mosque wall-clock 7-segment LED renderer with dim unlit ghost segments.
 * Immune to any custom system font installed on the user's device.
 *
 * Segment mapping:
 *    --- a (0) ---
 *   |             |
 *  f (5)         b (1)
 *   |             |
 *    --- g (6) ---
 *   |             |
 *  e (4)         c (2)
 *   |             |
 *    --- d (3) ---
 */
private val segmentMap = mapOf(
    '0' to intArrayOf(1, 1, 1, 1, 1, 1, 0),
    '1' to intArrayOf(0, 1, 1, 0, 0, 0, 0),
    '2' to intArrayOf(1, 1, 0, 1, 1, 0, 1),
    '3' to intArrayOf(1, 1, 1, 1, 0, 0, 1),
    '4' to intArrayOf(0, 1, 1, 0, 0, 1, 1),
    '5' to intArrayOf(1, 0, 1, 1, 0, 1, 1),
    '6' to intArrayOf(1, 0, 1, 1, 1, 1, 1),
    '7' to intArrayOf(1, 1, 1, 0, 0, 0, 0),
    '8' to intArrayOf(1, 1, 1, 1, 1, 1, 1),
    '9' to intArrayOf(1, 1, 1, 1, 0, 1, 1),
    '-' to intArrayOf(0, 0, 0, 0, 0, 0, 1),
    ' ' to intArrayOf(0, 0, 0, 0, 0, 0, 0)
)

@Composable
fun SevenSegmentDisplay(
    text: String,
    activeColor: Color,
    dimColor: Color,
    digitHeight: Dp,
    modifier: Modifier = Modifier,
    digitSpacing: Dp = 2.dp
) {
    val digitWidth = digitHeight * 0.56f
    val colonWidth = digitHeight * 0.22f

    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(digitSpacing),
        verticalAlignment = Alignment.CenterVertically
    ) {
        text.forEach { ch ->
            when (ch) {
                ':' -> SevenSegmentColon(
                    activeColor = activeColor,
                    height = digitHeight,
                    width = colonWidth
                )
                ' ' -> Canvas(
                    modifier = Modifier
                        .width(digitWidth * 0.45f)
                        .height(digitHeight)
                ) {}
                else -> SevenSegmentDigit(
                    char = ch,
                    activeColor = activeColor,
                    dimColor = dimColor,
                    width = digitWidth,
                    height = digitHeight
                )
            }
        }
    }
}

@Composable
private fun SevenSegmentColon(
    activeColor: Color,
    height: Dp,
    width: Dp
) {
    Canvas(
        modifier = Modifier
            .width(width)
            .height(height)
    ) {
        val r = (size.width * 0.34f).coerceAtLeast(1.8f)
        val cx = size.width / 2f
        drawCircle(color = activeColor, radius = r, center = Offset(cx, size.height * 0.32f))
        drawCircle(color = activeColor, radius = r, center = Offset(cx, size.height * 0.68f))
    }
}

@Composable
private fun SevenSegmentDigit(
    char: Char,
    activeColor: Color,
    dimColor: Color,
    width: Dp,
    height: Dp
) {
    val mask = segmentMap[char] ?: segmentMap[' ']!!
    Canvas(
        modifier = Modifier
            .width(width)
            .height(height)
    ) {
        val w = size.width
        val h = size.height
        val t = (w * 0.19f).coerceAtLeast(2f) // segment thickness
        val g = t * 0.22f                     // gap between segment tips
        val halfT = t / 2f
        val midY = h / 2f

        fun drawHoriz(yCenter: Float, on: Boolean) {
            val left = halfT + g
            val right = w - halfT - g
            val path = Path().apply {
                moveTo(left, yCenter)
                lineTo(left + halfT * 0.85f, yCenter - halfT)
                lineTo(right - halfT * 0.85f, yCenter - halfT)
                lineTo(right, yCenter)
                lineTo(right - halfT * 0.85f, yCenter + halfT)
                lineTo(left + halfT * 0.85f, yCenter + halfT)
                close()
            }
            drawPath(path, if (on) activeColor else dimColor)
        }

        fun drawVert(xCenter: Float, top: Float, bottom: Float, on: Boolean) {
            val tTop = top + g
            val bBot = bottom - g
            val path = Path().apply {
                moveTo(xCenter, tTop)
                lineTo(xCenter + halfT, tTop + halfT * 0.85f)
                lineTo(xCenter + halfT, bBot - halfT * 0.85f)
                lineTo(xCenter, bBot)
                lineTo(xCenter - halfT, bBot - halfT * 0.85f)
                lineTo(xCenter - halfT, tTop + halfT * 0.85f)
                close()
            }
            drawPath(path, if (on) activeColor else dimColor)
        }

        // a, b, c, d, e, f, g
        drawHoriz(halfT, mask[0] == 1)                // a (top)
        drawVert(w - halfT, halfT, midY, mask[1] == 1) // b (top-right)
        drawVert(w - halfT, midY, h - halfT, mask[2] == 1) // c (bottom-right)
        drawHoriz(h - halfT, mask[3] == 1)            // d (bottom)
        drawVert(halfT, midY, h - halfT, mask[4] == 1) // e (bottom-left)
        drawVert(halfT, halfT, midY, mask[5] == 1)     // f (top-left)
        drawHoriz(midY, mask[6] == 1)                 // g (middle)
    }
}
