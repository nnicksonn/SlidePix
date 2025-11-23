package com.example.slidepixapp.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation.NavController
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AdminScreen(navController: NavController) {

    var comments = remember {
        mutableStateListOf("Buen perrito", "Muy bonito", "Comentario raro", "Me gusta")
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp)
    ) {
        Text("Administrador de Comentarios", fontSize = 22.sp)

        Spacer(Modifier.height(20.dp))

        comments.forEach { comment ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(comment)
                TextButton(onClick = { comments.remove(comment) }) {
                    Text("Eliminar")
                }
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}