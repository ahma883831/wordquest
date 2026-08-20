package com.ahmad.wordquest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ahmad.wordquest.ui.AdventureScreen
import com.ahmad.wordquest.ui.FlashcardScreen
import com.ahmad.wordquest.ui.HomeScreen
import com.ahmad.wordquest.ui.QuizScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = "home") {
                        composable("home") { HomeScreen(navController) }
                        composable("flashcards") { FlashcardScreen(navController) }
                        composable("quiz") { QuizScreen(navController) }
                        composable("adventure") { AdventureScreen(navController) }
                    }
                }
            }
        }
    }
}
