package com.m4sternoob.gameingo.data

import com.m4sternoob.gameingo.model.Question
import com.m4sternoob.gameingo.model.QuestionType
import com.m4sternoob.gameingo.model.UnitModel

/**
 * World 0 — C++ & DSA Foundations Curriculum.
 * Handcrafted and verified question sets structured across 7 progressive units.
 */
object CurriculumData {

    val units: List<UnitModel> = listOf(
        // UNIT 1: Loops & Iteration
        UnitModel(
            id = 1,
            sectionNumber = 1,
            title = "Loops & Iteration",
            subtitle = "Master for-loops, step counts, and index limits.",
            iconEmoji = "🔁",
            guideNotes = "Loops repeat code while a condition is true.\n\n" +
                    "• for(init; condition; step) evaluates condition BEFORE each run.\n" +
                    "• for(int i=0; i<3; i++) runs for i = 0, 1, 2 (exactly 3 times).\n" +
                    "• Off-by-one errors occur when using <= instead of <.",
            xpReward = 15,
            questions = listOf(
                Question(
                    id = "u1_q1",
                    unit = 1,
                    type = QuestionType.OUTPUT_PREDICTION,
                    prompt = "What does this code print?",
                    codeSnippet = "for (int i = 0; i < 3; i++) {\n    cout << i << \" \";\n}",
                    options = listOf("0 1 2 ", "1 2 3 ", "0 1 2 3 ", "3 "),
                    correctIndex = 0,
                    explanation = "i starts at 0. It prints 0, increments to 1, prints 1, increments to 2, prints 2. At 3, i < 3 is false and loop stops.",
                    heartsCost = 1
                ),
                Question(
                    id = "u1_q2",
                    unit = 1,
                    type = QuestionType.CODE_ARRANGE,
                    prompt = "Arrange the code blocks to form a 5-iteration loop:",
                    wordBank = listOf("i++)", "for", "(int i = 0;", "i < 5;"),
                    correctOrder = listOf("for", "(int i = 0;", "i < 5;", "i++)"),
                    explanation = "A C++ for loop header always follows: for (initialization; condition; increment).",
                    heartsCost = 1
                ),
                Question(
                    id = "u1_q3",
                    unit = 1,
                    type = QuestionType.MULTIPLE_CHOICE,
                    prompt = "How many times does this while loop execute?",
                    codeSnippet = "int n = 8;\nwhile (n > 1) {\n    n /= 2;\n}",
                    options = listOf("3 times", "4 times", "8 times", "Infinite loop"),
                    correctIndex = 0,
                    explanation = "Initial n=8. Iteration 1: n becomes 4. Iteration 2: n becomes 2. Iteration 3: n becomes 1. At n=1, n > 1 is false. Runs 3 times (log2(8) = 3).",
                    heartsCost = 1
                )
            )
        ),

        // UNIT 2: Memory & Arrays
        UnitModel(
            id = 2,
            sectionNumber = 1,
            title = "Arrays & Memory",
            subtitle = "Contiguous storage, zero indexing, and capacity.",
            iconEmoji = "📦",
            guideNotes = "Arrays store elements in consecutive memory addresses.\n\n" +
                    "• int arr[5] holds 5 integers: indices 0, 1, 2, 3, 4.\n" +
                    "• arr[0] is the first element.\n" +
                    "• Accessing arr[5] is out of bounds and causes Undefined Behavior!",
            xpReward = 15,
            questions = listOf(
                Question(
                    id = "u2_q1",
                    unit = 2,
                    type = QuestionType.MULTIPLE_CHOICE,
                    prompt = "How many elements does this array hold?",
                    codeSnippet = "int scores[5];",
                    options = listOf("4", "5", "6", "Depends on OS"),
                    correctIndex = 1,
                    explanation = "The number inside brackets in a declaration defines the fixed count. scores[5] stores 5 ints.",
                    heartsCost = 1
                ),
                Question(
                    id = "u2_q2",
                    unit = 2,
                    type = QuestionType.MULTIPLE_CHOICE,
                    prompt = "What is the index of the last valid element in arr[5]?",
                    codeSnippet = "int arr[5] = {10, 20, 30, 40, 50};",
                    options = listOf("5", "4", "0", "-1"),
                    correctIndex = 1,
                    explanation = "C++ arrays are 0-indexed. For size N = 5, valid indices are 0 through N - 1 (0, 1, 2, 3, 4).",
                    heartsCost = 1
                ),
                Question(
                    id = "u2_q3",
                    unit = 2,
                    type = QuestionType.FILL_BLANK,
                    prompt = "Fill in the blank to print the first element:",
                    codeSnippet = "int data[3] = {100, 200, 300};\ncout << data[___];",
                    options = listOf("0", "1", "first", "begin"),
                    correctIndex = 0,
                    explanation = "data[0] accesses the first element (100) because indexing starts at 0.",
                    heartsCost = 1
                )
            )
        ),

        // UNIT 3: Operators & Math
        UnitModel(
            id = 3,
            sectionNumber = 1,
            title = "Modulo & Operators",
            subtitle = "Master remainder arithmetic and integer division.",
            iconEmoji = "➗",
            guideNotes = "• The % operator computes the integer remainder: 17 % 5 = 2 (17 = 3 * 5 + 2).\n" +
                    "• Even numbers satisfy: x % 2 == 0.\n" +
                    "• Integer division truncates towards zero: 7 / 2 = 3.",
            xpReward = 15,
            questions = listOf(
                Question(
                    id = "u3_q1",
                    unit = 3,
                    type = QuestionType.MULTIPLE_CHOICE,
                    prompt = "What is the result of 17 % 5?",
                    codeSnippet = "int r = 17 % 5;",
                    options = listOf("2", "3", "4", "3.4"),
                    correctIndex = 0,
                    explanation = "17 divided by 5 is 3 with a remainder of 2. % yields the remainder.",
                    heartsCost = 1
                ),
                Question(
                    id = "u3_q2",
                    unit = 3,
                    type = QuestionType.OUTPUT_PREDICTION,
                    prompt = "What does this integer division print?",
                    codeSnippet = "cout << (7 / 2);",
                    options = listOf("3", "3.5", "4", "Error"),
                    correctIndex = 0,
                    explanation = "Both 7 and 2 are integers, so C++ performs integer division and drops the fractional part (3).",
                    heartsCost = 1
                ),
                Question(
                    id = "u3_q3",
                    unit = 3,
                    type = QuestionType.MULTIPLE_CHOICE,
                    prompt = "Which expression checks if 'n' is an odd number?",
                    options = listOf("n % 2 != 0", "n / 2 == 1", "n % 2 == 0", "n == 1"),
                    correctIndex = 0,
                    explanation = "An odd number divided by 2 leaves a remainder of 1 (or -1 if negative), so n % 2 != 0 tests for odd.",
                    heartsCost = 1
                )
            )
        ),

        // UNIT 4: Functions & Scope
        UnitModel(
            id = 4,
            sectionNumber = 1,
            title = "Functions & Scope",
            subtitle = "Prototypes, pass-by-value vs pass-by-reference.",
            iconEmoji = "⚡",
            guideNotes = "• A function declaration (prototype) tells the compiler the signature: int add(int a, int b);\n" +
                    "• A definition includes the implementation body enclosed in { }.\n" +
                    "• Pass by value creates a copy. Pass by reference (&) modifies the original caller variable.",
            xpReward = 15,
            questions = listOf(
                Question(
                    id = "u4_q1",
                    unit = 4,
                    type = QuestionType.MULTIPLE_CHOICE,
                    prompt = "Which of the following is a function declaration (prototype)?",
                    options = listOf(
                        "int add(int a, int b);",
                        "int add(int a, int b) {",
                        "function add(a, b);",
                        "add(int a, int b)"
                    ),
                    correctIndex = 0,
                    explanation = "A declaration ends with a semicolon and defines return type, name, and parameters without a body.",
                    heartsCost = 1
                ),
                Question(
                    id = "u4_q2",
                    unit = 4,
                    type = QuestionType.OUTPUT_PREDICTION,
                    prompt = "What does this pass-by-reference function print?",
                    codeSnippet = "void inc(int &val) { val++; }\n\nint main() {\n    int a = 10;\n    inc(a);\n    cout << a;\n}",
                    options = listOf("11", "10", "12", "Compilation error"),
                    correctIndex = 0,
                    explanation = "Because 'val' is passed by reference (int &val), modifying val directly changes 'a' in main from 10 to 11.",
                    heartsCost = 1
                ),
                Question(
                    id = "u4_q3",
                    unit = 4,
                    type = QuestionType.CODE_ARRANGE,
                    prompt = "Assemble the function definition:",
                    wordBank = listOf("{ return x * x; }", "square", "int", "(int x)"),
                    correctOrder = listOf("int", "square", "(int x)", "{ return x * x; }"),
                    explanation = "Return type (int) comes first, followed by function name (square), parameter list ((int x)), and the body.",
                    heartsCost = 1
                )
            )
        ),

        // UNIT 5: Strings & Vectors
        UnitModel(
            id = 5,
            sectionNumber = 1,
            title = "Strings & std::vector",
            subtitle = "Dynamic arrays, growth, and string manipulation.",
            iconEmoji = "🧬",
            guideNotes = "• std::vector is a dynamic array that automatically resizes.\n" +
                    "• push_back(x) appends an element to the end.\n" +
                    "• .size() returns the current count of elements.\n" +
                    "• Vector elements are stored contiguously in memory.",
            xpReward = 15,
            questions = listOf(
                Question(
                    id = "u5_q1",
                    unit = 5,
                    type = QuestionType.OUTPUT_PREDICTION,
                    prompt = "What does this print?",
                    codeSnippet = "string s = \"hi\";\ncout << s.size();",
                    options = listOf("2", "3", "0", "error"),
                    correctIndex = 0,
                    explanation = "\"hi\" contains two characters ('h' and 'i'). std::string::size() returns the character count 2.",
                    heartsCost = 1
                ),
                Question(
                    id = "u5_q2",
                    unit = 5,
                    type = QuestionType.MULTIPLE_CHOICE,
                    prompt = "How do you append an element 'x' to the end of a vector?",
                    codeSnippet = "vector<int> v;",
                    options = listOf("v.push_back(x);", "v.add(x);", "v.append(x);", "v[x] = x;"),
                    correctIndex = 0,
                    explanation = "In C++, std::vector grows dynamically using push_back(x) or emplace_back(x).",
                    heartsCost = 1
                ),
                Question(
                    id = "u5_q3",
                    unit = 5,
                    type = QuestionType.MULTIPLE_CHOICE,
                    prompt = "What is the time complexity of vector::push_back on average?",
                    options = listOf("Amortized O(1)", "Always O(N)", "O(log N)", "O(N^2)"),
                    correctIndex = 0,
                    explanation = "Pushing to the end takes O(1) amortized time because vectors double their capacity when full.",
                    heartsCost = 1
                )
            )
        ),

        // UNIT 6: Pointers & References
        UnitModel(
            id = 6,
            sectionNumber = 1,
            title = "Pointers & References",
            subtitle = "Direct memory addresses and dereferencing.",
            iconEmoji = "📍",
            guideNotes = "• & is the address-of operator (gets variable memory location).\n" +
                    "• * is the dereference operator (accesses data at the pointer address).\n" +
                    "• Always ensure pointers point to valid memory or nullptr before dereferencing.",
            xpReward = 15,
            questions = listOf(
                Question(
                    id = "u6_q1",
                    unit = 6,
                    type = QuestionType.MULTIPLE_CHOICE,
                    prompt = "Which operator is used to get the memory address of a variable?",
                    codeSnippet = "int x = 42;",
                    options = listOf("&", "*", "->", "@"),
                    correctIndex = 0,
                    explanation = "The '&' (address-of) operator yields the memory address of x (e.g. &x).",
                    heartsCost = 1
                ),
                Question(
                    id = "u6_q2",
                    unit = 6,
                    type = QuestionType.OUTPUT_PREDICTION,
                    prompt = "What does this pointer dereference print?",
                    codeSnippet = "int val = 99;\nint *ptr = &val;\n*ptr = 100;\ncout << val;",
                    options = listOf("100", "99", "Address of val", "Error"),
                    correctIndex = 0,
                    explanation = "*ptr dereferences the memory location of val and assigns 100 to it, so val becomes 100.",
                    heartsCost = 1
                )
            )
        ),

        // UNIT 7: Time Complexity & Big O (DSA)
        UnitModel(
            id = 7,
            sectionNumber = 1,
            title = "Time Complexity & Big O",
            subtitle = "Analyze runtime efficiency: O(1), O(N), O(log N).",
            iconEmoji = "⏱️",
            guideNotes = "• O(1): Constant time (e.g., array index lookup arr[i]).\n" +
                    "• O(N): Linear time (e.g., scanning an array of size N).\n" +
                    "• O(log N): Logarithmic time (e.g., binary search halving search space).\n" +
                    "• O(N^2): Quadratic time (nested loops over N).",
            xpReward = 20,
            questions = listOf(
                Question(
                    id = "u7_q1",
                    unit = 7,
                    type = QuestionType.MULTIPLE_CHOICE,
                    prompt = "What is the time complexity of accessing an element in an array by index arr[i]?",
                    options = listOf("O(1)", "O(N)", "O(log N)", "O(N^2)"),
                    correctIndex = 0,
                    explanation = "Array indexing uses memory base address + i * sizeof(type), taking constant O(1) time.",
                    heartsCost = 1
                ),
                Question(
                    id = "u7_q2",
                    unit = 7,
                    type = QuestionType.MULTIPLE_CHOICE,
                    prompt = "What is the time complexity of these nested loops?",
                    codeSnippet = "for (int i = 0; i < n; i++) {\n    for (int j = 0; j < n; j++) {\n        cout << i + j;\n    }\n}",
                    options = listOf("O(N^2)", "O(N)", "O(2N)", "O(N log N)"),
                    correctIndex = 0,
                    explanation = "The outer loop runs N times and the inner loop runs N times for each iteration: N * N = O(N^2).",
                    heartsCost = 1
                )
            )
        )
    )
}
