package com.example.slidepixapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.slidepixapp.navigation.AppNavGraph
import com.example.slidepixapp.ui.theme.SlidePixAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SlidePixAppTheme {
                val navController = rememberNavController()
                AppNavGraph(navController)
            }
        }
    }
}
