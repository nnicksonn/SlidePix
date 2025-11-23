package com.example.slidepixapp.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(onClick = { navController.navigate("slide") }) {
            Text("Ir a SlidePix")
        }
        Button(onClick = { navController.navigate("profile") }) {
            Text("Perfil")
        }
        Button(onClick = { navController.navigate("admin") }) {
            Text("Administrador")
        }
    }
}
