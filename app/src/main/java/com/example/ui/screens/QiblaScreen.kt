package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CompassCalibration
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.QiblaCalculator
import com.example.sensor.QiblaSensorManager
import com.example.ui.IslamicViewModel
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

    // Calculate Qibla bearing
    val qiblaBearing = remember(lat, lng) {
        QiblaCalculator.calculateQiblaDirection(lat, lng).toFloat()
    }

    // Register sensor listener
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

    // Needle rotates relative to device azimuth heading
    // Bearing is angle of Mecca from North clockwise.
    // Device heading is angle of Device North from Magnetic North.
    // Therefore, Mecca direction on screen is: (qiblaBearing - azimuth)
    val meccaAngle = (qiblaBearing - azimuth + 360) % 360
    val animatedAngle by animateFloatAsState(targetValue = meccaAngle)

    // Check if device is aligned with Qibla (within 4 degrees)
    val isAligned = remember(azimuth) {
        val diff = Math.abs(azimuth - qiblaBearing)
        diff <= 4f || diff >= 356f
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(IslamicTranslations.get("qibla", appLang)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0F5A44),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFFFAF6EE))
                .padding(padding)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(top = 8.dp)
            ) {
                // Info headers
                Text(
                    text = if (appLang == "am") "ካዕባ አቅጣጫ መለኪያ" else "Kaaba Direction",
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${viewModel.locationName.value} (Lat: ${String.format("%.4f", lat)}, Lng: ${String.format("%.4f", lng)})",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (appLang == "am") "የቂብላ አቅጣጫ መለኪያ ማዕዘን: ${String.format("%.1f", qiblaBearing)}°" 
                           else "Qibla Angle: ${String.format("%.1f", qiblaBearing)}° from True North",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF0F5A44),
                    fontWeight = FontWeight.Bold
                )
            }

            // Interactive Compass Dial with Isometric Kaaba Background
            Box(
                modifier = Modifier
                    .size(290.dp)
                    .clip(CircleShape)
                    .background(
                        brush = androidx.compose.ui.graphics.Brush.radialGradient(
                            colors = listOf(Color(0xFF132E24), Color(0xFF091A14))
                        )
                    )
                    .border(
                        width = 4.dp,
                        color = if (isAligned) Color(0xFF22C55E) else Color(0xFFD4AF37),
                        shape = CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                // 1. Rotating Dial (Ticks, cardinals, sub-cardinals)
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .rotate(-azimuth)
                ) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val center = Offset(size.width / 2f, size.height / 2f)
                        val r = size.width / 2f - 16f

                        // Draw fine tick marks for every 5 degrees
                        for (angle in 0 until 360 step 5) {
                            val angleRad = Math.toRadians((angle - 90).toDouble())
                            val isMajor = angle % 30 == 0
                            val tickLength = if (isMajor) 14f else 6f
                            val strokeWidth = if (isMajor) 2.5f else 1f
                            val color = if (isMajor) Color(0xFFD4AF37) else Color(0xFFD4AF37).copy(alpha = 0.5f)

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

                    // Major Cardinals
                    Text(
                        text = "N",
                        color = Color(0xFFEF4444), // Red for North
                        fontWeight = FontWeight.Black,
                        fontSize = 18.sp,
                        modifier = Modifier
                            .align(Alignment.TopCenter)
                            .padding(top = 22.dp)
                    )
                    Text(
                        text = "S",
                        color = Color(0xFFD4AF37),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 22.dp)
                    )
                    Text(
                        text = "W",
                        color = Color(0xFFD4AF37),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(start = 22.dp)
                    )
                    Text(
                        text = "E",
                        color = Color(0xFFD4AF37),
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .padding(end = 22.dp)
                    )

                    // Sub-Cardinals
                    Text(
                        text = "NE",
                        color = Color(0xFFD4AF37).copy(alpha = 0.7f),
                        fontWeight = FontWeight.Medium,
                        fontSize = 11.sp,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(top = 44.dp, end = 44.dp)
                    )
                    Text(
                        text = "NW",
                        color = Color(0xFFD4AF37).copy(alpha = 0.7f),
                        fontWeight = FontWeight.Medium,
                        fontSize = 11.sp,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(top = 44.dp, start = 44.dp)
                    )
                    Text(
                        text = "SE",
                        color = Color(0xFFD4AF37).copy(alpha = 0.7f),
                        fontWeight = FontWeight.Medium,
                        fontSize = 11.sp,
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(bottom = 44.dp, end = 44.dp)
                    )
                    Text(
                        text = "SW",
                        color = Color(0xFFD4AF37).copy(alpha = 0.7f),
                        fontWeight = FontWeight.Medium,
                        fontSize = 11.sp,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(bottom = 44.dp, start = 44.dp)
                    )
                }

                // 2. Rotating Needle (Under the central stationary Kaaba)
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

                        // Dual-toned luxury bevelled needle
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

                        val leftColor = if (isAligned) Color(0xFF4ADE80) else Color(0xFFFBBF24) // Light Green or Gold
                        val rightColor = if (isAligned) Color(0xFF16A34A) else Color(0xFFD97706) // Dark Green or Bronze

                        drawPath(path = leftNeedlePath, color = leftColor)
                        drawPath(path = rightNeedlePath, color = rightColor)

                        // Glowing pointer dot pointing to Mecca
                        drawCircle(
                            color = if (isAligned) Color.White else Color(0xFFFFF5D6),
                            radius = 5f,
                            center = Offset(cx, cy - r + 8f)
                        )
                        drawCircle(
                            color = if (isAligned) Color(0xFF22C55E) else Color(0xFFD4AF37),
                            radius = 8f,
                            center = Offset(cx, cy - r - 12f)
                        )
                    }
                }

                // 3. Static Central Isometric Kaaba (Stays perfectly upright and majestic in the center)
                Box(
                    modifier = Modifier.size(100.dp),
                    contentAlignment = Alignment.Center
                ) {
                    IsometricKaaba(modifier = Modifier.fillMaxSize())
                }
            }

            // Real-time Telemetry Data Cards Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                TelemetryCard(
                    title = if (appLang == "am") "አቅጣጫ (Heading)" else "Heading",
                    value = "${azimuth.toInt()}° ${getDirectionAbbreviation(azimuth)}",
                    subtitle = if (appLang == "am") getDirectionAmharic(azimuth) else getDirectionFull(azimuth),
                    modifier = Modifier.weight(1f)
                )

                val isDisturbed = magneticField < 25f || magneticField > 75f
                val magStatus = if (isDisturbed) {
                    if (appLang == "am") "መስተጓጎል" else "Interference"
                } else {
                    if (appLang == "am") "ጥሩ" else "Healthy"
                }
                TelemetryCard(
                    title = if (appLang == "am") "መግነጢስ (Field)" else "Magnetic Field",
                    value = "${magneticField.toInt()} μT",
                    subtitle = magStatus,
                    valueColor = if (isDisturbed) Color(0xFFEF4444) else Color(0xFF0F5A44),
                    modifier = Modifier.weight(1f)
                )

                val maxTilt = Math.max(Math.abs(pitch), Math.abs(roll))
                val tiltStatus = if (maxTilt < 5f) {
                    if (appLang == "am") "ትክክለኛ" else "Level (Flat)"
                } else if (maxTilt < 15f) {
                    if (appLang == "am") "ዘንበል ያለ" else "Slight Tilt"
                } else {
                    if (appLang == "am") "ያልተስተካከለ" else "Heavy Tilt"
                }
                TelemetryCard(
                    title = if (appLang == "am") "መደላደል (Tilt)" else "Level Tilt",
                    value = "${String.format("%.1f", maxTilt)}°",
                    subtitle = tiltStatus,
                    valueColor = if (maxTilt >= 10f) Color(0xFFD97706) else Color(0xFF0F5A44),
                    modifier = Modifier.weight(1f)
                )
            }

            // Calibration / Alignment Feedback Banner
            val maxTilt = Math.max(Math.abs(pitch), Math.abs(roll))
            val isTilted = maxTilt >= 10f

            if (isTilted) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFEF3C7))
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.CompassCalibration,
                            contentDescription = "Tilt Warning",
                            tint = Color(0xFFD97706),
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = if (appLang == "am") {
                                "ስልክዎን እባክዎ ጠፍጣፋ (እኩል) አድርገው ይያዙ! 📱"
                            } else {
                                "Please hold your device flat/level! 📱"
                            },
                            color = Color(0xFF92400E),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Start,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            } else {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isAligned) Color(0xFFDCFCE7) else Color(0xFFFEF3C7)
                    )
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.CompassCalibration,
                            contentDescription = "Calibration Status",
                            tint = if (isAligned) Color(0xFF15803D) else Color(0xFFB45309),
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = if (isAligned) {
                                if (appLang == "am") "ትክክለኛ ቂብላ አቅጣጫ ላይ ነዎት! 🕋" else "Perfect alignment with Kaaba! 🕋"
                            } else {
                                IslamicTranslations.get("qibla_inst", appLang)
                            },
                            color = if (isAligned) Color(0xFF15803D) else Color(0xFF92400E),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Start,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun IsometricKaaba(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f

        // Sizing for central Kaaba
        val w = 28f // width of face
        val h = 34f // height of cube
        val skew = 9f // vertical skew for isometric effect

        // Vertices
        val ct = Offset(cx, cy - h/2f - skew) // Top-center vertex
        val tl = Offset(cx - w, cy - h/2f)    // Top-left vertex
        val tr = Offset(cx + w, cy - h/2f)    // Top-right vertex
        val tf = Offset(cx, cy - h/2f + skew) // Top-front vertex

        val bl = Offset(cx - w, cy + h/2f)    // Bottom-left vertex
        val br = Offset(cx + w, cy + h/2f)    // Bottom-right vertex
        val bf = Offset(cx, cy + h/2f + skew) // Bottom-front vertex

        // 1. Draw Roof (Top Face)
        val roofPath = Path().apply {
            moveTo(ct.x, ct.y)
            lineTo(tl.x, tl.y)
            lineTo(tf.x, tf.y)
            lineTo(tr.x, tr.y)
            close()
        }
        drawPath(roofPath, color = Color(0xFF2B2B2B)) // Dark Charcoal for roof

        // 2. Draw Left Face (shaded darker)
        val leftFacePath = Path().apply {
            moveTo(tl.x, tl.y)
            lineTo(tf.x, tf.y)
            lineTo(bf.x, bf.y)
            lineTo(bl.x, bl.y)
            close()
        }
        drawPath(leftFacePath, color = Color(0xFF181818)) // Shaded black

        // 3. Draw Right Face
        val rightFacePath = Path().apply {
            moveTo(tf.x, tf.y)
            lineTo(tr.x, tr.y)
            lineTo(br.x, br.y)
            lineTo(bf.x, bf.y)
            close()
        }
        drawPath(rightFacePath, color = Color(0xFF101010)) // Rich deep black

        // 4. Draw Gold Kiswah Band
        val bandStart = 0.12f
        val bandEnd = 0.26f

        // Interpolated points on left face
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
        drawPath(leftBandPath, color = Color(0xFFD4AF37)) // Gold Kiswah

        // Interpolated points on right face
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
        drawPath(rightBandPath, color = Color(0xFFD4AF37)) // Gold Kiswah

        // Add calligraphic patterns to the Kiswah band (subtle gold dashed lines)
        val patternPath = Path().apply {
            moveTo(lTopL.x, lTopL.y + (lBotL.y - lTopL.y)/2f)
            lineTo(lTopR.x, lTopR.y + (lBotR.y - lTopR.y)/2f)
            lineTo(rTopR.x, rTopR.y + (rBotR.y - rTopR.y)/2f)
        }
        drawPath(
            path = patternPath,
            color = Color(0xFF9E7E1D),
            style = Stroke(width = 1.5f)
        )

        // 5. Draw the Golden Door of Kaaba (Bab Al-Kaaba) on the Right Face
        val doorUStart = 0.15f
        val doorUEnd = 0.50f
        val doorVStart = 0.20f // raised from bottom
        val doorVEnd = 0.80f   // below Kiswah

        fun getRightFacePoint(u: Float, v: Float): Offset {
            val bottomX = tf.x + (tr.x - tf.x) * u
            val bottomY = bf.y + (br.y - bf.y) * u
            val topX = tf.x + (tr.x - tf.x) * u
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
        drawPath(doorPath, color = Color(0xFFC5A028)) // Rich golden door

        drawPath(
            path = doorPath,
            color = Color(0xFFFFE27A),
            style = Stroke(width = 1f)
        )

        // Horizontal panel lines on the door
        val doorMidL = getRightFacePoint(doorUStart, (doorVStart + doorVEnd)/2f)
        val doorMidR = getRightFacePoint(doorUEnd, (doorVStart + doorVEnd)/2f)
        drawLine(
            color = Color(0xFF9E7E1D),
            start = doorMidL,
            end = doorMidR,
            strokeWidth = 1f
        )

        // 6. Draw White Marble Base (Shazarwan)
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
    valueColor: Color = Color.Black,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = title,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Gray,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = valueColor,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                fontSize = 10.sp,
                color = Color.Gray,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Center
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
