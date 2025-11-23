package com.example.slidepixapp.ui.screen

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField

@Composable
fun ProfileScreen(navController: NavController) {

    var name by remember { mutableStateOf("Usuario") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nombre de usuario") }
        )

        Spacer(Modifier.height(20.dp))

        Button(onClick = {}) {
            Text("Guardar cambios")
        }
    }
}