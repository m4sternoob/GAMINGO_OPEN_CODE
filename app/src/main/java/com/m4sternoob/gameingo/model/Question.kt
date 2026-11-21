package com.m4sternoob.gameingo.model

enum class QuestionType {
    MULTIPLE_CHOICE,
    CODE_ARRANGE,
    FILL_BLANK,
    OUTPUT_PREDICTION
}

data class Question(
    val id: String,
    val unit: Int,
    val type: QuestionType = QuestionType.MULTIPLE_CHOICE,
    val prompt: String,
    val codeSnippet: String? = null,
    val options: List<String> = emptyList(),
    val correctIndex: Int = 0,
    val wordBank: List<String> = emptyList(),
    val correctOrder: List<String> = emptyList(),
    val explanation: String,
    val heartsCost: Int = 1,
    val xpReward: Int = 10
)
