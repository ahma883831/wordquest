package com.ahmad.wordquest.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ahmad.wordquest.data.topics

@Composable
fun FlashcardScreen(navController: NavController) {
    var selectedTopicId by remember { mutableStateOf<Int?>(null) }

    if (selectedTopicId == null) {
        // Topic picker
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text("یک موضوع انتخاب کن", fontSize = 22.sp, modifier = Modifier.padding(bottom = 12.dp))
            LazyColumn {
                items(topics) { topic ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable { selectedTopicId = topic.id },
                    ) {
                        Text(
                            "${topic.id}. ${topic.title}",
                            modifier = Modifier.padding(16.dp),
                            fontSize = 16.sp
                        )
                    }
                }
            }
            Button(onClick = { navController.popBackStack() }, modifier = Modifier.padding(top = 12.dp)) {
                Text("بازگشت")
            }
        }
    } else {
        val topic = topics.first { it.id == selectedTopicId }
        var index by remember { mutableIntStateOf(0) }
        var showEnglish by remember { mutableStateOf(true) }
        val word = topic.words[index]

        Column(
            modifier = Modifier.fillMaxSize().padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(topic.title, fontSize = 18.sp, modifier = Modifier.padding(bottom = 16.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clickable { showEnglish = !showEnglish },
                shape = RoundedCornerShape(16.dp)
            ) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = if (showEnglish) word.english else word.persian,
                        fontSize = 26.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
            Text(
                "(برای دیدن ترجمه لمس کن)",
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 8.dp, bottom = 24.dp)
            )

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = {
                    if (index > 0) {
                        index -= 1
                        showEnglish = true
                    }
                }) { Text("قبلی") }

                Button(onClick = {
                    if (index < topic.words.size - 1) {
                        index += 1
                        showEnglish = true
                    } else {
                        selectedTopicId = null
                    }
                }) { Text(if (index < topic.words.size - 1) "بعدی" else "پایان") }
            }

            Text("${index + 1} / ${topic.words.size}", modifier = Modifier.padding(top = 16.dp))

            Button(onClick = { selectedTopicId = null }, modifier = Modifier.padding(top = 16.dp)) {
                Text("انتخاب موضوع دیگه")
            }
        }
    }
}
