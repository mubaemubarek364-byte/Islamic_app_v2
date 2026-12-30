package com.example.ui.screens

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.view.SoundEffectConstants
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import kotlinx.coroutines.launch
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsPropertyKey
import androidx.compose.ui.semantics.SemanticsPropertyReceiver
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.sin

val DigitalTasbihCountKey = SemanticsPropertyKey<Int>("DigitalTasbihCount")
val DigitalTasbihRoundsKey = SemanticsPropertyKey<Int>("DigitalTasbihRounds")
val DigitalTasbihLcdTextKey = SemanticsPropertyKey<String>("DigitalTasbihLcdText")
val DigitalTasbihCountPressKey = SemanticsPropertyKey<Float>("DigitalTasbihCountPress")
val DigitalTasbihResetPressKey = SemanticsPropertyKey<Float>("DigitalTasbihResetPress")

var SemanticsPropertyReceiver.digitalTasbihCount by DigitalTasbihCountKey
var SemanticsPropertyReceiver.digitalTasbihRounds by DigitalTasbihRoundsKey
var SemanticsPropertyReceiver.digitalTasbihLcdText by DigitalTasbihLcdTextKey
var SemanticsPropertyReceiver.digitalTasbihCountPress by DigitalTasbihCountPressKey
var SemanticsPropertyReceiver.digitalTasbihResetPress by DigitalTasbihResetPressKey

/**
 * Shared royal midnight-blue, chrome silver, and warm gold palette for the Digital Tasbih screen.
 */
internal object DigitalTasbihPalette {
    val DeepNavyBg = Color(0xFF020B24)
    val GlassCard = Color(0xB8041436)
    val GlassCardStrong = Color(0xD9051842)
    val ElectricBlue = Color(0xFF1EA7FF)
    val ElectricBlueSoft = Color(0x991EA7FF)
    val GoldEnglish = Color(0xFFF0C95A)

    val SilverHighlight = Color(0xFFF7F9FC)
    val SilverBright = Color(0xFFDDE4F0)
    val SilverMid = Color(0xFF98A4B8)
    val SilverDark = Color(0xFF3E485C)
    val SilverShadow = Color(0xFF1B2333)

    val CobaltHighlight = Color(0xFF2896FF)
    val CobaltBright = Color(0xFF0064EE)
    val CobaltMid = Color(0xFF0038A8)
    val CobaltDeep = Color(0xFF001447)
    val CobaltAbyss = Color(0xFF01081E)

    val LcdTop = Color(0xFFBBD994)
    val LcdMid = Color(0xFFA0C276)
    val LcdBottom = Color(0xFF8AAA60)
    val LcdDigitOn = Color(0xFF10180B)
    val LcdDigitGhost = Color(0x1610180B)
    val LcdBezelDark = Color(0xFF09101C)

    val TextPrimary = Color(0xFFFFFFFF)
    val TextSecondary = Color(0xFFC6D6F5)
    val DangerSoft = Color(0xFFFF9DB4)
}

/**
 * Formats a counter value into a crisp 4-digit LCD readout (0000..9999).
 */
fun formatDigitalLcdDigits(count: Int): String {
    return count.coerceIn(0, 9999).toString().padStart(4, '0')
}

/**
 * Fires device vibration: a crisp short pulse per tap and a distinct longer pulse when a 33-round completes.
 */
@Suppress("DEPRECATION")
fun triggerTasbihVibration(context: Context, isRoundComplete: Boolean) {
    try {
        val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val vm = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
            vm?.defaultVibrator
        } else {
            context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
        } ?: return

        if (!vibrator.hasVibrator()) return

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            if (isRoundComplete) {
                val timings = longArrayOf(0L, 170L, 70L, 260L)
                val amplitudes = intArrayOf(0, 220, 0, 255)
                vibrator.vibrate(VibrationEffect.createWaveform(timings, amplitudes, -1))
            } else {
                vibrator.vibrate(VibrationEffect.createOneShot(32L, 190))
            }
        } else {
            vibrator.vibrate(if (isRoundComplete) 320L else 32L)
        }
    } catch (_: Throwable) {
        // Ignore gracefully on devices or environments without vibration hardware.
    }
}

/**
 * Photorealistic layered Compose implementation of a physical metallic blue digital finger Tasbih counter:
 * - Sculpted tapered-oval glossy cobalt-blue body with chrome silver metallic outer rails
 * - Recessed olive-green 4-digit 7-segment LCD with ghosted 8888 segments and subtle glass glare
 * - Radial-brushed stainless steel main COUNT button with real press-in & release spring physics
 * - Small radial-brushed silver RESET button with crisp RESET label and >= 48.dp touch target
 * - Metallic chrome bottom clasp, linked oval ring, and woven black textured nylon finger strap
 */
@Composable
fun DigitalFingerTasbihCounter(
    count: Int,
    completedRounds: Int,
    appLang: String,
    soundEnabled: Boolean,
    roundFlashToken: Int,
    onCountPress: () -> Unit,
    onResetPress: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val view = LocalView.current
    val density = LocalDensity.current
    val textMeasurer = rememberTextMeasurer()

    val lcdText = formatDigitalLcdDigits(count)

    val countInteraction = remember { MutableInteractionSource() }
    val countIsPressed by countInteraction.collectIsPressedAsState()

    val resetInteraction = remember { MutableInteractionSource() }
    val resetIsPressed by resetInteraction.collectIsPressedAsState()

    // Quick pulse animation so both finger-hold AND fast programmatic/quick taps visibly depress the button.
    val countPulse = remember { Animatable(0f) }
    val resetPulse = remember { Animatable(0f) }
    val roundFlash = remember { Animatable(0f) }

    val countHoldDepth by animateFloatAsState(
        targetValue = if (countIsPressed) 1f else 0f,
        animationSpec = if (countIsPressed) {
            tween(durationMillis = 55, easing = FastOutSlowInEasing)
        } else {
            spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessHigh)
        },
        label = "count_hold_depth"
    )
    val resetHoldDepth by animateFloatAsState(
        targetValue = if (resetIsPressed) 1f else 0f,
        animationSpec = if (resetIsPressed) {
            tween(durationMillis = 55, easing = FastOutSlowInEasing)
        } else {
            spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessHigh)
        },
        label = "reset_hold_depth"
    )

    // Brief LCD mint flash when a 33-round completes and resets to 0000.
    LaunchedEffect(roundFlashToken) {
        if (roundFlashToken > 0) {
            roundFlash.snapTo(1f)
            roundFlash.animateTo(0f, animationSpec = tween(durationMillis = 480, easing = FastOutSlowInEasing))
        }
    }

    val scope = rememberCoroutineScope()
    val latestSound by rememberUpdatedState(soundEnabled)
    val latestOnCount by rememberUpdatedState(onCountPress)
    val latestOnReset by rememberUpdatedState(onResetPress)

    val effectiveCountPress = maxOf(countHoldDepth, countPulse.value).coerceIn(0f, 1f)
    val effectiveResetPress = maxOf(resetHoldDepth, resetPulse.value).coerceIn(0f, 1f)

    val countA11y = when (appLang) {
        "am" -> "ቆጣሪ አዝራር፡ $lcdText። የተጠናቀቁ ዙሮች፡ $completedRounds።"
        "ar" -> "زر العد: $lcdText. الدورات المكتملة: $completedRounds."
        else -> "Count button: $lcdText. Completed rounds: $completedRounds."
    }
    val resetA11y = when (appLang) {
        "am" -> "ቆጠራ ማጥፊያ አዝራር"
        "ar" -> "زر إعادة الضبط"
        else -> "Reset counter"
    }

    // Device total aspect ratio (width / height) including bottom ring & woven finger strap
    val deviceAspect = 0.61f

    BoxWithConstraints(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        val maxW = maxWidth
        val maxH = maxHeight
        val targetW = min(maxW.value, maxH.value * deviceAspect).coerceAtLeast(160f).dp
        val targetH = (targetW.value / deviceAspect).dp

        val wPx = with(density) { targetW.toPx() }
        val hPx = with(density) { targetH.toPx() }

        // Normalized physical layout coordinates inside targetW x targetH
        val countCenterX = wPx * 0.50f
        val countCenterY = hPx * 0.445f
        val countOuterR = wPx * 0.215f

        val resetCenterX = wPx * 0.775f
        val resetCenterY = hPx * 0.372f
        val resetOuterR = wPx * 0.088f

        Box(
            modifier = Modifier
                .width(targetW)
                .height(targetH)
                .aspectRatio(deviceAspect)
                .testTag("digital_tasbih_device")
        ) {
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("digital_tasbih_canvas")
                    .semantics {
                        digitalTasbihCount = count
                        digitalTasbihRounds = completedRounds
                        digitalTasbihLcdText = lcdText
                        digitalTasbihCountPress = effectiveCountPress
                        digitalTasbihResetPress = effectiveResetPress
                    }
            ) {
                val w = size.width
                val h = size.height
                val bodyTop = h * 0.025f
                val bodyBottom = h * 0.695f
                val bodyH = bodyBottom - bodyTop
                val cx = w * 0.50f

                // 1. Ambient grounding shadow on the royal blue silk pedestal
                drawOval(
                    brush = Brush.radialGradient(
                        colors = listOf(Color(0xB8000412), Color(0x55000824), Color.Transparent),
                        center = Offset(cx + w * 0.03f, bodyBottom + h * 0.06f),
                        radius = w * 0.56f
                    ),
                    topLeft = Offset(w * 0.02f, bodyBottom - h * 0.05f),
                    size = Size(w * 0.96f, h * 0.32f)
                )

                // 2. Woven black textured nylon finger strap draping below the chrome ring
                drawWovenFingerStrap(w = w, h = h, ringCenterY = bodyBottom + h * 0.062f)

                // 3. Chrome mounting lug + linked metallic U-ring / loop at bottom of body
                drawChromeLugAndRing(cx = cx, bodyBottom = bodyBottom, w = w, h = h)

                // 4. Sculpted metallic silver outer casing & glossy cobalt-blue oval shell
                val outerPath = buildTasbihBodyPath(cx = cx, top = bodyTop, bottom = bodyBottom, halfTopW = w * 0.455f, halfMidW = w * 0.468f, halfBottomW = w * 0.255f)
                val bevelInsetPath = buildTasbihBodyPath(cx = cx, top = bodyTop + bodyH * 0.018f, bottom = bodyBottom - bodyH * 0.018f, halfTopW = w * 0.432f, halfMidW = w * 0.445f, halfBottomW = w * 0.236f)
                val blueShellPath = buildTasbihBodyPath(cx = cx, top = bodyTop + bodyH * 0.044f, bottom = bodyBottom - bodyH * 0.042f, halfTopW = w * 0.398f, halfMidW = w * 0.410f, halfBottomW = w * 0.212f)

                // Crisp rim drop shadow
                drawPath(
                    path = outerPath,
                    color = Color(0xAA000414),
                    style = Stroke(width = w * 0.035f, cap = StrokeCap.Round, join = StrokeJoin.Round)
                )

                // Thick chrome silver outer rail
                drawPath(
                    path = outerPath,
                    brush = Brush.linearGradient(
                        colors = listOf(
                            DigitalTasbihPalette.SilverHighlight,
                            DigitalTasbihPalette.SilverBright,
                            DigitalTasbihPalette.SilverDark,
                            DigitalTasbihPalette.SilverBright,
                            DigitalTasbihPalette.SilverShadow,
                            DigitalTasbihPalette.SilverHighlight
                        ),
                        start = Offset(w * 0.05f, bodyTop),
                        end = Offset(w * 0.95f, bodyBottom)
                    )
                )

                // Secondary specular chrome band for machined-metal curvature
                drawPath(
                    path = outerPath,
                    brush = Brush.sweepGradient(
                        colors = listOf(
                            Color(0x88FFFFFF),
                            Color(0x220A1E44),
                            Color(0x99EBF3FF),
                            Color(0x440D1B30),
                            Color(0xAAFFFFFF),
                            Color(0x33162848),
                            Color(0x88FFFFFF)
                        ),
                        center = Offset(cx, bodyTop + bodyH * 0.45f)
                    ),
                    style = Stroke(width = w * 0.022f)
                )

                // Thin dark inner seam separating silver rail and glossy blue face
                drawPath(
                    path = bevelInsetPath,
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFF06163A), Color(0xFF01081C), Color(0xFF1A386A)),
                        startY = bodyTop,
                        endY = bodyBottom
                    )
                )

                // Inner electric-blue anodized highlight rim
                drawPath(
                    path = blueShellPath,
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF7EC9FF),
                            DigitalTasbihPalette.CobaltHighlight,
                            Color(0xFF0A4FD9),
                            Color(0xFF002475),
                            Color(0xFF4CAEFF)
                        ),
                        startY = bodyTop,
                        endY = bodyBottom
                    ),
                    style = Stroke(width = w * 0.022f)
                )

                // Glossy metallic cobalt-sapphire blue main shell body
                drawPath(
                    path = blueShellPath,
                    brush = Brush.radialGradient(
                        colors = listOf(
                            DigitalTasbihPalette.CobaltHighlight,
                            DigitalTasbihPalette.CobaltBright,
                            DigitalTasbihPalette.CobaltMid,
                            DigitalTasbihPalette.CobaltDeep,
                            DigitalTasbihPalette.CobaltAbyss
                        ),
                        center = Offset(cx - w * 0.08f, bodyTop + bodyH * 0.36f),
                        radius = w * 0.62f
                    )
                )

                // Sculpted glossy reflections clipped strictly inside the cobalt shell
                clipPath(blueShellPath) {
                    // Left curved liquid-gloss specular highlight ribbon
                    val leftGloss = Path().apply {
                        moveTo(w * 0.14f, bodyTop + bodyH * 0.18f)
                        cubicTo(w * 0.08f, bodyTop + bodyH * 0.45f, w * 0.16f, bodyTop + bodyH * 0.72f, w * 0.36f, bodyBottom - bodyH * 0.04f)
                        cubicTo(w * 0.24f, bodyTop + bodyH * 0.64f, w * 0.20f, bodyTop + bodyH * 0.44f, w * 0.25f, bodyTop + bodyH * 0.20f)
                        close()
                    }
                    drawPath(
                        path = leftGloss,
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0x00FFFFFF), Color(0x667CD4FF), Color(0x284DA4FF), Color.Transparent),
                            startY = bodyTop + bodyH * 0.16f,
                            endY = bodyBottom
                        )
                    )

                    // Right sleek metallic rim reflection
                    val rightGloss = Path().apply {
                        moveTo(w * 0.85f, bodyTop + bodyH * 0.15f)
                        cubicTo(w * 0.92f, bodyTop + bodyH * 0.46f, w * 0.84f, bodyTop + bodyH * 0.72f, w * 0.66f, bodyBottom - bodyH * 0.05f)
                        cubicTo(w * 0.78f, bodyTop + bodyH * 0.64f, w * 0.83f, bodyTop + bodyH * 0.44f, w * 0.78f, bodyTop + bodyH * 0.17f)
                        close()
                    }
                    drawPath(
                        path = rightGloss,
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0x00FFFFFF), Color(0x4560C4FF), Color(0x201E7BFF), Color.Transparent),
                            startY = bodyTop + bodyH * 0.14f,
                            endY = bodyBottom
                        )
                    )

                    // Top crown soft specular dome glare
                    drawOval(
                        brush = Brush.radialGradient(
                            colors = listOf(Color(0x99A5DCFF), Color(0x223E9CFF), Color.Transparent),
                            center = Offset(cx, bodyTop + bodyH * 0.06f),
                            radius = w * 0.36f
                        ),
                        topLeft = Offset(cx - w * 0.34f, bodyTop - bodyH * 0.02f),
                        size = Size(w * 0.68f, bodyH * 0.18f)
                    )
                }

                // 5. Recessed Light Green 4-Digit 7-Segment LCD Display
                val lcdW = w * 0.65f
                val lcdH = bodyH * 0.255f
                val lcdLeft = cx - lcdW * 0.5f
                val lcdTop = bodyTop + bodyH * 0.165f
                drawRecessedLcdDisplay(
                    left = lcdLeft,
                    top = lcdTop,
                    width = lcdW,
                    height = lcdH,
                    digits = lcdText,
                    flashStrength = roundFlash.value
                )

                // 6. Subtle electric-blue ring aura behind main button + brushed silver COUNT button
                drawBrushedSilverButton(
                    center = Offset(countCenterX, countCenterY),
                    outerRadius = countOuterR,
                    pressDepth = effectiveCountPress,
                    isMainButton = true
                )

                // 7. Small brushed silver RESET button on upper-right
                drawBrushedSilverButton(
                    center = Offset(resetCenterX, resetCenterY),
                    outerRadius = resetOuterR,
                    pressDepth = effectiveResetPress,
                    isMainButton = false
                )

                // 8. Crisp "RESET" label directly beneath the small reset button
                val labelFontSizeSp = (w / density.density * 0.044f).coerceIn(8.5f, 12.5f).sp
                val labelLayout = textMeasurer.measure(
                    text = "RESET",
                    style = TextStyle(
                        color = DigitalTasbihPalette.TextPrimary,
                        fontSize = labelFontSizeSp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.6.sp
                    )
                )
                drawText(
                    textLayoutResult = labelLayout,
                    topLeft = Offset(
                        x = resetCenterX - labelLayout.size.width / 2f,
                        y = resetCenterY + resetOuterR + h * 0.012f
                    )
                )
            }

            // Accessible interactive hit target for MAIN COUNT button
            val countHitSize = with(density) { (countOuterR * 2.15f).toDp() }.coerceAtLeast(48.dp)
            Box(
                modifier = Modifier
                    .offset {
                        IntOffset(
                            x = (countCenterX - with(density) { countHitSize.toPx() } / 2f).roundToInt(),
                            y = (countCenterY - with(density) { countHitSize.toPx() } / 2f).roundToInt()
                        )
                    }
                    .size(countHitSize)
                    .clip(CircleShape)
                    .testTag("digital_tasbih_count_button")
                    .semantics {
                        role = Role.Button
                        contentDescription = countA11y
                        stateDescription = "$lcdText|$completedRounds"
                    }
                    .clickable(
                        interactionSource = countInteraction,
                        indication = null,
                        onClick = {
                            if (latestSound) {
                                view.playSoundEffect(SoundEffectConstants.CLICK)
                            }
                            triggerTasbihVibration(context = context, isRoundComplete = (count + 1) >= 33)
                            scope.launch {
                                countPulse.snapTo(1f)
                                countPulse.animateTo(
                                    targetValue = 0f,
                                    animationSpec = spring(
                                        dampingRatio = Spring.DampingRatioMediumBouncy,
                                        stiffness = Spring.StiffnessMedium
                                    )
                                )
                            }
                            latestOnCount()
                        }
                    )
            )

            // Accessible interactive hit target (>= 48.dp!) centered cleanly over small RESET button
            val resetHitSize = with(density) { (resetOuterR * 2.2f).toDp() }.coerceAtLeast(48.dp)
            Box(
                modifier = Modifier
                    .offset {
                        IntOffset(
                            x = (resetCenterX - with(density) { resetHitSize.toPx() } / 2f).roundToInt(),
                            y = (resetCenterY - with(density) { resetHitSize.toPx() } / 2f).roundToInt()
                        )
                    }
                    .minimumInteractiveComponentSize()
                    .size(resetHitSize)
                    .clip(CircleShape)
                    .testTag("digital_tasbih_reset_button")
                    .semantics {
                        role = Role.Button
                        contentDescription = resetA11y
                    }
                    .clickable(
                        interactionSource = resetInteraction,
                        indication = null,
                        onClick = {
                            if (latestSound) {
                                view.playSoundEffect(SoundEffectConstants.CLICK)
                            }
                            triggerTasbihVibration(context = context, isRoundComplete = false)
                            scope.launch {
                                resetPulse.snapTo(1f)
                                resetPulse.animateTo(
                                    targetValue = 0f,
                                    animationSpec = spring(
                                        dampingRatio = Spring.DampingRatioMediumBouncy,
                                        stiffness = Spring.StiffnessMedium
                                    )
                                )
                            }
                            latestOnReset()
                        }
                    )
            )
        }
    }
}

private fun buildTasbihBodyPath(
    cx: Float,
    top: Float,
    bottom: Float,
    halfTopW: Float,
    halfMidW: Float,
    halfBottomW: Float
): Path {
    val h = bottom - top
    return Path().apply {
        moveTo(cx, top)
        // Top-right crown rounding smoothly out to shoulder
        cubicTo(
            cx + halfTopW * 0.78f, top,
            cx + halfMidW * 1.03f, top + h * 0.14f,
            cx + halfMidW, top + h * 0.36f
        )
        // Right side tapering gracefully down toward narrow rounded chin
        cubicTo(
            cx + halfMidW * 0.96f, top + h * 0.64f,
            cx + halfBottomW * 1.24f, top + h * 0.95f,
            cx + halfBottomW * 0.48f, bottom - h * 0.015f
        )
        // Smooth rounded bottom saddle for chrome strap lug
        cubicTo(
            cx + halfBottomW * 0.22f, bottom,
            cx - halfBottomW * 0.22f, bottom,
            cx - halfBottomW * 0.48f, bottom - h * 0.015f
        )
        // Left side rising smoothly up
        cubicTo(
            cx - halfBottomW * 1.24f, top + h * 0.95f,
            cx - halfMidW * 0.96f, top + h * 0.64f,
            cx - halfMidW, top + h * 0.36f
        )
        // Top-left shoulder rounding back into crown
        cubicTo(
            cx - halfMidW * 1.03f, top + h * 0.14f,
            cx - halfTopW * 0.78f, top,
            cx, top
        )
        close()
    }
}

private fun DrawScope.drawRecessedLcdDisplay(
    left: Float,
    top: Float,
    width: Float,
    height: Float,
    digits: String,
    flashStrength: Float
) {
    val outerCorner = CornerRadius(height * 0.24f, height * 0.24f)
    val screenInset = height * 0.11f
    val screenCorner = CornerRadius(height * 0.16f, height * 0.16f)

    // Subtle metallic highlight lip around outer bezel recess
    drawRoundRect(
        brush = Brush.verticalGradient(
            colors = listOf(Color(0x881E52A8), Color(0xFF9AC8FF), Color(0x66061A42)),
            startY = top - height * 0.04f,
            endY = top + height + height * 0.05f
        ),
        topLeft = Offset(left - height * 0.03f, top - height * 0.03f),
        size = Size(width + height * 0.06f, height + height * 0.06f),
        cornerRadius = CornerRadius(height * 0.27f, height * 0.27f)
    )

    // Dark recessed plastic LCD frame
    drawRoundRect(
        color = DigitalTasbihPalette.LcdBezelDark,
        topLeft = Offset(left, top),
        size = Size(width, height),
        cornerRadius = outerCorner
    )

    // Olive-green reflective backlit LCD panel
    val sLeft = left + screenInset
    val sTop = top + screenInset
    val sW = width - screenInset * 2f
    val sH = height - screenInset * 2f
    val lcdTopColor = if (flashStrength > 0f) {
        androidx.compose.ui.graphics.lerp(DigitalTasbihPalette.LcdTop, Color(0xFFE6FFCC), flashStrength * 0.75f)
    } else {
        DigitalTasbihPalette.LcdTop
    }
    val lcdMidColor = if (flashStrength > 0f) {
        androidx.compose.ui.graphics.lerp(DigitalTasbihPalette.LcdMid, Color(0xFFCFFAB0), flashStrength * 0.7f)
    } else {
        DigitalTasbihPalette.LcdMid
    }

    drawRoundRect(
        brush = Brush.linearGradient(
            colors = listOf(lcdTopColor, lcdMidColor, DigitalTasbihPalette.LcdBottom),
            start = Offset(sLeft, sTop),
            end = Offset(sLeft + sW, sTop + sH)
        ),
        topLeft = Offset(sLeft, sTop),
        size = Size(sW, sH),
        cornerRadius = screenCorner
    )

    // Realistic inset shadow along the top & left LCD bezel walls
    val lcdClip = Path().apply {
        addRoundRect(androidx.compose.ui.geometry.RoundRect(sLeft, sTop, sLeft + sW, sTop + sH, screenCorner))
    }
    clipPath(lcdClip) {
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(Color(0x55121D0B), Color.Transparent),
                startY = sTop,
                endY = sTop + sH * 0.28f
            ),
            topLeft = Offset(sLeft, sTop),
            size = Size(sW, sH * 0.28f)
        )
        drawRect(
            brush = Brush.horizontalGradient(
                colors = listOf(Color(0x40121D0B), Color.Transparent),
                startX = sLeft,
                endX = sLeft + sW * 0.14f
            ),
            topLeft = Offset(sLeft, sTop),
            size = Size(sW * 0.14f, sH)
        )

        // Draw 4 razor-sharp classic tilted 7-segment LCD digits with faint ghost 8888 segments
        val padX = sW * 0.085f
        val availW = sW - padX * 2f
        val digitGap = availW * 0.055f
        val digitW = (availW - digitGap * 3f) / 4f
        val digitH = sH * 0.72f
        val digitTop = sTop + (sH - digitH) * 0.50f
        val safeDigits = digits.takeLast(4).padStart(4, '0')

        for (i in 0 until 4) {
            val dLeft = sLeft + padX + i * (digitW + digitGap)
            drawSevenSegmentDigit(
                ch = safeDigits[i],
                left = dLeft,
                top = digitTop,
                width = digitW,
                height = digitH,
                onColor = DigitalTasbihPalette.LcdDigitOn,
                offColor = DigitalTasbihPalette.LcdDigitGhost
            )
        }

        // Subtle diagonal glass glare across the upper LCD surface
        val glare = Path().apply {
            moveTo(sLeft, sTop)
            lineTo(sLeft + sW * 0.56f, sTop)
            lineTo(sLeft + sW * 0.30f, sTop + sH)
            lineTo(sLeft, sTop + sH)
            close()
        }
        drawPath(
            path = glare,
            brush = Brush.linearGradient(
                colors = listOf(Color(0x36FFFFFF), Color(0x0DFFFFFF), Color.Transparent),
                start = Offset(sLeft, sTop),
                end = Offset(sLeft + sW * 0.45f, sTop + sH * 0.8f)
            )
        )
    }
}

private val sevenSegmentMask = mapOf(
    '0' to intArrayOf(1, 1, 1, 1, 1, 1, 0),
    '1' to intArrayOf(0, 1, 1, 0, 0, 0, 0),
    '2' to intArrayOf(1, 1, 0, 1, 1, 0, 1),
    '3' to intArrayOf(1, 1, 1, 1, 0, 0, 1),
    '4' to intArrayOf(0, 1, 1, 0, 0, 1, 1),
    '5' to intArrayOf(1, 0, 1, 1, 0, 1, 1),
    '6' to intArrayOf(1, 0, 1, 1, 1, 1, 1),
    '7' to intArrayOf(1, 1, 1, 0, 0, 0, 0),
    '8' to intArrayOf(1, 1, 1, 1, 1, 1, 1),
    '9' to intArrayOf(1, 1, 1, 1, 0, 1, 1)
)

/**
 * Draws a crisp mitered-corner 7-segment LCD digit with authentic slight rightward LCD italic slant.
 */
private fun DrawScope.drawSevenSegmentDigit(
    ch: Char,
    left: Float,
    top: Float,
    width: Float,
    height: Float,
    onColor: Color,
    offColor: Color
) {
    val mask = sevenSegmentMask[ch] ?: sevenSegmentMask.getValue('0')
    val slant = width * 0.085f
    val t = width * 0.21f
    val gap = t * 0.14f

    fun pt(nx: Float, ny: Float): Offset {
        // nx in [0..1], ny in [0..1], slanted gently right at top like physical LCD digits
        val sx = left + nx * (width - slant) + (1f - ny) * slant
        val sy = top + ny * height
        return Offset(sx, sy)
    }

    val halfT = t * 0.5f
    val ty = halfT / height
    val tx = halfT / width
    val gy = gap / height
    val gx = gap / width

    val segPaths = arrayOf(
        // A: top horizontal
        polygonPath(listOf(pt(tx + gx, 0f), pt(1f - tx - gx, 0f), pt(1f - tx - gx - 0.04f, ty * 1.9f), pt(tx + gx + 0.04f, ty * 1.9f))),
        // B: top-right vertical
        polygonPath(listOf(pt(1f, ty + gy), pt(1f, 0.5f - gy), pt(1f - tx * 1.9f, 0.5f - ty * 0.7f - gy), pt(1f - tx * 1.9f, ty * 1.8f + gy))),
        // C: bottom-right vertical
        polygonPath(listOf(pt(1f, 0.5f + gy), pt(1f, 1f - ty - gy), pt(1f - tx * 1.9f, 1f - ty * 1.8f - gy), pt(1f - tx * 1.9f, 0.5f + ty * 0.7f + gy))),
        // D: bottom horizontal
        polygonPath(listOf(pt(tx + gx + 0.04f, 1f - ty * 1.9f), pt(1f - tx - gx - 0.04f, 1f - ty * 1.9f), pt(1f - tx - gx, 1f), pt(tx + gx, 1f))),
        // E: bottom-left vertical
        polygonPath(listOf(pt(0f, 0.5f + gy), pt(tx * 1.9f, 0.5f + ty * 0.7f + gy), pt(tx * 1.9f, 1f - ty * 1.8f - gy), pt(0f, 1f - ty - gy))),
        // F: top-left vertical
        polygonPath(listOf(pt(0f, ty + gy), pt(tx * 1.9f, ty * 1.8f + gy), pt(tx * 1.9f, 0.5f - ty * 0.7f - gy), pt(0f, 0.5f - gy))),
        // G: center horizontal hexagon
        polygonPath(
            listOf(
                pt(gx + tx * 0.35f, 0.5f),
                pt(tx * 1.8f + gx, 0.5f - ty * 0.9f),
                pt(1f - tx * 1.8f - gx, 0.5f - ty * 0.9f),
                pt(1f - gx - tx * 0.35f, 0.5f),
                pt(1f - tx * 1.8f - gx, 0.5f + ty * 0.9f),
                pt(tx * 1.8f + gx, 0.5f + ty * 0.9f)
            )
        )
    )

    for (i in 0..6) {
        drawPath(path = segPaths[i], color = if (mask[i] == 1) onColor else offColor)
    }
}

private fun polygonPath(pts: List<Offset>): Path = Path().apply {
    if (pts.isEmpty()) return@apply
    moveTo(pts[0].x, pts[0].y)
    for (i in 1 until pts.size) {
        lineTo(pts[i].x, pts[i].y)
    }
    close()
}

/**
 * Draws a radial-brushed stainless steel circular button sitting inside a recessed dark bevel collar,
 * animating physically inward on press (scaling down, shifting slightly down, darkening inner shadow).
 */
private fun DrawScope.drawBrushedSilverButton(
    center: Offset,
    outerRadius: Float,
    pressDepth: Float,
    isMainButton: Boolean
) {
    // 1. Subtle glowing cyan/blue halo ring around main button well
    if (isMainButton) {
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    DigitalTasbihPalette.ElectricBlue.copy(alpha = 0.25f + 0.30f * pressDepth),
                    DigitalTasbihPalette.ElectricBlue.copy(alpha = 0.08f + 0.14f * pressDepth),
                    Color.Transparent
                ),
                center = center,
                radius = outerRadius * 1.38f
            ),
            radius = outerRadius * 1.38f,
            center = center
        )
    }

    // 2. Crisp electric-blue anodized socket rim
    drawCircle(
        brush = Brush.verticalGradient(
            colors = listOf(
                Color(0xFF00215A),
                Color(0xFF6BC7FF),
                Color(0xFF072B7A)
            ),
            startY = center.y - outerRadius,
            endY = center.y + outerRadius
        ),
        radius = outerRadius * 1.07f,
        center = center
    )

    // 3. Dark recessed button socket well
    drawCircle(
        color = Color(0xFF060E20),
        radius = outerRadius * 0.99f,
        center = center
    )

    // 4. Moving physical brushed-steel cap (depresses cleanly into the socket on press!)
    val scale = 1f - 0.068f * pressDepth
    val capR = outerRadius * 0.87f * scale
    val capShiftY = outerRadius * 0.065f * pressDepth
    val capCenter = Offset(center.x, center.y + capShiftY)

    // Dynamic contact shadow cast by button inside the socket well
    drawCircle(
        color = Color.Black.copy(alpha = 0.62f - 0.22f * pressDepth),
        radius = capR * 1.04f,
        center = Offset(capCenter.x, capCenter.y + outerRadius * (0.055f * (1f - pressDepth * 0.7f)))
    )

    // Machined brushed-steel outer edge ring
    drawCircle(
        brush = Brush.linearGradient(
            colors = listOf(
                DigitalTasbihPalette.SilverHighlight,
                DigitalTasbihPalette.SilverDark,
                DigitalTasbihPalette.SilverBright
            ),
            start = Offset(capCenter.x - capR, capCenter.y - capR),
            end = Offset(capCenter.x + capR, capCenter.y + capR)
        ),
        radius = capR,
        center = capCenter
    )

    // Radial brushed stainless-steel anisotropic sheen (iconic conical metallic reflection!)
    val faceR = capR * 0.95f
    drawCircle(
        brush = Brush.sweepGradient(
            colors = listOf(
                Color(0xFFE9EEF5),
                Color(0xFF9EA9BC),
                Color(0xFFFDFEFF),
                Color(0xFFADB7C9),
                Color(0xFF7D889C),
                Color(0xFFDDE4EF),
                Color(0xFFFFFFFF),
                Color(0xFFA0ABBE),
                Color(0xFFE6ECF4),
                Color(0xFF8C97AB),
                Color(0xFFF5F8FC),
                Color(0xFF98A3B6),
                Color(0xFFE9EEF5)
            ),
            center = capCenter
        ),
        radius = faceR,
        center = capCenter
    )

    // Subtle concentric lathe micro-grooves for tactile brushed-metal realism
    val ringCount = if (isMainButton) 14 else 6
    for (i in 1..ringCount) {
        val rr = faceR * (i.toFloat() / (ringCount + 0.8f))
        drawCircle(
            color = if (i % 2 == 0) Color(0x16000A1F) else Color(0x18FFFFFF),
            radius = rr,
            center = capCenter,
            style = Stroke(width = 1.dp.toPx() * 0.55f)
        )
    }

    // Center lathe pinpoint dot
    drawCircle(
        color = Color(0x280E182B),
        radius = (faceR * 0.045f).coerceAtLeast(1.2f),
        center = capCenter
    )

    // Press-in darkening tint so tactile depression reads unmistakably even in bright light
    if (pressDepth > 0.01f) {
        drawCircle(
            color = Color(0xFF0A1D3D).copy(alpha = 0.22f * pressDepth),
            radius = faceR,
            center = capCenter
        )
    }

    // Crisp inner specular rim bevel
    drawCircle(
        brush = Brush.verticalGradient(
            colors = listOf(Color(0xCCFFFFFF), Color.Transparent, Color(0x5521304C)),
            startY = capCenter.y - faceR,
            endY = capCenter.y + faceR
        ),
        radius = faceR,
        center = capCenter,
        style = Stroke(width = (faceR * 0.04f).coerceAtLeast(1f))
    )
}

private fun DrawScope.drawChromeLugAndRing(
    cx: Float,
    bodyBottom: Float,
    w: Float,
    h: Float
) {
    val lugW = w * 0.22f
    val lugH = h * 0.048f
    val lugLeft = cx - lugW / 2f
    val lugTop = bodyBottom - h * 0.016f

    // Metallic chrome loop ring linked beneath the lug
    val ringW = w * 0.30f
    val ringH = h * 0.088f
    val ringStroke = w * 0.050f
    val ringCenterY = bodyBottom + h * 0.056f

    // Soft ring shadow
    drawOval(
        color = Color(0x88000514),
        topLeft = Offset(cx - ringW / 2f, ringCenterY - ringH / 2f + h * 0.008f),
        size = Size(ringW, ringH),
        style = Stroke(width = ringStroke * 1.1f)
    )

    // Outer chrome ring
    drawOval(
        brush = Brush.sweepGradient(
            colors = listOf(
                DigitalTasbihPalette.SilverDark,
                DigitalTasbihPalette.SilverHighlight,
                DigitalTasbihPalette.SilverMid,
                DigitalTasbihPalette.SilverShadow,
                DigitalTasbihPalette.SilverHighlight,
                DigitalTasbihPalette.SilverBright,
                DigitalTasbihPalette.SilverDark
            ),
            center = Offset(cx, ringCenterY)
        ),
        topLeft = Offset(cx - ringW / 2f, ringCenterY - ringH / 2f),
        size = Size(ringW, ringH),
        style = Stroke(width = ringStroke)
    )

    // Thin crisp specular reflection arc on top-left and bottom-right of chrome ring
    drawArc(
        color = Color(0xBBFFFFFF),
        startAngle = 150f,
        sweepAngle = 70f,
        useCenter = false,
        topLeft = Offset(cx - ringW / 2f, ringCenterY - ringH / 2f),
        size = Size(ringW, ringH),
        style = Stroke(width = ringStroke * 0.26f, cap = StrokeCap.Round)
    )

    // Mounting lug housing gripping the ring cleanly
    drawRoundRect(
        color = Color(0xFF0A1428),
        topLeft = Offset(lugLeft - w * 0.008f, lugTop),
        size = Size(lugW + w * 0.016f, lugH + h * 0.006f),
        cornerRadius = CornerRadius(lugH * 0.30f, lugH * 0.30f)
    )
    drawRoundRect(
        brush = Brush.verticalGradient(
            colors = listOf(
                Color(0xFF0F264E),
                DigitalTasbihPalette.SilverHighlight,
                DigitalTasbihPalette.SilverMid,
                DigitalTasbihPalette.SilverDark,
                DigitalTasbihPalette.SilverBright
            ),
            startY = lugTop,
            endY = lugTop + lugH
        ),
        topLeft = Offset(lugLeft, lugTop),
        size = Size(lugW, lugH),
        cornerRadius = CornerRadius(lugH * 0.28f, lugH * 0.28f)
    )
}

private fun DrawScope.drawWovenFingerStrap(
    w: Float,
    h: Float,
    ringCenterY: Float
) {
    val startX = w * 0.43f
    val startY = ringCenterY + h * 0.018f

    // Ground contact shadow beneath the woven nylon loop
    val shadowPath = Path().apply {
        moveTo(startX + w * 0.02f, startY + h * 0.04f)
        cubicTo(w * 0.56f, h * 0.99f, w * 0.94f, h * 0.97f, w * 0.92f, h * 0.87f)
        cubicTo(w * 0.86f, h * 0.80f, w * 0.65f, h * 0.77f, startX + w * 0.14f, startY + h * 0.03f)
        close()
    }
    drawPath(path = shadowPath, color = Color(0x99000412))

    // Back inner fold of the nylon strap loop
    val backBand = Path().apply {
        moveTo(startX + w * 0.03f, startY)
        lineTo(startX + w * 0.22f, startY - h * 0.01f)
        cubicTo(w * 0.75f, h * 0.78f, w * 0.94f, h * 0.82f, w * 0.90f, h * 0.89f)
        cubicTo(w * 0.86f, h * 0.92f, w * 0.72f, h * 0.90f, w * 0.56f, h * 0.86f)
        close()
    }
    drawPath(
        path = backBand,
        brush = Brush.linearGradient(
            colors = listOf(Color(0xFF14181F), Color(0xFF0A0D12), Color(0xFF1C212A)),
            start = Offset(startX, startY),
            end = Offset(w * 0.90f, h * 0.88f)
        )
    )

    // Front textured woven nylon strap looping forward & curling gracefully rightward
    val frontBand = Path().apply {
        moveTo(startX - w * 0.01f, startY)
        lineTo(startX + w * 0.22f, startY - h * 0.01f)
        cubicTo(w * 0.69f, h * 0.79f, w * 0.81f, h * 0.84f, w * 0.90f, h * 0.86f)
        cubicTo(w * 0.94f, h * 0.88f, w * 0.92f, h * 0.94f, w * 0.83f, h * 0.955f)
        cubicTo(w * 0.68f, h * 0.965f, w * 0.52f, h * 0.90f, startX - w * 0.01f, startY + h * 0.03f)
        close()
    }

    drawPath(
        path = frontBand,
        brush = Brush.linearGradient(
            colors = listOf(Color(0xFF282E38), Color(0xFF151920), Color(0xFF333B48), Color(0xFF12151C)),
            start = Offset(startX, startY),
            end = Offset(w * 0.88f, h * 0.95f)
        )
    )

    // Woven nylon herringbone crosshatch ribs clipped inside the strap
    clipPath(frontBand) {
        val spacing = (w * 0.030f).coerceAtLeast(5f)
        var offset = -h * 0.25f
        while (offset < w * 1.15f) {
            drawLine(
                color = Color(0x526A7588),
                start = Offset(startX + offset, startY - h * 0.04f),
                end = Offset(startX + offset + w * 0.26f, h * 0.99f),
                strokeWidth = spacing * 0.30f
            )
            drawLine(
                color = Color(0x5805070B),
                start = Offset(startX + offset + w * 0.16f, startY - h * 0.04f),
                end = Offset(startX + offset - w * 0.12f, h * 0.99f),
                strokeWidth = spacing * 0.26f
            )
            offset += spacing
        }

        // Subtle curved top sheen along the strap arch
        drawPath(
            path = frontBand,
            brush = Brush.radialGradient(
                colors = listOf(Color(0x458BA4CC), Color.Transparent),
                center = Offset(w * 0.62f, h * 0.82f),
                radius = w * 0.30f
            )
        )
    }

    // Dark inner fold cutout shadow inside the strap loop opening
    val innerHole = Path().apply {
        moveTo(w * 0.56f, h * 0.81f)
        cubicTo(w * 0.66f, h * 0.82f, w * 0.80f, h * 0.86f, w * 0.83f, h * 0.895f)
        cubicTo(w * 0.77f, h * 0.92f, w * 0.64f, h * 0.89f, w * 0.56f, h * 0.81f)
        close()
    }
    drawPath(path = innerHole, color = Color(0xE005070C))

    // Crisp dark stitched edge along the outer strap silhouette
    drawPath(
        path = frontBand,
        color = Color(0xFF0A0D12),
        style = Stroke(width = (w * 0.008f).coerceAtLeast(1.2f))
    )

    // Subtle rotation indicator line where the strap wraps over the bottom of the chrome ring
    rotate(degrees = -4f, pivot = Offset(startX + w * 0.10f, startY)) {
        drawLine(
            color = Color(0x886C778B),
            start = Offset(startX, startY + h * 0.005f),
            end = Offset(startX + w * 0.21f, startY + h * 0.005f),
            strokeWidth = (w * 0.012f).coerceAtLeast(1.5f),
            cap = StrokeCap.Round
        )
    }
}
