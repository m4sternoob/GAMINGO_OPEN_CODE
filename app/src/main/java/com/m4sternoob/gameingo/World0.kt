package com.m4sternoob.gameingo

/**
 * World 0 — C++ Foundations. The same curriculum the GAMEingo Unity build
 * ships: loops, arrays, the % operator, functions, strings, vectors.
 *
 * Each question has the answer, the explanation, and the number of
 * hearts it costs if wrong (0 = free practice, 1 = a lesson question).
 * The data lives here so the Android rebuild stays self-contained.
 */
object World0 {
    data class Question(
        val unit: Int,
        val question: String,
        val options: List<String>,
        val answerIndex: Int,
        val explanation: String,
        val hearts: Int
    )

    val questions = listOf(
        Question(
            unit = 1,
            question = "What does this print?\nfor(int i=0;i<3;i++) cout<<i;",
            options = listOf("0 1 2", "1 2 3", "0 1 2 3", "3"),
            answerIndex = 0,
            explanation = "i starts at 0, the loop runs while i<3, and i is printed before it is incremented. Three values: 0, 1, 2.",
            hearts = 1
        ),
        Question(
            unit = 2,
            question = "How many elements does this hold?\nint arr[5];",
            options = listOf("4", "5", "6", "depends"),
            answerIndex = 1,
            explanation = "The number in the brackets is the element count. arr[5] holds five ints, indexed 0..4.",
            hearts = 1
        ),
        Question(
            unit = 3,
            question = "What is 17 % 5?",
            options = listOf("2", "3", "4", "5"),
            answerIndex = 0,
            explanation = "% is the remainder. 17 = 3*5 + 2, so the remainder is 2.",
            hearts = 1
        ),
        Question(
            unit = 4,
            question = "Which is a function declaration?",
            options = listOf(
                "int add(int a, int b);",
                "int add(int a, int b) {",
                "function add(a, b);",
                "add(int a, int b)"
            ),
            answerIndex = 0,
            explanation = "A declaration ends with a semicolon and has no body. The version with { is the definition.",
            hearts = 1
        ),
        Question(
            unit = 5,
            question = "What does this print?\nstring s = \"hi\"; cout << s.size();",
            options = listOf("2", "3", "0", "error"),
            answerIndex = 0,
            explanation = "\"hi\" has two characters and std::string::size() returns the count.",
            hearts = 1
        ),
        Question(
            unit = 6,
            question = "How do you add an element to a vector?",
            options = listOf(
                "v.push_back(x);",
                "v.add(x);",
                "v.append(x);",
                "v[x] = x;"
            ),
            answerIndex = 0,
            explanation = "std::vector grows with push_back. add/append are not vector methods.",
            hearts = 1
        )
    )
}