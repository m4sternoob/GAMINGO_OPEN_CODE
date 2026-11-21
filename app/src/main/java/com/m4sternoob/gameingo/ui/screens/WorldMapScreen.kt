package com.m4sternoob.gameingo.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.m4sternoob.gameingo.model.UnitModel
import com.m4sternoob.gameingo.ui.components.DuoButton
import com.m4sternoob.gameingo.ui.components.DuoButtonVariant
import com.m4sternoob.gameingo.ui.theme.*

/**
 * Duolingo Serpentine Winding Learning Path Screen.
 */
@Composable
fun WorldMapScreen(
    units: List<UnitModel>,
    completedUnitIds: Set<Int>,
    currentActiveUnitId: Int,
    onStartUnit: (UnitModel) -> Unit,
    onOpenGuidebook: (UnitModel) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedUnitForPreview by remember { mutableStateOf<UnitModel?>(null) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(DuoDarkBg)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(top = 16.dp, bottom = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Section 1 Header Banner
            item {
                SectionHeaderBanner(
                    sectionTitle = "SECTION 1 • C++ FOUNDATIONS",
                    sectionDesc = "Syntax, Memory & Computer Science Core",
                    onGuidebookClick = {
                        val current = units.firstOrNull { it.id == currentActiveUnitId } ?: units.first()
                        onOpenGuidebook(current)
                    }
                )
                Spacer(modifier = Modifier.height(28.dp))
            }

            // Serpentine Nodes
            itemsIndexed(units) { index, unit ->
                val isCompleted = completedUnitIds.contains(unit.id)
                val isCurrent = unit.id == currentActiveUnitId
                val isLocked = !isCompleted && !isCurrent

                // S-curve wave horizontal offset (-50dp, 0dp, 50dp, 0dp)
                val horizontalOffset: Dp = when (index % 4) {
                    0 -> 0.dp
                    1 -> (-50).dp
                    2 -> 0.dp
                    3 -> 50.dp
                    else -> 0.dp
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    PathNode(
                        unit = unit,
                        isCompleted = isCompleted,
                        isCurrent = isCurrent,
                        isLocked = isLocked,
                        horizontalOffset = horizontalOffset,
                        onClick = {
                            if (!isLocked) {
                                selectedUnitForPreview = unit
                            }
                        }
                    )
                }
            }

            // Milestone Treasure Chest at the end
            item {
                Spacer(modifier = Modifier.height(24.dp))
                TreasureChestNode()
            }
        }

        // Unit Preview Bottom Modal
        selectedUnitForPreview?.let { unit ->
            UnitPreviewModal(
                unit = unit,
                onDismiss = { selectedUnitForPreview = null },
                onStart = {
                    val target = selectedUnitForPreview
                    selectedUnitForPreview = null
                    if (target != null) {
                        onStartUnit(target)
                    }
                },
                onOpenGuide = {
                    val target = selectedUnitForPreview
                    selectedUnitForPreview = null
                    if (target != null) {
                        onOpenGuidebook(target)
                    }
                }
            )
        }
    }
}

/**
 * Section Header Banner with Guidebook button.
 */
@Composable
fun SectionHeaderBanner(
    sectionTitle: String,
    sectionDesc: String,
    onGuidebookClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        colors = CardDefaults.cardColors(containerColor = DuoGreen),
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = sectionTitle,
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = sectionDesc,
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Guidebook Book Icon Button
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White.copy(alpha = 0.2f))
                    .clickable { onGuidebookClick() },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.MenuBook,
                    contentDescription = "Guidebook",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}

/**
 * Individual circular 3D Duolingo path node.
 */
@Composable
fun PathNode(
    unit: UnitModel,
    isCompleted: Boolean,
    isCurrent: Boolean,
    isLocked: Boolean,
    horizontalOffset: Dp,
    onClick: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (isCurrent) 1.08f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(700, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseScale"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.offset(x = horizontalOffset)
    ) {
        // Floating "START" tooltip above current node
        if (isCurrent) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(DuoGreen)
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            ) {
                Text(
                    text = "START",
                    color = Color.White,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 1.sp
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
        }

        // Circular 3D Node
        val (faceColor, shadowColor) = when {
            isCompleted -> DuoYellow to DuoYellowDark
            isCurrent -> DuoGreen to DuoGreenDark
            else -> Color(0xFF2A373E) to Color(0xFF1D282E)
        }

        Box(
            modifier = Modifier
                .scale(if (isCurrent) pulseScale else 1f)
                .size(76.dp)
                .clip(CircleShape)
                .background(shadowColor)
                .clickable(enabled = !isLocked) { onClick() }
                .padding(bottom = 6.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(faceColor),
                contentAlignment = Alignment.Center
            ) {
                when {
                    isCompleted -> {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = "Completed",
                            tint = Color(0xFF5A4100),
                            modifier = Modifier.size(36.dp)
                        )
                    }
                    isCurrent -> {
                        Text(
                            text = unit.iconEmoji,
                            fontSize = 30.sp
                        )
                    }
                    else -> {
                        Icon(
                            imageVector = Icons.Rounded.Lock,
                            contentDescription = "Locked",
                            tint = Color(0xFF6B7A82),
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = unit.title,
            color = if (isLocked) DuoGrayText else DuoTextLight,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

/**
 * Milestone Treasure Chest node.
 */
@Composable
fun TreasureChestNode() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(70.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(Color(0xFF8B5A2B)),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "🎁", fontSize = 34.sp)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Unit 1 Mastery Chest",
            color = DuoYellow,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

/**
 * Unit Preview Bottom Modal when tapping a node.
 */
@Composable
fun UnitPreviewModal(
    unit: UnitModel,
    onDismiss: () -> Unit,
    onStart: () -> Unit,
    onOpenGuide: () -> Unit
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
                Text(text = unit.iconEmoji, fontSize = 28.sp)
                Column {
                    Text(
                        text = unit.title,
                        color = DuoTextLight,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "World 0 · Unit ${unit.id}",
                        color = DuoGrayText,
                        fontSize = 13.sp
                    )
                }
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = unit.subtitle,
                    color = DuoTextLight.copy(alpha = 0.9f),
                    fontSize = 15.sp,
                    lineHeight = 22.sp
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(DuoDarkElevated)
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "Questions: ${unit.questions.size}", color = DuoGrayText, fontSize = 14.sp)
                    Text(text = "+${unit.xpReward} XP", color = DuoYellow, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                }
            }
        },
        confirmButton = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                DuoButton(
                    text = "START LESSON",
                    variant = DuoButtonVariant.PRIMARY,
                    onClick = onStart,
                    modifier = Modifier.fillMaxWidth()
                )
                DuoButton(
                    text = "READ GUIDEBOOK",
                    variant = DuoButtonVariant.GHOST,
                    onClick = onOpenGuide,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        dismissButton = {}
    )
}
