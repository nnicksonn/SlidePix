package com.example.slidepixapp.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import com.example.slidepixapp.ui.screen.AdminScreen
import com.example.slidepixapp.ui.screen.HomeScreen
import com.example.slidepixapp.ui.screen.LoginScreen
import com.example.slidepixapp.ui.screen.ProfileScreen
import com.example.slidepixapp.ui.screen.RegisterScreen
import com.example.slidepixapp.ui.screen.SlideScreen
import com.example.slidepixapp.ui.screen.WelcomeScreen




@Composable
fun AppNavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = Routes.Home.route
    ) {
        composable(Routes.Welcome.route) { WelcomeScreen(navController) }
        composable(Routes.Login.route) { LoginScreen(navController) }
        composable(Routes.Register.route) { RegisterScreen(navController) }
        composable(Routes.Home.route) { HomeScreen(navController) }
        composable(Routes.Slide.route) { SlideScreen(navController) }
        composable(Routes.Profile.route) { ProfileScreen(navController) }
        composable(Routes.Admin.route) { AdminScreen(navController) }
    }
}

