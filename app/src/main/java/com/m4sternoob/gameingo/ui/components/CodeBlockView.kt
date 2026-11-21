package com.m4sternoob.gameingo.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.m4sternoob.gameingo.ui.theme.*

/**
 * Terminal / IDE style code snippet container with syntax highlighting & line numbers.
 */
@Composable
fun CodeBlockView(
    code: String,
    title: String = "solution.cpp",
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(CodeEditorBg)
    ) {
        // Window title bar with MacOS/IDE control dots
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF142026))
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                Box(modifier = Modifier.size(9.dp).clip(CircleShape).background(Color(0xFFFF5F56)))
                Box(modifier = Modifier.size(9.dp).clip(CircleShape).background(Color(0xFFFFBD2E)))
                Box(modifier = Modifier.size(9.dp).clip(CircleShape).background(Color(0xFF27C93F)))
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = title,
                color = DuoGrayText,
                fontSize = 12.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Medium
            )
        }

        // Code content with line numbering
        val lines = code.trim().lines()
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            // Line numbers column
            Column(
                modifier = Modifier.padding(end = 12.dp),
                horizontalAlignment = Alignment.End
            ) {
                lines.indices.forEach { idx ->
                    Text(
                        text = "${idx + 1}",
                        color = Color(0xFF455A64),
                        fontSize = 14.sp,
                        fontFamily = FontFamily.Monospace,
                        lineHeight = 22.sp
                    )
                }
            }

            // Syntax highlighted code lines
            Column(modifier = Modifier.weight(1f)) {
                lines.forEach { line ->
                    Text(
                        text = highlightCppSyntax(line),
                        fontSize = 14.sp,
                        fontFamily = FontFamily.Monospace,
                        lineHeight = 22.sp
                    )
                }
            }
        }
    }
}

/**
 * Lightweight C++ syntax highlighter using AnnotatedString.
 */
private fun highlightCppSyntax(line: String) = buildAnnotatedString {
    val keywords = setOf(
        "for", "while", "if", "else", "return", "int", "float", "double", "char",
        "bool", "void", "string", "vector", "std", "cout", "cin", "endl", "auto",
        "sizeof", "class", "struct", "public", "private", "namespace", "include"
    )

    val tokens = line.split(Regex("(?<=\\s|\\b)|(?=\\s|\\b)|(?<=[;,()\\[\\]{}<>&*+%])|(?=[;,()\\[\\]{}<>&*+%])"))

    var inComment = false

    for (token in tokens) {
        if (token.startsWith("//") || inComment) {
            inComment = true
            withStyle(SpanStyle(color = CodeComment)) {
                append(token)
            }
            continue
        }

        when {
            token in keywords -> {
                val color = if (token in setOf("int", "float", "double", "char", "bool", "void", "string", "vector")) {
                    CodeType
                } else {
                    CodeKeyword
                }
                withStyle(SpanStyle(color = color, fontWeight = FontWeight.SemiBold)) {
                    append(token)
                }
            }
            token.startsWith("\"") || token.endsWith("\"") -> {
                withStyle(SpanStyle(color = CodeString)) {
                    append(token)
                }
            }
            token.toIntOrNull() != null -> {
                withStyle(SpanStyle(color = CodeNumber)) {
                    append(token)
                }
            }
            token in setOf("<<", ">>", "+", "-", "*", "/", "%", "==", "!=", "<", ">", "<=", ">=", "=", "++", "--", "&") -> {
                withStyle(SpanStyle(color = Color(0xFF56B6C2))) {
                    append(token)
                }
            }
            else -> {
                withStyle(SpanStyle(color = CodePunctuation)) {
                    append(token)
                }
            }
        }
    }
}
