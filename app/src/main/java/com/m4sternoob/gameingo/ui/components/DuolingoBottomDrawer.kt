package com.m4sternoob.gameingo.ui.components

import androidx.compose.animation.*
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.m4sternoob.gameingo.ui.theme.*

/**
 * The signature Duolingo slide-up feedback drawer for Answer Check & Continue.
 */
@Composable
fun DuolingoBottomDrawer(
    isChecked: Boolean,
    isCorrect: Boolean,
    correctAnswerText: String,
    explanationText: String,
    canCheck: Boolean,
    onCheck: () -> Unit,
    onContinue: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
            .background(
                when {
                    !isChecked -> DuoDarkBg
                    isCorrect -> DuoGreenLight
                    else -> DuoRedLight
                }
            )
            .padding(horizontal = 20.dp, vertical = 18.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (isChecked) {
                // Feedback State (Correct or Incorrect)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Circle Badge Icon
                    val (badgeBg, badgeIcon, tintColor) = if (isCorrect) {
                        Triple(Color.White, Icons.Rounded.Check, DuoGreen)
                    } else {
                        Triple(Color.White, Icons.Rounded.Close, DuoRed)
                    }

                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(badgeBg),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = badgeIcon,
                            contentDescription = null,
                            tint = tintColor,
                            modifier = Modifier.size(24.dp)
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isCorrect) "EXCELLENT!" else "CORRECT SOLUTION:",
                            color = if (isCorrect) DuoGreenDarkText else DuoRedDarkText,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 0.5.sp
                        )
                        if (!isCorrect) {
                            Text(
                                text = correctAnswerText,
                                color = DuoRedDarkText,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Educational Explanation
                Text(
                    text = explanationText,
                    color = if (isCorrect) DuoGreenDarkText.copy(alpha = 0.9f) else DuoRedDarkText.copy(alpha = 0.9f),
                    fontSize = 14.sp,
                    lineHeight = 20.sp,
                    fontWeight = FontWeight.Normal
                )

                // Continue Button
                DuoButton(
                    text = "CONTINUE",
                    variant = if (isCorrect) DuoButtonVariant.PRIMARY else DuoButtonVariant.DANGER,
                    onClick = onContinue,
                    modifier = Modifier.fillMaxWidth()
                )
            } else {
                // Initial State: "CHECK" Button
                DuoButton(
                    text = "CHECK",
                    variant = DuoButtonVariant.PRIMARY,
                    enabled = canCheck,
                    onClick = onCheck,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
