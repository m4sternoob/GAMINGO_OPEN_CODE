package com.m4sternoob.gameingo.ui.components

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.m4sternoob.gameingo.ui.theme.*

enum class DuoButtonVariant {
    PRIMARY,    // Green
    SECONDARY,  // Blue
    DANGER,     // Red
    WARNING,    // Orange
    SURFACE,    // Elevated Card (Slate)
    GHOST       // Gray / Neutral
}

/**
 * Signature Duolingo-style 3D tactile button with smooth press depth.
 */
@Composable
fun DuoButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    variant: DuoButtonVariant = DuoButtonVariant.PRIMARY,
    enabled: Boolean = true,
    height: Dp = 52.dp,
    icon: (@Composable () -> Unit)? = null
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val (faceColor, shadowColor, textColor) = when {
        !enabled -> Triple(Color(0xFF2A373E), Color(0xFF1D282E), Color(0xFF667780))
        variant == DuoButtonVariant.PRIMARY -> Triple(DuoGreen, DuoGreenDark, Color.White)
        variant == DuoButtonVariant.SECONDARY -> Triple(DuoBlue, DuoBlueDark, Color.White)
        variant == DuoButtonVariant.DANGER -> Triple(DuoRed, DuoRedDark, Color.White)
        variant == DuoButtonVariant.WARNING -> Triple(DuoOrange, DuoOrangeDark, Color.White)
        variant == DuoButtonVariant.SURFACE -> Triple(DuoCardDark, DuoCardBorder, Color.White)
        variant == DuoButtonVariant.GHOST -> Triple(DuoDarkElevated, DuoCardBorder, DuoTextLight)
        else -> Triple(DuoGreen, DuoGreenDark, Color.White)
    }

    val shadowDepth = if (enabled) 4.dp else 0.dp
    val topOffset by animateDpAsState(
        targetValue = if (isPressed && enabled) shadowDepth else 0.dp,
        animationSpec = tween(durationMillis = 60),
        label = "pressDepth"
    )

    val shape = RoundedCornerShape(16.dp)

    Box(
        modifier = modifier
            .height(height + shadowDepth)
            .fillMaxWidth()
            .clip(shape)
            .background(shadowColor, shape)
            .clickable(
                enabled = enabled,
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            )
    ) {
        // Shadow base fill is the background of outer Box.
        // Surface face slides down when pressed:
        Box(
            modifier = Modifier
                .offset(y = topOffset)
                .fillMaxWidth()
                .height(height)
                .clip(shape)
                .background(faceColor),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                if (icon != null) {
                    icon()
                    Spacer(modifier = Modifier.width(8.dp))
                }
                Text(
                    text = text,
                    color = textColor,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )
            }
        }
    }
}
