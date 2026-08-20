package com.ahmad.wordquest.ui

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.ahmad.wordquest.ui.components.GlowButton
import com.ahmad.wordquest.ui.components.NeonBackground
import com.ahmad.wordquest.ui.theme.NeonCyan
import com.ahmad.wordquest.ui.theme.NeonGreen
import com.ahmad.wordquest.ui.theme.NeonMagenta
import com.ahmad.wordquest.ui.theme.NeonPurple
import com.ahmad.wordquest.ui.theme.TextSecondary

@Composable
fun HomeScreen(navController: NavController) {
    val infiniteTransition = rememberInfiniteTransition(label = "logoPulse")
    val glowAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(6000, easing = LinearEasing)),
        label = "angle"
    )

    NeonBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "WordQuest",
                fontSize = 44.sp,
                fontWeight = FontWeight.ExtraBold,
                style = TextStyle(
                    brush = Brush.linearGradient(listOf(NeonCyan, NeonMagenta, NeonPurple))
                ),
                textAlign = TextAlign.Center
            )
            Text(
                text = "بازی یادگیری انگلیسی",
                fontSize = 16.sp,
                color = TextSecondary,
                modifier = Modifier.padding(top = 4.dp, bottom = 40.dp)
            )

            GlowButton(
                text = "فلش‌کارت",
                gradientColors = listOf(NeonCyan, NeonPurple),
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
            ) { navController.navigate("flashcards") }

            GlowButton(
                text = "کوییز",
                gradientColors = listOf(NeonMagenta, NeonPurple),
                modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp)
            ) { navController.navigate("quiz") }

            GlowButton(
                text = "ماجراجویی",
                gradientColors = listOf(NeonGreen, NeonCyan),
                modifier = Modifier.fillMaxWidth()
            ) { navController.navigate("adventure") }
        }
    }
}
