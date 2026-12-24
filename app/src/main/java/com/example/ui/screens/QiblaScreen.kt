package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CompassCalibration
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.QiblaCalculator
import com.example.sensor.QiblaSensorManager
import com.example.ui.IslamicViewModel
import com.example.ui.theme.SanctuaryBackdrop
import com.example.ui.theme.SanctuaryPalette
import com.example.ui.translation.IslamicTranslations

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QiblaScreen(
    viewModel: IslamicViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val appLang by viewModel.appLanguage.collectAsState()
    val lat by viewModel.latitude.collectAsState()
    val lng by viewModel.longitude.collectAsState()
    val locationName by viewModel.locationName.collectAsState()

    val qiblaBearing = remember(lat, lng) {
        QiblaCalculator.calculateQiblaDirection(lat, lng).toFloat()
    }

    val sensorManager = remember { QiblaSensorManager(context) }
    val azimuth by sensorManager.azimuth.collectAsState()
    val pitch by sensorManager.pitch.collectAsState()
    val roll by sensorManager.roll.collectAsState()
    val magneticField by sensorManager.magneticField.collectAsState()

    DisposableEffect(Unit) {
        sensorManager.start()
        onDispose {
            sensorManager.stop()
        }
    }

    val meccaAngle = (qiblaBearing - azimuth + 360) % 360
    val animatedAngle by animateFloatAsState(targetValue = meccaAngle, label = "qibla_needle_angle")

    val isAligned = remember(azimuth, qiblaBearing) {
        val diff = Math.abs(azimuth - qiblaBearing)
        diff <= 4f || diff >= 356f
    }

    val maxTilt = remember(pitch, roll) { Math.max(Math.abs(pitch), Math.abs(roll)) }
    val isTilted = maxTilt >= 10f
    val isDisturbed = magneticField < 25f || magneticField > 75f

    Scaffold(
        containerColor = SanctuaryPalette.DeepNight,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = IslamicTranslations.get("qibla", appLang),
                        fontWeight = FontWeight.Bold,
                        fontSize = 19.sp
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("qibla_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SanctuaryPalette.DeepNight,
                    titleContentColor = SanctuaryPalette.GoldBright,
                    navigationIconContentColor = SanctuaryPalette.GoldBright
                )
            )
        }
    ) { padding ->
        SanctuaryBackdrop(modifier = modifier.padding(padding)) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Location & Qibla angle card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = SanctuaryPalette.Surface,
                    border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = when (appLang) {
                                "am" -> "የካዕባ አቅጣጫ መለኪያ"
                                "ar" -> "محدد اتجاه الكعبة"
                                else -> "Kaaba Direction"
                            },
                            style = MaterialTheme.typography.titleMedium,
                            color = SanctuaryPalette.TextPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "$locationName (${String.format("%.4f", lat)}, ${String.format("%.4f", lng)})",
                            style = MaterialTheme.typography.bodySmall,
                            color = SanctuaryPalette.TextSecondary,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = SanctuaryPalette.GoldSubtleBg,
                            border = BorderStroke(1.dp, SanctuaryPalette.GoldBorderStrong)
                        ) {
                            Text(
                                text = when (appLang) {
                                    "am" -> "የቂብላ ማዕዘን: ${String.format("%.1f", qiblaBearing)}°"
                                    "ar" -> "زاوية القبلة: ${String.format("%.1f", qiblaBearing)}°"
                                    else -> "Qibla Angle: ${String.format("%.1f", qiblaBearing)}° from North"
                                },
                                fontSize = 13.sp,
                                color = SanctuaryPalette.GoldBright,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                            )
                        }
                    }
                }

                // Compass Dial with Luminous Halo
                Box(
                    modifier = Modifier.size(300.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Ambient outer halo
                    Box(
                        modifier = Modifier
                            .size(300.dp)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(
                                        (if (isAligned) SanctuaryPalette.Success else SanctuaryPalette.Gold).copy(alpha = 0.24f),
                                        Color.Transparent
                                    )
                                ),
                                shape = CircleShape
                            )
                    )

                    Box(
                        modifier = Modifier
                            .size(276.dp)
                            .clip(CircleShape)
                            .background(
                                brush = Brush.radialGradient(
                                    colors = listOf(SanctuaryPalette.SurfaceActive, SanctuaryPalette.DeepNight)
                                )
                            )
                            .border(
                                width = 3.5.dp,
                                color = if (isAligned) SanctuaryPalette.Success else SanctuaryPalette.Gold,
                                shape = CircleShape
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        // 1. Rotating Dial
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .rotate(-azimuth)
                        ) {
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                val center = Offset(size.width / 2f, size.height / 2f)
                                val r = size.width / 2f - 16f

                                for (angle in 0 until 360 step 5) {
                                    val angleRad = Math.toRadians((angle - 90).toDouble())
                                    val isMajor = angle % 30 == 0
                                    val tickLength = if (isMajor) 14f else 6f
                                    val strokeWidth = if (isMajor) 2.5f else 1f
                                    val color = if (isMajor) SanctuaryPalette.GoldBright else SanctuaryPalette.Gold.copy(alpha = 0.45f)

                                    val start = Offset(
                                        center.x + r * Math.cos(angleRad).toFloat(),
                                        center.y + r * Math.sin(angleRad).toFloat()
                                    )
                                    val end = Offset(
                                        center.x + (r - tickLength) * Math.cos(angleRad).toFloat(),
                                        center.y + (r - tickLength) * Math.sin(angleRad).toFloat()
                                    )
                                    drawLine(color = color, start = start, end = end, strokeWidth = strokeWidth)
                                }
                            }

                            Text(
                                text = "N",
                                color = Color(0xFFFF7A70),
                                fontWeight = FontWeight.Black,
                                fontSize = 17.sp,
                                modifier = Modifier
                                    .align(Alignment.TopCenter)
                                    .padding(top = 20.dp)
                            )
                            Text(
                                text = "S",
                                color = SanctuaryPalette.GoldSoft,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .padding(bottom = 20.dp)
                            )
                            Text(
                                text = "W",
                                color = SanctuaryPalette.GoldSoft,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                modifier = Modifier
                                    .align(Alignment.CenterStart)
                                    .padding(start = 20.dp)
                            )
                            Text(
                                text = "E",
                                color = SanctuaryPalette.GoldSoft,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                modifier = Modifier
                                    .align(Alignment.CenterEnd)
                                    .padding(end = 20.dp)
                            )

                            Text(
                                text = "NE",
                                color = SanctuaryPalette.Gold.copy(alpha = 0.7f),
                                fontWeight = FontWeight.Medium,
                                fontSize = 10.sp,
                                modifier = Modifier
                                    .align(Alignment.TopEnd)
                                    .padding(top = 42.dp, end = 42.dp)
                            )
                            Text(
                                text = "NW",
                                color = SanctuaryPalette.Gold.copy(alpha = 0.7f),
                                fontWeight = FontWeight.Medium,
                                fontSize = 10.sp,
                                modifier = Modifier
                                    .align(Alignment.TopStart)
                                    .padding(top = 42.dp, start = 42.dp)
                            )
                            Text(
                                text = "SE",
                                color = SanctuaryPalette.Gold.copy(alpha = 0.7f),
                                fontWeight = FontWeight.Medium,
                                fontSize = 10.sp,
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(bottom = 42.dp, end = 42.dp)
                            )
                            Text(
                                text = "SW",
                                color = SanctuaryPalette.Gold.copy(alpha = 0.7f),
                                fontWeight = FontWeight.Medium,
                                fontSize = 10.sp,
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(bottom = 42.dp, start = 42.dp)
                            )
                        }

                        // 2. Rotating Needle
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .rotate(animatedAngle),
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(modifier = Modifier.fillMaxSize()) {
                                val cx = size.width / 2f
                                val cy = size.height / 2f
                                val r = size.width / 2f - 40f

                                val leftNeedlePath = Path().apply {
                                    moveTo(cx, cy - r)
                                    lineTo(cx - 12f, cy)
                                    lineTo(cx, cy + 24f)
                                    close()
                                }
                                val rightNeedlePath = Path().apply {
                                    moveTo(cx, cy - r)
                                    lineTo(cx + 12f, cy)
                                    lineTo(cx, cy + 24f)
                                    close()
                                }

                                val leftColor = if (isAligned) SanctuaryPalette.Success else SanctuaryPalette.GoldBright
                                val rightColor = if (isAligned) Color(0xFF16A34A) else SanctuaryPalette.GoldMuted

                                drawPath(path = leftNeedlePath, color = leftColor)
                                drawPath(path = rightNeedlePath, color = rightColor)

                                drawCircle(
                                    color = if (isAligned) Color.White else SanctuaryPalette.GoldSoft,
                                    radius = 5f,
                                    center = Offset(cx, cy - r + 8f)
                                )
                                drawCircle(
                                    color = if (isAligned) SanctuaryPalette.Success else SanctuaryPalette.GoldBright,
                                    radius = 8f,
                                    center = Offset(cx, cy - r - 12f)
                                )
                            }
                        }

                        // 3. Static Central Isometric Kaaba
                        Box(
                            modifier = Modifier.size(96.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            IsometricKaaba(modifier = Modifier.fillMaxSize())
                        }
                    }
                }

                // Real-time Telemetry Data Cards Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    TelemetryCard(
                        title = when (appLang) {
                            "am" -> "አቅጣጫ"
                            "ar" -> "الاتجاه"
                            else -> "Heading"
                        },
                        value = "${azimuth.toInt()}° ${getDirectionAbbreviation(azimuth)}",
                        subtitle = when (appLang) {
                            "am" -> getDirectionAmharic(azimuth)
                            "ar" -> getDirectionArabic(azimuth)
                            else -> getDirectionFull(azimuth)
                        },
                        valueColor = SanctuaryPalette.GoldBright,
                        modifier = Modifier.weight(1f)
                    )

                    val magStatus = if (isDisturbed) {
                        when (appLang) {
                            "am" -> "መስተጓጎል"
                            "ar" -> "تشويش"
                            else -> "Interference"
                        }
                    } else {
                        when (appLang) {
                            "am" -> "ጥሩ"
                            "ar" -> "جيد"
                            else -> "Healthy"
                        }
                    }
                    TelemetryCard(
                        title = when (appLang) {
                            "am" -> "መግነጢስ"
                            "ar" -> "المجال"
                            else -> "Field"
                        },
                        value = "${magneticField.toInt()} μT",
                        subtitle = magStatus,
                        valueColor = if (isDisturbed) SanctuaryPalette.Danger else SanctuaryPalette.Success,
                        modifier = Modifier.weight(1f)
                    )

                    val tiltStatus = when {
                        maxTilt < 5f -> when (appLang) {
                            "am" -> "ትክክለኛ"
                            "ar" -> "مستوي"
                            else -> "Level"
                        }
                        maxTilt < 15f -> when (appLang) {
                            "am" -> "ዘንበል ያለ"
                            "ar" -> "مائل قليلاً"
                            else -> "Slight"
                        }
                        else -> when (appLang) {
                            "am" -> "ያልተስተካከለ"
                            "ar" -> "مائل كثيراً"
                            else -> "Tilted"
                        }
                    }
                    TelemetryCard(
                        title = when (appLang) {
                            "am" -> "መደላደል"
                            "ar" -> "الميل"
                            else -> "Tilt"
                        },
                        value = "${String.format("%.1f", maxTilt)}°",
                        subtitle = tiltStatus,
                        valueColor = if (isTilted) SanctuaryPalette.Warning else SanctuaryPalette.Success,
                        modifier = Modifier.weight(1f)
                    )
                }

                // Calibration / Alignment Feedback Banner
                val bannerBg = when {
                    isTilted -> SanctuaryPalette.WarningBg
                    isAligned -> SanctuaryPalette.SuccessBg
                    else -> SanctuaryPalette.GoldSubtleBg
                }
                val bannerAccent = when {
                    isTilted -> SanctuaryPalette.Warning
                    isAligned -> SanctuaryPalette.Success
                    else -> SanctuaryPalette.GoldBright
                }
                val bannerText = when {
                    isTilted -> when (appLang) {
                        "am" -> "ስልክዎን እባክዎ ጠፍጣፋ (እኩል) አድርገው ይያዙ።"
                        "ar" -> "يرجى إمساك الهاتف بشكل مستوٍ للحصول على أدق اتجاه."
                        else -> "Please hold your device flat for accurate Qibla direction."
                    }
                    isAligned -> when (appLang) {
                        "am" -> "ትክክለኛ ቂብላ አቅጣጫ ላይ ነዎት!"
                        "ar" -> "أنت الآن باتجاه الكعبة المشرفة مباشرة!"
                        else -> "You are aligned directly with the Kaaba!"
                    }
                    else -> IslamicTranslations.get("qibla_inst", appLang)
                }

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = bannerBg,
                    border = BorderStroke(1.dp, bannerAccent.copy(alpha = 0.45f))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(bannerAccent.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.CompassCalibration,
                                contentDescription = "Calibration Status",
                                tint = bannerAccent,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = bannerText,
                            color = SanctuaryPalette.TextPrimary,
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            lineHeight = 19.sp,
                            textAlign = TextAlign.Start,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
fun IsometricKaaba(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f

        val w = 28f
        val h = 34f
        val skew = 9f

        val ct = Offset(cx, cy - h / 2f - skew)
        val tl = Offset(cx - w, cy - h / 2f)
        val tr = Offset(cx + w, cy - h / 2f)
        val tf = Offset(cx, cy - h / 2f + skew)

        val bl = Offset(cx - w, cy + h / 2f)
        val br = Offset(cx + w, cy + h / 2f)
        val bf = Offset(cx, cy + h / 2f + skew)

        val roofPath = Path().apply {
            moveTo(ct.x, ct.y)
            lineTo(tl.x, tl.y)
            lineTo(tf.x, tf.y)
            lineTo(tr.x, tr.y)
            close()
        }
        drawPath(roofPath, color = Color(0xFF2B2B2B))

        val leftFacePath = Path().apply {
            moveTo(tl.x, tl.y)
            lineTo(tf.x, tf.y)
            lineTo(bf.x, bf.y)
            lineTo(bl.x, bl.y)
            close()
        }
        drawPath(leftFacePath, color = Color(0xFF181818))

        val rightFacePath = Path().apply {
            moveTo(tf.x, tf.y)
            lineTo(tr.x, tr.y)
            lineTo(br.x, br.y)
            lineTo(bf.x, bf.y)
            close()
        }
        drawPath(rightFacePath, color = Color(0xFF101010))

        val bandStart = 0.12f
        val bandEnd = 0.26f

        val lTopL = Offset(tl.x, tl.y + h * bandStart)
        val lBotL = Offset(tl.x, tl.y + h * bandEnd)
        val lTopR = Offset(tf.x, tf.y + h * bandStart)
        val lBotR = Offset(tf.x, tf.y + h * bandEnd)

        val leftBandPath = Path().apply {
            moveTo(lTopL.x, lTopL.y)
            lineTo(lTopR.x, lTopR.y)
            lineTo(lBotR.x, lBotR.y)
            lineTo(lBotL.x, lBotL.y)
            close()
        }
        drawPath(leftBandPath, color = SanctuaryPalette.Gold)

        val rTopL = Offset(tf.x, tf.y + h * bandStart)
        val rBotL = Offset(tf.x, tf.y + h * bandEnd)
        val rTopR = Offset(tr.x, tr.y + h * bandStart)
        val rBotR = Offset(tr.x, tr.y + h * bandEnd)

        val rightBandPath = Path().apply {
            moveTo(rTopL.x, rTopL.y)
            lineTo(rTopR.x, rTopR.y)
            lineTo(rBotR.x, rBotR.y)
            lineTo(rBotL.x, rBotL.y)
            close()
        }
        drawPath(rightBandPath, color = SanctuaryPalette.Gold)

        val patternPath = Path().apply {
            moveTo(lTopL.x, lTopL.y + (lBotL.y - lTopL.y) / 2f)
            lineTo(lTopR.x, lTopR.y + (lBotR.y - lTopR.y) / 2f)
            lineTo(rTopR.x, rTopR.y + (rBotR.y - rTopR.y) / 2f)
        }
        drawPath(
            path = patternPath,
            color = Color(0xFF9E7E1D),
            style = Stroke(width = 1.5f)
        )

        val doorUStart = 0.15f
        val doorUEnd = 0.50f
        val doorVStart = 0.20f
        val doorVEnd = 0.80f

        fun getRightFacePoint(u: Float, v: Float): Offset {
            val bottomX = tf.x + (tr.x - tf.x) * u
            val bottomY = bf.y + (br.y - bf.y) * u
            val topY = tf.y + (tr.y - tf.y) * u
            val y = bottomY + (topY - bottomY) * v
            return Offset(bottomX, y)
        }

        val dBL = getRightFacePoint(doorUStart, doorVStart)
        val dBR = getRightFacePoint(doorUEnd, doorVStart)
        val dTR = getRightFacePoint(doorUEnd, doorVEnd)
        val dTL = getRightFacePoint(doorUStart, doorVEnd)

        val doorPath = Path().apply {
            moveTo(dBL.x, dBL.y)
            lineTo(dBR.x, dBR.y)
            lineTo(dTR.x, dTR.y)
            lineTo(dTL.x, dTL.y)
            close()
        }
        drawPath(doorPath, color = Color(0xFFC5A028))
        drawPath(path = doorPath, color = SanctuaryPalette.GoldSoft, style = Stroke(width = 1f))

        val doorMidL = getRightFacePoint(doorUStart, (doorVStart + doorVEnd) / 2f)
        val doorMidR = getRightFacePoint(doorUEnd, (doorVStart + doorVEnd) / 2f)
        drawLine(color = Color(0xFF9E7E1D), start = doorMidL, end = doorMidR, strokeWidth = 1f)

        val baseH = 3f
        val leftBase = Path().apply {
            moveTo(bl.x, bl.y)
            lineTo(bf.x, bf.y)
            lineTo(bf.x, bf.y + baseH)
            lineTo(bl.x, bl.y + baseH)
            close()
        }
        drawPath(leftBase, color = Color(0xFFE5E5E5))

        val rightBase = Path().apply {
            moveTo(bf.x, bf.y)
            lineTo(br.x, br.y)
            lineTo(br.x, br.y + baseH)
            lineTo(bf.x, bf.y + baseH)
            close()
        }
        drawPath(rightBase, color = Color(0xFFF5F5F5))
    }
}

@Composable
fun TelemetryCard(
    title: String,
    value: String,
    subtitle: String,
    valueColor: Color = SanctuaryPalette.TextPrimary,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = SanctuaryPalette.Surface,
        border = BorderStroke(1.dp, SanctuaryPalette.GoldBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = title,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = SanctuaryPalette.TextSecondary,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                color = valueColor,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                fontSize = 11.sp,
                color = SanctuaryPalette.TextSecondary,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }
    }
}

fun getDirectionAbbreviation(azimuth: Float): String {
    val directions = listOf("N", "NE", "E", "SE", "S", "SW", "W", "NW")
    val index = (((azimuth + 22.5) % 360) / 45).toInt()
    return directions[index % 8]
}

fun getDirectionFull(azimuth: Float): String {
    val directions = listOf("North", "North-East", "East", "South-East", "South", "South-West", "West", "North-West")
    val index = (((azimuth + 22.5) % 360) / 45).toInt()
    return directions[index % 8]
}

fun getDirectionAmharic(azimuth: Float): String {
    val directions = listOf("ሰሜን", "ሰ.ምስራቅ", "ምስራቅ", "ደ.ምስራቅ", "ደቡብ", "ደ.ምዕራብ", "ምዕራብ", "ሰ.ምዕራብ")
    val index = (((azimuth + 22.5) % 360) / 45).toInt()
    return directions[index % 8]
}

fun getDirectionArabic(azimuth: Float): String {
    val directions = listOf("شمال", "ش.شرق", "شرق", "ج.شرق", "جنوب", "ج.غرب", "غرب", "ش.غرب")
    val index = (((azimuth + 22.5) % 360) / 45).toInt()
    return directions[index % 8]
}
