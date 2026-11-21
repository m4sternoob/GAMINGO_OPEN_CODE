package com.m4sternoob.gameingo.model

data class UnitModel(
    val id: Int,
    val sectionNumber: Int,
    val title: String,
    val subtitle: String,
    val guideNotes: String,
    val questions: List<Question>,
    val iconEmoji: String = "⭐",
    val isCompleted: Boolean = false,
    val isLocked: Boolean = false,
    val stars: Int = 0,
    val xpReward: Int = 15
)
