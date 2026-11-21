package com.m4sternoob.gameingo.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.m4sternoob.gameingo.ui.components.ByteMascot
import com.m4sternoob.gameingo.ui.components.ByteMood
import com.m4sternoob.gameingo.ui.components.DuoButton
import com.m4sternoob.gameingo.ui.components.DuoButtonVariant
import com.m4sternoob.gameingo.ui.theme.*

/**
 * Modal shown when player runs out of hearts.
 */
@Composable
fun RefillHeartsDialog(
    userGems: Int,
    onRefillWithGems: () -> Unit,
    onPractice: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = DuoCardDark,
        shape = RoundedCornerShape(24.dp),
        title = {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth()
            ) {
                ByteMascot(
                    mood = ByteMood.WORRIED,
                    speechText = "Don't give up! We can practice to get hearts back!",
                    size = 80.dp
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Out of Hearts! ❤️",
                    color = DuoRed,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        },
        text = {
            Text(
                text = "Each mistake costs 1 heart. You can practice previous lessons for free to refill hearts, or restore all 5 hearts instantly with 50 gems.",
                color = DuoTextLight,
                fontSize = 14.sp,
                lineHeight = 20.sp
            )
        },
        confirmButton = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Refill with gems
                val canAfford = userGems >= 50
                DuoButton(
                    text = if (canAfford) "REFILL HEARTS (50 💎)" else "NEED 50 GEMS",
                    variant = DuoButtonVariant.PRIMARY,
                    enabled = canAfford,
                    onClick = onRefillWithGems,
                    modifier = Modifier.fillMaxWidth()
                )

                // Practice for hearts
                DuoButton(
                    text = "FREE PRACTICE (+1 ❤️)",
                    variant = DuoButtonVariant.SECONDARY,
                    onClick = onPractice,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        dismissButton = {}
    )
}
