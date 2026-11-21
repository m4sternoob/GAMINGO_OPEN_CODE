package com.m4sternoob.gameingo.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.m4sternoob.gameingo.model.UnitModel
import com.m4sternoob.gameingo.ui.components.DuoButton
import com.m4sternoob.gameingo.ui.components.DuoButtonVariant
import com.m4sternoob.gameingo.ui.theme.*

/**
 * Duolingo Unit Guidebook Dialog with C++ cheat sheet notes.
 */
@Composable
fun GuidebookDialog(
    unit: UnitModel,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = DuoCardDark,
        shape = RoundedCornerShape(24.dp),
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(text = "📖", fontSize = 28.sp)
                Column {
                    Text(
                        text = "Unit ${unit.id} Guidebook",
                        color = DuoTextLight,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = unit.title,
                        color = DuoGreen,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .clip(RoundedCornerShape(16.dp))
                    .background(DuoDarkBg)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Key Concepts & Syntax",
                    color = DuoYellow,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = unit.guideNotes,
                    color = DuoTextLight,
                    fontSize = 14.sp,
                    lineHeight = 22.sp
                )
            }
        },
        confirmButton = {
            DuoButton(
                text = "GOT IT!",
                variant = DuoButtonVariant.PRIMARY,
                onClick = onDismiss,
                modifier = Modifier.fillMaxWidth()
            )
        }
    )
}
