package com.ahmad.wordquest.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ahmad.wordquest.data.topics

@Composable
fun AdventureScreen(navController: NavController) {
    var topicIndex by remember { mutableIntStateOf(0) }
    var selectedChoice by remember { mutableStateOf<Int?>(null) }
    var correctCount by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }

    if (finished) {
        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("داستان تموم شد!", fontSize = 24.sp)
            Text("جواب‌های درست: $correctCount از ${topics.size}", fontSize = 18.sp, modifier = Modifier.padding(top = 8.dp))
            Button(
                onClick = {
                    topicIndex = 0
                    selectedChoice = null
                    correctCount = 0
                    finished = false
                },
                modifier = Modifier.padding(top = 16.dp)
            ) { Text("از اول شروع کن") }
            Button(onClick = { navController.popBackStack() }, modifier = Modifier.padding(top = 8.dp)) {
                Text("بازگشت به منو")
            }
        }
        return
    }

    val topic = topics[topicIndex]

    Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
        Text("مرحله ${topicIndex + 1} از ${topics.size} — ${topic.title}", fontSize = 15.sp)

        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                topic.storyPrompt,
                fontSize = 18.sp,
                textAlign = TextAlign.Right,
                modifier = Modifier.padding(16.dp)
            )
        }

        Text("جواب درست رو انتخاب کن:", fontSize = 15.sp, modifier = Modifier.padding(bottom = 8.dp))

        LazyColumn {
            items(topic.storyChoices) { choice ->
                val idx = topic.storyChoices.indexOf(choice)
                val isSelected = selectedChoice != null
                val bgColor = when {
                    !isSelected -> ButtonDefaults.buttonColors().containerColor
                    choice.isCorrect -> Color(0xFF4CAF50)
                    idx == selectedChoice -> Color(0xFFF44336)
                    else -> ButtonDefaults.buttonColors().containerColor
                }
                Button(
                    onClick = {
                        if (selectedChoice == null) {
                            selectedChoice = idx
                            if (choice.isCorrect) correctCount += 1
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = bgColor),
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(choice.englishText)
                        Text(choice.persianText, fontSize = 12.sp)
                    }
                }
            }
        }

        if (selectedChoice != null) {
            Button(
                onClick = {
                    if (topicIndex < topics.size - 1) {
                        topicIndex += 1
                        selectedChoice = null
                    } else {
                        finished = true
                    }
                },
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
            ) {
                Text(if (topicIndex < topics.size - 1) "ادامه داستان" else "پایان")
            }
        }
    }
}
