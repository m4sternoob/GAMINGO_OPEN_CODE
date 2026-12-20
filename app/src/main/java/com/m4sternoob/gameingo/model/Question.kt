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
) {
    init {
        // A correctIndex outside the options can never be picked, so
        // the question would be impossible and cost a heart every
        // time. Fail at data load instead of during play. Questions
        // without options (code-arrange, fill-blank) keep the
        // default index and are not checked against a list.
        require(options.isEmpty() || correctIndex in options.indices) {
            "correctIndex $correctIndex is outside ${options.size} options"
        }
        require(heartsCost >= 0) { "heartsCost must not be negative" }
        require(xpReward >= 0) { "xpReward must not be negative" }
    }
}
