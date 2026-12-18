package com.m4sternoob.gameingo

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.m4sternoob.gameingo.data.CurriculumData
import com.m4sternoob.gameingo.model.UnitModel
import com.m4sternoob.gameingo.model.UserState
import com.m4sternoob.gameingo.ui.components.DuoButton
import com.m4sternoob.gameingo.ui.components.DuoButtonVariant
import com.m4sternoob.gameingo.ui.components.SoundEffectManager
import com.m4sternoob.gameingo.ui.components.TopNavBar
import com.m4sternoob.gameingo.ui.screens.*
import com.m4sternoob.gameingo.ui.theme.*

enum class AppScreen {
    WORLD_MAP,
    LESSON,
    CELEBRATION
}

/**
 * Root Gameingo Application Composable.
 * Coordinates Duolingo-style navigation, state persistence, sound effects, and modals.
 */
@Composable
fun GameingoApp() {
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val soundManager = remember { SoundEffectManager(context) }

    var userState by remember {
        mutableStateOf(
            UserState(
                xp = 287,
                gems = 85,
                streak = 2,
                hearts = 5,
                maxHearts = 5,
                completedUnitIds = setOf(),
                currentActiveUnitId = 1
            )
        )
    }

    var currentScreen by remember { mutableStateOf(AppScreen.WORLD_MAP) }
    var activeUnit by remember { mutableStateOf<UnitModel?>(null) }
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var correctAnswersInSession by remember { mutableIntStateOf(0) }
    var guideUnitToDisplay by remember { mutableStateOf<UnitModel?>(null) }
    var showQuitDialog by remember { mutableStateOf(false) }
    var showOutOfHeartsDialog by remember { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = DuoDarkBg,
            surface = DuoCardDark,
            primary = DuoGreen,
            secondary = DuoBlue
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = DuoDarkBg
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                // Top Navigation Bar
                val inLesson = currentScreen == AppScreen.LESSON
                // An empty unit would divide by zero (NaN/Infinity
                // progress), and a stale index can pass the end:
                // keep the bar inside 0..1 either way.
                val totalQuestionsInActiveUnit =
                    (activeUnit?.questions?.size ?: 1).coerceAtLeast(1)
                val lessonProgress = if (inLesson) {
                    (currentQuestionIndex.toFloat() /
                        totalQuestionsInActiveUnit.toFloat()).coerceIn(0f, 1f)
                } else 0f

                TopNavBar(
                    xp = userState.xp,
                    gems = userState.gems,
                    streak = userState.streak,
                    hearts = userState.hearts,
                    isLessonMode = inLesson,
                    lessonProgress = lessonProgress,
                    onExitLesson = { showQuitDialog = true },
                    onAvatarClick = {
                        // Avatar profile info or easter egg
                        soundManager.playClick()
                    }
                )

                // Screens
                Box(modifier = Modifier.weight(1f)) {
                    when (currentScreen) {
                        AppScreen.WORLD_MAP -> {
                            WorldMapScreen(
                                units = CurriculumData.units,
                                completedUnitIds = userState.completedUnitIds,
                                currentActiveUnitId = userState.currentActiveUnitId,
                                onStartUnit = { unit ->
                                    if (userState.hearts <= 0) {
                                        showOutOfHeartsDialog = true
                                    } else {
                                        activeUnit = unit
                                        currentQuestionIndex = 0
                                        correctAnswersInSession = 0
                                        currentScreen = AppScreen.LESSON
                                    }
                                },
                                onOpenGuidebook = { unit ->
                                    guideUnitToDisplay = unit
                                }
                            )
                        }

                        AppScreen.LESSON -> {
                            val unit = activeUnit
                            if (unit != null && currentQuestionIndex < unit.questions.size) {
                                val question = unit.questions[currentQuestionIndex]

                                LessonScreen(
                                    question = question,
                                    questionNumber = currentQuestionIndex + 1,
                                    totalQuestions = unit.questions.size,
                                    soundManager = soundManager,
                                    coroutineScope = coroutineScope,
                                    onAnswerEvaluated = { isCorrect ->
                                        if (isCorrect) {
                                            correctAnswersInSession++
                                        } else {
                                            val newHearts = (userState.hearts - question.heartsCost).coerceAtLeast(0)
                                            userState = userState.copy(hearts = newHearts)
                                        }
                                    },
                                    onContinueNext = {
                                        if (userState.hearts <= 0) {
                                            showOutOfHeartsDialog = true
                                        } else if (currentQuestionIndex + 1 < unit.questions.size) {
                                            currentQuestionIndex++
                                        } else {
                                            // Unit Completed!
                                            val gainedXp = unit.xpReward
                                            val gainedGems = 5
                                            val nextUnitId = (unit.id + 1).coerceAtMost(CurriculumData.units.size)
                                            userState = userState.copy(
                                                xp = userState.xp + gainedXp,
                                                gems = userState.gems + gainedGems,
                                                streak = userState.streak + 1,
                                                completedUnitIds = userState.completedUnitIds + unit.id,
                                                currentActiveUnitId = nextUnitId
                                            )
                                            currentScreen = AppScreen.CELEBRATION
                                        }
                                    }
                                )
                            }
                        }

                        AppScreen.CELEBRATION -> {
                            val unit = activeUnit
                            val totalQ = unit?.questions?.size ?: 1
                            val accuracy = ((correctAnswersInSession.toFloat() / totalQ.toFloat()) * 100).toInt()

                            CelebrationScreen(
                                xpEarned = unit?.xpReward ?: 15,
                                gemsEarned = 5,
                                accuracyPercent = accuracy,
                                streakDays = userState.streak,
                                soundManager = soundManager,
                                coroutineScope = coroutineScope,
                                onContinue = {
                                    currentScreen = AppScreen.WORLD_MAP
                                }
                            )
                        }
                    }
                }
            }

            // Guidebook Dialog Modal
            guideUnitToDisplay?.let { unit ->
                GuidebookDialog(
                    unit = unit,
                    onDismiss = { guideUnitToDisplay = null }
                )
            }

            // Out of Hearts Dialog Modal
            if (showOutOfHeartsDialog) {
                RefillHeartsDialog(
                    userGems = userState.gems,
                    onRefillWithGems = {
                        if (userState.gems >= 50) {
                            userState = userState.copy(
                                gems = userState.gems - 50,
                                hearts = userState.maxHearts
                            )
                            showOutOfHeartsDialog = false
                        }
                    },
                    onPractice = {
                        // Refill 1 heart from practice
                        userState = userState.copy(
                            hearts = (userState.hearts + 1).coerceAtMost(userState.maxHearts)
                        )
                        showOutOfHeartsDialog = false
                    },
                    onDismiss = {
                        showOutOfHeartsDialog = false
                        currentScreen = AppScreen.WORLD_MAP
                    }
                )
            }

            // Quit Lesson Confirmation Modal
            if (showQuitDialog) {
                AlertDialog(
                    onDismissRequest = { showQuitDialog = false },
                    containerColor = DuoCardDark,
                    title = {
                        Text(
                            text = "Quit Lesson?",
                            color = DuoTextLight,
                            style = MaterialTheme.typography.titleLarge
                        )
                    },
                    text = {
                        Text(
                            text = "If you quit now, you'll lose progress on this lesson.",
                            color = DuoGrayText
                        )
                    },
                    confirmButton = {
                        DuoButton(
                            text = "QUIT",
                            variant = DuoButtonVariant.DANGER,
                            onClick = {
                                showQuitDialog = false
                                currentScreen = AppScreen.WORLD_MAP
                            },
                            modifier = Modifier.fillMaxWidth()
                        )
                    },
                    dismissButton = {
                        DuoButton(
                            text = "KEEP PLAYING",
                            variant = DuoButtonVariant.GHOST,
                            onClick = { showQuitDialog = false },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                )
            }
        }
    }
}
