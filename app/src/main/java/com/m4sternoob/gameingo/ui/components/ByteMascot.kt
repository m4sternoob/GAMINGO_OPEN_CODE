package com.m4sternoob.gameingo.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.m4sternoob.gameingo.ui.theme.*

enum class ByteMood {
    HAPPY,
    EXCITED,
    THINKING,
    WORRIED,
    CHEERING
}

/**
 * Byte - The friendly GAMEingo Robot Coder Mascot!
 * Rendered natively via Compose Canvas with dynamic expressions & animated antenna beacon.
 */
@Composable
fun ByteMascot(
    mood: ByteMood = ByteMood.HAPPY,
    speechText: String? = null,
    size: Dp = 100.dp,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "byteAnim")
    val antennaPulse by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "antennaGlow"
    )

    val bounceOffset by infiniteTransition.animateFloat(
        initialValue = if (mood == ByteMood.EXCITED || mood == ByteMood.CHEERING) -6f else 0f,
        targetValue = if (mood == ByteMood.EXCITED || mood == ByteMood.CHEERING) 6f else 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(500, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bounce"
    )

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(size)
                .offset(y = bounceOffset.dp),
            contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = this.size.width
                val h = this.size.height

                // 1. Antenna stalk
                drawLine(
                    color = Color(0xFF6B7A82),
                    start = Offset(w * 0.5f, h * 0.22f),
                    end = Offset(w * 0.5f, h * 0.08f),
                    strokeWidth = w * 0.04f,
                    cap = StrokeCap.Round
                )

                // 2. Glowing Antenna Beacon Bulb
                val beaconColor = if (mood == ByteMood.WORRIED) DuoRed else DuoYellow
                drawCircle(
                    color = beaconColor.copy(alpha = antennaPulse),
                    radius = w * 0.08f,
                    center = Offset(w * 0.5f, h * 0.08f)
                )

                // 3. Ear muff / Headphones
                drawRoundRect(
                    color = Color(0xFF2C3940),
                    topLeft = Offset(w * 0.12f, h * 0.38f),
                    size = Size(w * 0.10f, h * 0.28f),
                    cornerRadius = CornerRadius(w * 0.04f, w * 0.04f)
                )
                drawRoundRect(
                    color = Color(0xFF2C3940),
                    topLeft = Offset(w * 0.78f, h * 0.38f),
                    size = Size(w * 0.10f, h * 0.28f),
                    cornerRadius = CornerRadius(w * 0.04f, w * 0.04f)
                )

                // 4. Main Head Body (Sleek Titanium Rounded Chassis)
                drawRoundRect(
                    color = Color(0xFFE2E8F0),
                    topLeft = Offset(w * 0.18f, h * 0.20f),
                    size = Size(w * 0.64f, h * 0.62f),
                    cornerRadius = CornerRadius(w * 0.18f, w * 0.18f)
                )

                // 5. Visor Screen (Dark Slate Glass)
                drawRoundRect(
                    color = Color(0xFF0F172A),
                    topLeft = Offset(w * 0.24f, h * 0.26f),
                    size = Size(w * 0.52f, h * 0.50f),
                    cornerRadius = CornerRadius(w * 0.14f, w * 0.14f)
                )

                // 6. Expressive Eyes & Smile
                val eyeColor = when (mood) {
                    ByteMood.WORRIED -> DuoRed
                    ByteMood.CHEERING -> DuoYellow
                    else -> Color(0xFF00E676) // Mint glow
                }

                when (mood) {
                    ByteMood.HAPPY, ByteMood.EXCITED -> {
                        // Curved happy eyes (^_^)
                        val leftEyePath = Path().apply {
                            moveTo(w * 0.32f, h * 0.49f)
                            quadraticBezierTo(w * 0.38f, h * 0.41f, w * 0.44f, h * 0.49f)
                        }
                        val rightEyePath = Path().apply {
                            moveTo(w * 0.56f, h * 0.49f)
                            quadraticBezierTo(w * 0.62f, h * 0.41f, w * 0.68f, h * 0.49f)
                        }
                        drawPath(leftEyePath, eyeColor, style = Stroke(width = w * 0.038f, cap = StrokeCap.Round))
                        drawPath(rightEyePath, eyeColor, style = Stroke(width = w * 0.038f, cap = StrokeCap.Round))

                        // Cheerful digital smile
                        val smilePath = Path().apply {
                            moveTo(w * 0.42f, h * 0.60f)
                            quadraticBezierTo(w * 0.50f, h * 0.67f, w * 0.58f, h * 0.60f)
                        }
                        drawPath(smilePath, Color.White, style = Stroke(width = w * 0.03f, cap = StrokeCap.Round))
                    }
                    ByteMood.CHEERING -> {
                        // Star/Sparkle Eyes (*_*)
                        drawCircle(eyeColor, radius = w * 0.055f, center = Offset(w * 0.38f, h * 0.46f))
                        drawCircle(eyeColor, radius = w * 0.055f, center = Offset(w * 0.62f, h * 0.46f))
                        // Big open grin
                        drawRoundRect(
                            color = DuoGreen,
                            topLeft = Offset(w * 0.42f, h * 0.58f),
                            size = Size(w * 0.16f, h * 0.10f),
                            cornerRadius = CornerRadius(w * 0.04f, w * 0.04f)
                        )
                    }
                    ByteMood.THINKING -> {
                        // Curious eyes: left big, right small
                        drawCircle(eyeColor, radius = w * 0.05f, center = Offset(w * 0.38f, h * 0.45f))
                        drawCircle(eyeColor, radius = w * 0.035f, center = Offset(w * 0.62f, h * 0.47f))
                        // Flat line mouth
                        drawLine(
                            color = Color.White,
                            start = Offset(w * 0.44f, h * 0.62f),
                            end = Offset(w * 0.56f, h * 0.62f),
                            strokeWidth = w * 0.03f,
                            cap = StrokeCap.Round
                        )
                    }
                    ByteMood.WORRIED -> {
                        // Worried downturned eyes (>_<)
                        val leftEyePath = Path().apply {
                            moveTo(w * 0.32f, h * 0.43f)
                            quadraticBezierTo(w * 0.38f, h * 0.50f, w * 0.44f, h * 0.43f)
                        }
                        val rightEyePath = Path().apply {
                            moveTo(w * 0.56f, h * 0.43f)
                            quadraticBezierTo(w * 0.62f, h * 0.50f, w * 0.68f, h * 0.43f)
                        }
                        drawPath(leftEyePath, eyeColor, style = Stroke(width = w * 0.038f, cap = StrokeCap.Round))
                        drawPath(rightEyePath, eyeColor, style = Stroke(width = w * 0.038f, cap = StrokeCap.Round))

                        // Slight frown
                        val frownPath = Path().apply {
                            moveTo(w * 0.42f, h * 0.64f)
                            quadraticBezierTo(w * 0.50f, h * 0.59f, w * 0.58f, h * 0.64f)
                        }
                        drawPath(frownPath, Color.White, style = Stroke(width = w * 0.03f, cap = StrokeCap.Round))
                    }
                }
            }
        }

        // Optional speech bubble next to Byte
        if (!speechText.isNullOrEmpty()) {
            Spacer(modifier = Modifier.width(12.dp))
            Box(
                modifier = Modifier
                    .weight(1f, fill = false)
                    .clip(RoundedCornerShape(16.dp))
                    .background(DuoCardDark)
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Text(
                    text = speechText,
                    color = DuoTextLight,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 18.sp
                )
            }
        }
    }
}
