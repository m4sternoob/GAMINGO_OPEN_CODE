package com.m4sternoob.gameingo.model

data class UserState(
    val xp: Int = 287,
    val gems: Int = 85,
    val streak: Int = 2,
    val hearts: Int = 5,
    val maxHearts: Int = 5,
    val completedUnitIds: Set<Int> = emptySet(),
    val currentActiveUnitId: Int = 1
)
