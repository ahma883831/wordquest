package com.ahmad.wordquest.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ahmad.wordquest.data.topics
import com.ahmad.wordquest.ui.components.GlowButton
import com.ahmad.wordquest.ui.components.GlowCard
import com.ahmad.wordquest.ui.components.NeonBackground
import com.ahmad.wordquest.ui.theme.NeonCyan
import com.ahmad.wordquest.ui.theme.NeonGreen
import com.ahmad.wordquest.ui.theme.NeonMagenta
import com.ahmad.wordquest.ui.theme.NeonPurple
import com.ahmad.wordquest.ui.theme.TextPrimary
import com.ahmad.wordquest.ui.theme.TextSecondary

@Composable
fun FlashcardScreen(navController: NavController) {
    var selectedTopicId by remember { mutableStateOf<Int?>(null) }

    NeonBackground {
        if (selectedTopicId == null) {
            Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
                Text(
                    "یک موضوع انتخاب کن",
                    fontSize = 24.sp,
                    color = TextPrimary,
                    modifier = Modifier.padding(bottom = 16.dp, top = 8.dp)
                )
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(topics) { topic ->
                        GlowCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedTopicId = topic.id },
                            borderColors = listOf(NeonCyan, NeonPurple)
                        ) {
                            Text(
                                "${topic.id}. ${topic.title}",
                                modifier = Modifier.padding(18.dp),
                                fontSize = 16.sp,
                                color = TextPrimary
                            )
                        }
                    }
                }
                GlowButton(
                    text = "بازگشت",
                    gradientColors = listOf(NeonMagenta, NeonPurple),
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp)
                ) { navController.popBackStack() }
            }
        } else {
            val topic = topics.first { it.id == selectedTopicId }
            var index by remember { mutableIntStateOf(0) }
            var showEnglish by remember { mutableStateOf(true) }
            val word = topic.words[index]

            val rotation by animateFloatAsState(
                targetValue = if (showEnglish) 0f else 180f,
                animationSpec = tween(400),
                label = "flip"
            )

            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(topic.title, fontSize = 18.sp, color = TextSecondary, modifier = Modifier.padding(bottom = 16.dp))

                GlowCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clickable { showEnglish = !showEnglish },
                    borderColors = listOf(NeonCyan, NeonMagenta, NeonPurple)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer {
                                rotationY = rotation
                                cameraDistance = 12f * density
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        val displayText = if (rotation <= 90f) word.english else word.persian
                        Text(
                            text = displayText,
                            fontSize = 26.sp,
                            color = TextPrimary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .padding(16.dp)
                                .graphicsLayer { rotationY = if (rotation > 90f) 180f else 0f }
                        )
                    }
                }
                Text(
                    "(برای دیدن ترجمه لمس کن)",
                    fontSize = 13.sp,
                    color = TextSecondary,
                    modifier = Modifier.padding(top = 10.dp, bottom = 28.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    GlowButton(
                        text = "قبلی",
                        gradientColors = listOf(NeonPurple, NeonMagenta),
                        modifier = Modifier.weight(1f).height(48.dp)
                    ) {
                        if (index > 0) {
                            index -= 1
                            showEnglish = true
                        }
                    }
                    GlowButton(
                        text = if (index < topic.words.size - 1) "بعدی" else "پایان",
                        gradientColors = listOf(NeonCyan, NeonGreen),
                        modifier = Modifier.weight(1f).height(48.dp)
                    ) {
                        if (index < topic.words.size - 1) {
                            index += 1
                            showEnglish = true
                        } else {
                            selectedTopicId = null
                        }
                    }
                }

                Text(
                    "${index + 1} / ${topic.words.size}",
                    color = TextSecondary,
                    modifier = Modifier.padding(top = 20.dp)
                )

                GlowButton(
                    text = "انتخاب موضوع دیگه",
                    gradientColors = listOf(NeonMagenta, NeonPurple),
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
                ) { selectedTopicId = null }
            }
        }
    }
}
