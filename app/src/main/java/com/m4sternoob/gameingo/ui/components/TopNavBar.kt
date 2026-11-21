package com.m4sternoob.gameingo.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.m4sternoob.gameingo.ui.theme.*

/**
 * Top Navigation Bar ported from _A 2.1.1:
 * - Rounded black pane across the top
 * - Byte avatar anchored to cream disc at left edge (protruding past bar)
 * - Four separate stat chips with visible gaps:
 *   [⚡ XP]  [💎 Gems]  [🔥 Streak]  [❤️ Hearts]
 *
 * In lesson mode, switches to:
 * - [X] Exit button
 * - Animated Duolingo progress bar
 * - [❤️ Hearts] counter
 */
@Composable
fun TopNavBar(
    xp: Int,
    gems: Int,
    streak: Int,
    hearts: Int,
    isLessonMode: Boolean = false,
    lessonProgress: Float = 0f,
    onExitLesson: () -> Unit = {},
    onAvatarClick: () -> Unit = {}
) {
    if (isLessonMode) {
        // In-lesson Header with Progress Bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(DuoDarkBg)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Exit 'X' Button
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(DuoCardDark)
                    .clickable { onExitLesson() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = "Exit Lesson",
                    tint = DuoGrayText,
                    modifier = Modifier.size(20.dp)
                )
            }

            // Animated Smooth Duolingo Progress Bar
            val animatedProgress by animateFloatAsState(
                targetValue = lessonProgress.coerceIn(0f, 1f),
                animationSpec = tween(durationMillis = 400),
                label = "lessonProgress"
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(14.dp)
                    .clip(RoundedCornerShape(7.dp))
                    .background(DuoCardDark)
            ) {
                // Progress fill
                Box(
                    modifier = Modifier
                        .fillMaxWidth(fraction = animatedProgress)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(7.dp))
                        .background(DuoGreen)
                ) {
                    // Shining highlight bar at top of progress
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(4.dp)
                            .padding(horizontal = 2.dp)
                            .clip(RoundedCornerShape(2.dp))
                            .background(Color.White.copy(alpha = 0.35f))
                    )
                }
            }

            // Hearts Stat Chip
            StatChip(
                icon = "❤️",
                value = hearts,
                color = DuoRed,
                onClick = {}
            )
        }
    } else {
        // Standard Navigation Bar with _A 2.1.1 Aesthetic
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(DuoDarkBg)
                .padding(top = 8.dp, bottom = 8.dp, start = 12.dp, end = 12.dp)
        ) {
            // Black rounded container pane
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .clip(RoundedCornerShape(28.dp))
                    .background(Color(0xFF0A0F12))
                    .padding(end = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                // Byte avatar on cream disc hanging off left edge
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(CreamDisc)
                        .clickable { onAvatarClick() },
                    contentAlignment = Alignment.Center
                ) {
                    ByteMascot(
                        mood = ByteMood.HAPPY,
                        size = 46.dp
                    )
                }

                Spacer(modifier = Modifier.width(6.dp))

                // Four separated stat chips: XP, Gems, Streak, Hearts
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StatChip(
                        icon = "⚡",
                        value = xp,
                        color = DuoYellow,
                        modifier = Modifier.weight(1f)
                    )
                    StatChip(
                        icon = "💎",
                        value = gems,
                        color = DuoBlue,
                        modifier = Modifier.weight(1f)
                    )
                    StatChip(
                        icon = "🔥",
                        value = streak,
                        color = DuoOrange,
                        modifier = Modifier.weight(1f)
                    )
                    StatChip(
                        icon = "❤️",
                        value = hearts,
                        color = DuoRed,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

/**
 * Individual rounded stat chip with icon + bold number
 */
@Composable
fun StatChip(
    icon: String,
    value: Int,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Box(
        modifier = modifier
            .height(38.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF182226))
            .clickable { onClick() }
            .padding(horizontal = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = icon,
                fontSize = 15.sp
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = value.toString(),
                color = color,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
