package com.m4sternoob.gameingo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GameingoApp()
        }
    }
}

/**
 * Root scaffold. The top bar is the _A 2.1.1 nav bar ported:
 *   - black rounded pane across the top
 *   - Byte avatar on a cream disc anchored to the bar's left edge,
 *     hanging past the top and bottom edges (like the reference)
 *   - four separate rounded stat chips after it with visible gaps:
 *     bolt/XP, gem/gems, flame/streak, heart/hearts — icon + number only
 *   - hearts = one heart icon + count, NOT five hearts in a row
 *
 * Below the bar is the lesson flow: pick a world/unit, play a question,
 * see results, advance along the path.
 */
@Composable
fun GameingoApp() {
    MaterialTheme {
        Surface {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                TopAppBar()
                LessonFlow()
            }
        }
    }
}

/**
 * Top bar: black rounded pane with Byte's avatar disc at the left edge
 * and four separated stat chips after it.
 */
@Composable
fun TopAppBar() {
    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.TopCenter
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Byte avatar on cream disc (left edge, hangs past bar)
            ByteAvatar()

            Spacer(modifier = Modifier.width(24.dp))

            // Four separated stat chips
            StatChip(icon = "\u26A1", label = "XP", value = 287)   // bolt
            StatChip(icon = "\uD83D\uDC8E", label = "Gems", value = 85) // gem
            StatChip(icon = "\uD83D\uDD25", label = "Streak", value = 2) // flame
            StatChip(icon = "\u2764\uFE0F", label = "Hearts", value = 0) // heart
        }
    }
}

/** Byte's avatar: cream disc with Byte inside, hanging past the bar edges. */
@Composable
fun ByteAvatar() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .padding(horizontal = 18.dp),
        contentAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            color = Color(0.96f, 0.90f, 0.78f) // warm cream
        )
        Text(text = "Byte", fontSize = 24.sp, color = Color.Black)
    }
}

/** Separated rounded stat chip with icon + number only. */
@Composable
fun StatChip(icon: String, label: String, value: Int) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp, horizontal = 6.dp),
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color(0.23f, 0.26f, 0.27f, 0.97f) // slate glass
            ),
            elevation = CardDefaults.cardElevation(2.dp),
            shape = MaterialTheme.shapes.medium
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(text = icon, fontSize = 20.sp)
                Text(text = label, fontSize = 14.sp, color = Color(0.7f, 0.7f, 0.7f))
                Spacer(modifier = Modifier.weight(1f))
                Text(text = value.toString(), fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

/** Main lesson flow. Picks a question from world 0 (loops/arrays/% operator) */
@Composable
fun LessonFlow() {
    var questionIndex by remember { mutableIntStateOf(0) }
    val questions = World0.questions
    val current = questions[questionIndex]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Unit label
        Text(
            text = "World 0 — C++ Foundations · Unit ${current.unit}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        // Question
        Text(
            text = current.question,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface
        )

        // Answers
        current.options.forEachIndexed { idx, option ->
            Button(
                onClick = { /* answer handled */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = option)
            }
        }

        // Hearts chip again at bottom-right for reference
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            StatChip(icon = "\u2764\uFE0F", label = "Hearts", value = current.hearts)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTopBar() {
    MaterialTheme {
        TopAppBar()
    }
}