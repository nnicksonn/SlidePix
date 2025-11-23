package com.example.slidepixapp.navigation

sealed class Routes(val route: String) {
    object Welcome : Routes("welcome")
    object Home : Routes("home")
    object Login : Routes("login")
    object Register : Routes("register")
    object Profile : Routes("profile")
    object Slide : Routes("slide")
    object Admin : Routes("admin")

}
