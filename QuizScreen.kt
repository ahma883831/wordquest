package com.ahmad.wordquest.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ahmad.wordquest.data.WordItem
import com.ahmad.wordquest.data.topics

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

    if (finished) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("امتیاز تو: $score از ${questions.size}", fontSize = 24.sp)
            Button(
                onClick = {
                    currentIndex = 0
                    score = 0
                    selectedOption = null
                    finished = false
                },
                modifier = Modifier.padding(top = 16.dp)
            ) { Text("دوباره بازی کن") }
            Button(onClick = { navController.popBackStack() }, modifier = Modifier.padding(top = 8.dp)) {
                Text("بازگشت به منو")
            }
        }
        return
    }

    val question = questions[currentIndex]

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("سوال ${currentIndex + 1} از ${questions.size}", fontSize = 16.sp)
        Text(
            "معنی این کلمه چیه؟",
            fontSize = 18.sp,
            modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
        )
        Text(question.word.english, fontSize = 28.sp, modifier = Modifier.padding(bottom = 24.dp))

        question.options.forEachIndexed { i, option ->
            val isSelected = selectedOption != null
            val bgColor = when {
                !isSelected -> ButtonDefaults.buttonColors().containerColor
                i == question.correctIndex -> Color(0xFF4CAF50)
                i == selectedOption -> Color(0xFFF44336)
                else -> ButtonDefaults.buttonColors().containerColor
            }
            Button(
                onClick = {
                    if (selectedOption == null) {
                        selectedOption = i
                        if (i == question.correctIndex) score += 1
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = bgColor),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .padding(vertical = 4.dp)
            ) {
                Text(option)
            }
        }

        if (selectedOption != null) {
            Button(
                onClick = {
                    if (currentIndex < questions.size - 1) {
                        currentIndex += 1
                        selectedOption = null
                    } else {
                        finished = true
                    }
                },
                modifier = Modifier.padding(top = 20.dp)
            ) {
                Text(if (currentIndex < questions.size - 1) "سوال بعدی" else "پایان بازی")
            }
        }
    }
}
