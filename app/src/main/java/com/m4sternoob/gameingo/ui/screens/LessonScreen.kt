package com.m4sternoob.gameingo.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.m4sternoob.gameingo.model.Question
import com.m4sternoob.gameingo.model.QuestionType
import com.m4sternoob.gameingo.ui.components.*
import com.m4sternoob.gameingo.ui.theme.*
import kotlinx.coroutines.CoroutineScope

/**
 * Interactive Duolingo-style Lesson Screen supporting:
 * - Multiple Choice
 * - Code Arrange (Word Bank tap-to-place)
 * - Fill in the Blank
 * - Output Prediction
 */
@Composable
fun LessonScreen(
    question: Question,
    questionNumber: Int,
    totalQuestions: Int,
    soundManager: SoundEffectManager,
    coroutineScope: CoroutineScope,
    onAnswerEvaluated: (Boolean) -> Unit,
    onContinueNext: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedOptionIndex by remember(question.id) { mutableStateOf<Int?>(null) }
    var placedTokens by remember(question.id) { mutableStateOf<List<String>>(emptyList()) }
    var availableTokens by remember(question.id) { mutableStateOf(question.wordBank) }
    var isChecked by remember(question.id) { mutableStateOf(false) }
    var isCorrect by remember(question.id) { mutableStateOf(false) }

    val canCheck = when (question.type) {
        QuestionType.CODE_ARRANGE -> placedTokens.isNotEmpty() && placedTokens.size == question.correctOrder.size
        else -> selectedOptionIndex != null
    }

    val byteMood = when {
        !isChecked -> ByteMood.HAPPY
        isCorrect -> ByteMood.CHEERING
        else -> ByteMood.WORRIED
    }

    val byteSpeech = when {
        !isChecked -> question.prompt
        isCorrect -> "Clean code! That compiles like a dream!"
        else -> "Don't sweat it! Debugging is how we learn."
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(DuoDarkBg)
    ) {
        // Main Question Scroll Area
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Byte Mascot Guide Header
            ByteMascot(
                mood = byteMood,
                speechText = byteSpeech,
                size = 72.dp,
                modifier = Modifier.fillMaxWidth()
            )

            // Code Snippet (if provided)
            question.codeSnippet?.let { snippet ->
                CodeBlockView(
                    code = snippet,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Interactive Answers Area
            when (question.type) {
                QuestionType.CODE_ARRANGE -> {
                    CodeArrangeQuestionView(
                        placedTokens = placedTokens,
                        availableTokens = availableTokens,
                        isChecked = isChecked,
                        onTokenPlaced = { token ->
                            if (!isChecked) {
                                soundManager.playClick()
                                placedTokens = placedTokens + token
                                availableTokens = availableTokens - token
                            }
                        },
                        onTokenRemoved = { token ->
                            if (!isChecked) {
                                soundManager.playClick()
                                placedTokens = placedTokens - token
                                availableTokens = availableTokens + token
                            }
                        }
                    )
                }

                QuestionType.MULTIPLE_CHOICE,
                QuestionType.OUTPUT_PREDICTION,
                QuestionType.FILL_BLANK -> {
                    MultipleChoiceOptionsView(
                        options = question.options,
                        selectedIndex = selectedOptionIndex,
                        correctIndex = question.correctIndex,
                        isChecked = isChecked,
                        onSelectOption = { index ->
                            if (!isChecked) {
                                soundManager.playClick()
                                selectedOptionIndex = index
                            }
                        }
                    )
                }
            }
        }

        // Duolingo Slide-up Bottom Drawer
        val correctAnswerString = when (question.type) {
            QuestionType.CODE_ARRANGE -> question.correctOrder.joinToString(" ")
            else -> question.options.getOrNull(question.correctIndex) ?: ""
        }

        DuolingoBottomDrawer(
            isChecked = isChecked,
            isCorrect = isCorrect,
            correctAnswerText = correctAnswerString,
            explanationText = question.explanation,
            canCheck = canCheck,
            onCheck = {
                val correct = when (question.type) {
                    QuestionType.CODE_ARRANGE -> placedTokens == question.correctOrder
                    else -> selectedOptionIndex == question.correctIndex
                }
                isCorrect = correct
                isChecked = true
                if (correct) {
                    soundManager.playCorrect(coroutineScope)
                } else {
                    soundManager.playIncorrect(coroutineScope)
                }
                onAnswerEvaluated(correct)
            },
            onContinue = onContinueNext
        )
    }
}

/**
 * Multiple choice option cards with 3D tactile feel and selection states.
 */
@Composable
fun MultipleChoiceOptionsView(
    options: List<String>,
    selectedIndex: Int?,
    correctIndex: Int,
    isChecked: Boolean,
    onSelectOption: (Int) -> Unit
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        options.forEachIndexed { index, optionText ->
            val isSelected = selectedIndex == index
            val isOptionCorrect = index == correctIndex

            val (bgColor, borderColor, shadowColor) = when {
                isChecked && isOptionCorrect -> Triple(DuoGreenLight, DuoGreen, DuoGreenDark)
                isChecked && isSelected && !isOptionCorrect -> Triple(DuoRedLight, DuoRed, DuoRedDark)
                isSelected -> Triple(DuoDarkElevated, DuoBlue, DuoBlueDark)
                else -> Triple(DuoCardDark, DuoCardBorder, Color(0xFF141F24))
            }

            val letterBadge = ('A' + index).toString()

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(shadowColor)
                    .padding(bottom = 3.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(bgColor)
                        .border(
                            width = if (isSelected || (isChecked && isOptionCorrect)) 2.dp else 1.dp,
                            color = borderColor,
                            shape = RoundedCornerShape(16.dp)
                        )
                        .clickable(enabled = !isChecked) { onSelectOption(index) }
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Option Letter Badge (A, B, C, D)
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(
                                if (isSelected) DuoBlue else DuoDarkBg
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = letterBadge,
                            color = if (isSelected) Color.White else DuoGrayText,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Text(
                        text = optionText,
                        color = when {
                            isChecked && isOptionCorrect -> DuoGreenDarkText
                            isChecked && isSelected -> DuoRedDarkText
                            else -> DuoTextLight
                        },
                        fontSize = 16.sp,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                        fontFamily = if (optionText.contains(";")) FontFamily.Monospace else FontFamily.Default
                    )
                }
            }
        }
    }
}

/**
 * Word Bank Code Arrangement View (Assemble the algorithm blocks).
 */
@Composable
fun CodeArrangeQuestionView(
    placedTokens: List<String>,
    availableTokens: List<String>,
    isChecked: Boolean,
    onTokenPlaced: (String) -> Unit,
    onTokenRemoved: (String) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Target Assembly Slots Area
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(DuoDarkElevated)
                .padding(14.dp)
        ) {
            Text(
                text = "Assemble Code Here:",
                color = DuoGrayText,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.5.sp
            )
            Spacer(modifier = Modifier.height(10.dp))

            if (placedTokens.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .border(
                            width = 1.dp,
                            color = DuoCardBorder,
                            shape = RoundedCornerShape(10.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Tap blocks below to place them here",
                        color = Color(0xFF566B75),
                        fontSize = 13.sp
                    )
                }
            } else {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    placedTokens.forEach { token ->
                        TokenChip(
                            text = token,
                            isPlaced = true,
                            onClick = { onTokenRemoved(token) }
                        )
                    }
                }
            }
        }

        // Available Word Bank Area
        Text(
            text = "Code Bank:",
            color = DuoGrayText,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            availableTokens.forEach { token ->
                TokenChip(
                    text = token,
                    isPlaced = false,
                    onClick = { onTokenPlaced(token) }
                )
            }
        }
    }
}

/**
 * 3D Tactile Token Chip for Word Bank.
 */
@Composable
fun TokenChip(
    text: String,
    isPlaced: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(if (isPlaced) DuoBlueDark else Color(0xFF23353D))
            .padding(bottom = 3.dp)
    ) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(if (isPlaced) DuoBlue else DuoCardDark)
                .clickable { onClick() }
                .padding(horizontal = 14.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                color = Color.White,
                fontSize = 15.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
