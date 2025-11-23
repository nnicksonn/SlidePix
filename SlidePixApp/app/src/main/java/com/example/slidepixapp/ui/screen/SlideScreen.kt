package com.example.slidepixapp.ui.screen

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.slidepixapp.ui.viewmodel.SlideViewModel

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.offset
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun SlideScreen(
    navController: NavController,
    vm: SlideViewModel = viewModel()
) {
    val users = vm.users

    // Cargar usuarios de la API al entrar
    LaunchedEffect(Unit) {
        vm.loadUsers()
    }

    if (users.isEmpty()) {
        Text("Cargando usuarios...")
    } else {
        val user = users[0]

        // Animación horizontal de la tarjeta
        val offsetX = remember { Animatable(0f) }
        val scope = rememberCoroutineScope()

        Box(
            modifier = Modifier
                .fillMaxSize()
                .offset { IntOffset(offsetX.value.roundToInt(), 0) }
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDrag = { change, dragAmount ->
                            change.consume()
                            scope.launch {
                                offsetX.animateTo(
                                    offsetX.value + dragAmount.x,
                                    tween(0)
                                )
                            }
                        },
                        onDragEnd = {
                            when {
                                offsetX.value > 300f -> {  // LIKE
                                    scope.launch {
                                        offsetX.animateTo(1000f, tween(300))
                                        vm.nextUser()
                                        offsetX.animateTo(0f, tween(0))
                                    }
                                }

                                offsetX.value < -300f -> { // NO LIKE
                                    scope.launch {
                                        offsetX.animateTo(-1000f, tween(300))
                                        vm.nextUser()
                                        offsetX.animateTo(0f, tween(0))
                                    }
                                }

                                else -> { // Volver al centro
                                    scope.launch {
                                        offsetX.animateTo(0f, tween(300))
                                    }
                                }
                            }
                        }
                    )
                }
        ) {
            // Tarjeta estilo Tinder
            Column(
                modifier = Modifier
                    .padding(20.dp)
                    .fillMaxWidth()
                    .shadow(10.dp, RoundedCornerShape(20.dp))
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.White)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AsyncImage(
                    model = user.picture.large,
                    contentDescription = "Foto usuario",
                    modifier = Modifier
                        .size(300.dp)
                        .clip(RoundedCornerShape(20.dp))
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "${user.name.first} ${user.name.last}",
                    fontSize = 26.sp,
                    color = Color.Black
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("no m gusta", fontSize = 10.sp)
                    Text("m gusta", fontSize = 10.sp)
                }
            }
        }
    }
}
