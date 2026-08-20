package com.ahmad.wordquest.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.draw.scale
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
import com.ahmad.wordquest.ui.theme.NeonRed
import com.ahmad.wordquest.ui.theme.TextPrimary
import com.ahmad.wordquest.ui.theme.TextSecondary

@Composable
fun AdventureScreen(navController: NavController) {
    var topicIndex by remember { mutableIntStateOf(0) }
    var selectedChoice by remember { mutableStateOf<Int?>(null) }
    var correctCount by remember { mutableIntStateOf(0) }
    var finished by remember { mutableStateOf(false) }

    NeonBackground {
        if (finished) {
            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("داستان تموم شد!", fontSize = 26.sp, color = TextPrimary)
                Text(
                    "جواب‌های درست: $correctCount از ${topics.size}",
                    fontSize = 18.sp,
                    color = TextSecondary,
                    modifier = Modifier.padding(top = 8.dp)
                )
                GlowButton(
                    text = "از اول شروع کن",
                    gradientColors = listOf(NeonCyan, NeonGreen),
                    modifier = Modifier.fillMaxWidth().padding(top = 24.dp)
                ) {
                    topicIndex = 0
                    selectedChoice = null
                    correctCount = 0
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

        val topic = topics[topicIndex]

        Column(modifier = Modifier.fillMaxSize().padding(24.dp)) {
            Text(
                "مرحله ${topicIndex + 1} از ${topics.size} — ${topic.title}",
                fontSize = 14.sp,
                color = TextSecondary
            )

            AnimatedContent(
                targetState = topicIndex,
                transitionSpec = {
                    (slideInVertically { it / 4 } + fadeIn()) togetherWith fadeOut()
                },
                label = "storyCard"
            ) { _ ->
                GlowCard(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                    borderColors = listOf(NeonCyan, NeonMagenta, NeonPurple)
                ) {
                    Text(
                        topic.storyPrompt,
                        fontSize = 18.sp,
                        color = TextPrimary,
                        textAlign = TextAlign.Right,
                        modifier = Modifier.padding(18.dp)
                    )
                }
            }

            Text("جواب درست رو انتخاب کن:", fontSize = 15.sp, color = TextSecondary, modifier = Modifier.padding(bottom = 10.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(topic.storyChoices) { choice ->
                    val idx = topic.storyChoices.indexOf(choice)
                    val isSelected = selectedChoice != null
                    val borderColors = when {
                        !isSelected -> listOf(NeonCyan, NeonPurple)
                        choice.isCorrect -> listOf(NeonGreen, NeonGreen)
                        idx == selectedChoice -> listOf(NeonRed, NeonRed)
                        else -> listOf(NeonCyan, NeonPurple)
                    }
                    val choiceScale by animateFloatAsState(
                        targetValue = if (isSelected && (choice.isCorrect || idx == selectedChoice)) 1.02f else 1f,
                        animationSpec = spring(dampingRatio = 0.4f),
                        label = "choiceScale"
                    )
                    GlowCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .scale(choiceScale)
                            .clickable {
                                if (selectedChoice == null) {
                                    selectedChoice = idx
                                    if (choice.isCorrect) correctCount += 1
                                }
                            },
                        borderColors = borderColors
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(choice.englishText, color = TextPrimary, fontSize = 15.sp)
                            Text(choice.persianText, color = TextSecondary, fontSize = 12.sp)
                        }
                    }
                }
            }

            AnimatedVisibility(visible = selectedChoice != null, enter = fadeIn() + scaleIn()) {
                GlowButton(
                    text = if (topicIndex < topics.size - 1) "ادامه داستان" else "پایان",
                    gradientColors = listOf(NeonCyan, NeonGreen),
                    modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
                ) {
                    if (topicIndex < topics.size - 1) {
                        topicIndex += 1
                        selectedChoice = null
                    } else {
                        finished = true
                    }
                }
            }
        }
    }
}
