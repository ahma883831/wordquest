package com.ahmad.wordquest.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ahmad.wordquest.data.WordItem
import com.ahmad.wordquest.data.topics
import com.ahmad.wordquest.ui.components.GlowButton
import com.ahmad.wordquest.ui.components.GlowCard
import com.ahmad.wordquest.ui.components.NeonBackground
import com.ahmad.wordquest.ui.theme.NeonCyan
import com.ahmad.wordquest.ui.theme.NeonGreen
import com.ahmad.wordquest.ui.theme.NeonMagenta
import com.ahmad.wordquest.ui.theme.NeonPurple
import com.ahmad.wordquest.ui.theme.NeonRed
import com.ahmad.wordquest.ui.theme.TextPrimary
import com.ahmad.wordquest.ui.theme.TextSecondary

private data class QuizQuestion(
    val word: WordItem,
    val options: List<String>,
    val correctIndex: Int
)

private fun buildQuiz(count: Int = 10): List<QuizQuestion> {
    val allWords = topics.flatMap { it.words }
    val chosen = allWords.shuffled().take(count)
    return chosen.map { word ->
        val wrongOptions = allWords.filter { it.persian != word.persian }
            .map { it.persian }
            .shuffled()
            .take(3)
        val options = (wrongOptions + word.persian).shuffled()
        QuizQuestion(word, options, options.indexOf(word.persian))
    }
}

@Composable
fun QuizScreen(navController: NavController) {
    val questions = remember { buildQuiz() }
    var currentIndex by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var finished by remember { mutableStateOf(false) }

    NeonBackground {
        if (finished) {
            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                AnimatedVisibility(visible = true, enter = scaleIn(spring(dampingRatio = 0.5f)) + fadeIn()) {
                    Text("امتیاز تو: $score از ${questions.size}", fontSize = 26.sp, color = TextPrimary)
                }
                GlowButton(
                    text = "دوباره بازی کن",
                    gradientColors = listOf(NeonCyan, NeonGreen),
                    modifier = Modifier.fillMaxWidth().padding(top = 24.dp)
                ) {
                    currentIndex = 0
                    score = 0
                    selectedOption = null
                    finished = false
                }
                GlowButton(
                    text = "بازگشت به منو",
                    gradientColors = listOf(NeonMagenta, NeonPurple),
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
                ) { navController.popBackStack() }
            }
            return@NeonBackground
        }

        val question = questions[currentIndex]

        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("سوال ${currentIndex + 1} از ${questions.size}", fontSize = 15.sp, color = TextSecondary)
            Text(
                "معنی این کلمه چیه؟",
                fontSize = 17.sp,
                color = TextPrimary,
                modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
            )
            Text(question.word.english, fontSize = 30.sp, color = NeonCyan, modifier = Modifier.padding(bottom = 28.dp))

            question.options.forEachIndexed { i, option ->
                val isSelected = selectedOption != null
                val borderColors = when {
                    !isSelected -> listOf(NeonCyan, NeonPurple)
                    i == question.correctIndex -> listOf(NeonGreen, NeonGreen)
                    i == selectedOption -> listOf(NeonRed, NeonRed)
                    else -> listOf(NeonCyan, NeonPurple)
                }
                val optionScale by animateFloatAsState(
                    targetValue = if (isSelected && (i == question.correctIndex || i == selectedOption)) 1.03f else 1f,
                    animationSpec = spring(dampingRatio = 0.4f),
                    label = "optScale"
                )
                GlowCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp)
                        .scale(optionScale)
                        .clickable {
                            if (selectedOption == null) {
                                selectedOption = i
                                if (i == question.correctIndex) score += 1
                            }
                        },
                    borderColors = borderColors
                ) {
                    Text(option, modifier = Modifier.padding(16.dp), fontSize = 16.sp, color = TextPrimary)
                }
            }

            AnimatedVisibility(visible = selectedOption != null, enter = fadeIn() + scaleIn()) {
                GlowButton(
                    text = if (currentIndex < questions.size - 1) "سوال بعدی" else "پایان بازی",
                    gradientColors = listOf(NeonCyan, NeonGreen),
                    modifier = Modifier.fillMaxWidth().padding(top = 20.dp)
                ) {
                    if (currentIndex < questions.size - 1) {
                        currentIndex += 1
                        selectedOption = null
                    } else {
                        finished = true
                    }
                }
            }
        }
    }
}
