package com.example.slidepixapp.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun WelcomeScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text("Bienvenido a SlidePix", fontSize = 28.sp)

        Spacer(modifier = Modifier.height(40.dp))

        Button(onClick = { navController.navigate("login") }) {
            Text("Iniciar Sesión")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { navController.navigate("register") }) {
            Text("Registrarse")
        }
    }
}
