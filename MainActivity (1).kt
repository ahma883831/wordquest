package com.ahmad.wordquest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ahmad.wordquest.ui.AdventureScreen
import com.ahmad.wordquest.ui.FlashcardScreen
import com.ahmad.wordquest.ui.HomeScreen
import com.ahmad.wordquest.ui.QuizScreen
import com.ahmad.wordquest.ui.theme.WordQuestTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WordQuestTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "home",
                    modifier = Modifier.fillMaxSize(),
                    enterTransition = {
                        slideInHorizontally(initialOffsetX = { it / 3 }) + fadeIn(animationSpec = androidx.compose.animation.core.tween(350))
                    },
                    exitTransition = {
                        slideOutHorizontally(targetOffsetX = { -it / 3 }) + fadeOut(animationSpec = androidx.compose.animation.core.tween(250))
                    },
                    popEnterTransition = {
                        slideInHorizontally(initialOffsetX = { -it / 3 }) + fadeIn(animationSpec = androidx.compose.animation.core.tween(350))
                    },
                    popExitTransition = {
                        slideOutHorizontally(targetOffsetX = { it / 3 }) + fadeOut(animationSpec = androidx.compose.animation.core.tween(250))
                    }
                ) {
                    composable("home") { HomeScreen(navController) }
                    composable("flashcards") { FlashcardScreen(navController) }
                    composable("quiz") { QuizScreen(navController) }
                    composable("adventure") { AdventureScreen(navController) }
                }
            }
        }
    }
}
