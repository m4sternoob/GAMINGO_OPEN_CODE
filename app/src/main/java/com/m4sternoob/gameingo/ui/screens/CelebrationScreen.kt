package com.m4sternoob.gameingo.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.m4sternoob.gameingo.ui.components.ByteMascot
import com.m4sternoob.gameingo.ui.components.ByteMood
import com.m4sternoob.gameingo.ui.components.DuoButton
import com.m4sternoob.gameingo.ui.components.DuoButtonVariant
import com.m4sternoob.gameingo.ui.components.SoundEffectManager
import com.m4sternoob.gameingo.ui.theme.*
import kotlinx.coroutines.CoroutineScope
import kotlin.random.Random

/**
 * Duolingo Celebration Ceremony Screen with animated confetti & stats cards.
 */
@Composable
fun CelebrationScreen(
    xpEarned: Int,
    gemsEarned: Int,
    accuracyPercent: Int,
    streakDays: Int,
    soundManager: SoundEffectManager,
    coroutineScope: CoroutineScope,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(Unit) {
        soundManager.playCelebration(coroutineScope)
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(DuoDarkBg)
    ) {
        // Confetti Particle Background Canvas
        ConfettiCanvas(modifier = Modifier.fillMaxSize())

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Cheering Mascot & Headlines
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                ByteMascot(
                    mood = ByteMood.CHEERING,
                    speechText = "Unit Complete! Your code is compiled and verified!",
                    size = 110.dp
                )

                Text(
                    text = "Lesson Complete! 🌟",
                    color = DuoYellow,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 0.5.sp
                )

                Text(
                    text = "You mastered C++ Foundations!",
                    color = DuoTextLight,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium
                )
            }

            // Stats Summary Grid
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // XP Card
                RewardCard(
                    title = "TOTAL XP",
                    value = "+$xpEarned",
                    icon = "⚡",
                    color = DuoYellow,
                    modifier = Modifier.weight(1f)
                )

                // Accuracy Card
                RewardCard(
                    title = "ACCURACY",
                    value = "$accuracyPercent%",
                    icon = "🎯",
                    color = DuoGreen,
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Streak Card
                RewardCard(
                    title = "STREAK",
                    value = "$streakDays Days",
                    icon = "🔥",
                    color = DuoOrange,
                    modifier = Modifier.weight(1f)
                )

                // Gems Card
                RewardCard(
                    title = "GEMS",
                    value = "+$gemsEarned",
                    icon = "💎",
                    color = DuoBlue,
                    modifier = Modifier.weight(1f)
                )
            }

            // Continue Button
            DuoButton(
                text = "CONTINUE",
                variant = DuoButtonVariant.PRIMARY,
                onClick = onContinue,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 12.dp)
            )
        }
    }
}

/**
 * Individual Stat Card on Celebration Screen.
 */
@Composable
fun RewardCard(
    title: String,
    value: String,
    icon: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(DuoCardDark)
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = title,
                color = DuoGrayText,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(text = icon, fontSize = 20.sp)
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = value,
                    color = color,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }
    }
}

/**
 * Animated Confetti Particles.
 */
@Composable
fun ConfettiCanvas(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "confetti")
    val animProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confettiFloat"
    )

    val confettiColors = listOf(DuoGreen, DuoYellow, DuoBlue, DuoRed, DuoOrange, DuoPurple)
    val particles = remember {
        List(40) {
            ConfettiParticle(
                xFraction = Random.nextFloat(),
                initialYFraction = Random.nextFloat(),
                speed = 0.4f + Random.nextFloat() * 0.6f,
                size = 8f + Random.nextFloat() * 8f,
                color = confettiColors[Random.nextInt(confettiColors.size)]
            )
        }
    }

    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        particles.forEach { p ->
            val curY = ((p.initialYFraction + animProgress * p.speed) % 1f) * h
            val curX = p.xFraction * w
            drawCircle(
                color = p.color.copy(alpha = 0.75f),
                radius = p.size,
                center = Offset(curX, curY)
            )
        }
    }
}

private data class ConfettiParticle(
    val xFraction: Float,
    val initialYFraction: Float,
    val speed: Float,
    val size: Float,
    val color: Color
)
