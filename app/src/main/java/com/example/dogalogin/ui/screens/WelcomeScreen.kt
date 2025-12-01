package com.example.dogalogin.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.dogalogin.data.UserRepository

@Composable
fun WelcomeScreen(navcontroller: NavController, name: String) {
    val context = LocalContext.current
    var visible by remember { mutableStateOf(false) }
    val remembered =  UserRepository.isRemembered(context)
    var name = "Ismeretlen felhasználó"
    val user = UserRepository.loadUser(context)

    if(remembered){
        name = user!!.name
    }

    LaunchedEffect(Unit) {
        visible = true
    }

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row() {
                AnimatedVisibility(visible = visible) {
                    Text("Bejelentkezve: ${name}", style = MaterialTheme.typography.headlineSmall)
                }
            }

            Spacer(Modifier.height(8.dp))

            Text("Sikeresen bejelentkezett!", style = MaterialTheme.typography.bodyLarge)

            Spacer(Modifier.height(8.dp))

            Button(onClick = {
                navcontroller.navigate("habbits")
            })  { Text("Szokás hozzáadása") }

            Button(onClick = {
                navcontroller.navigate("settings")
            })  { Text("Beállítások") }

            Button(onClick = {
                UserRepository.setRememberMe(context,false)
                navcontroller.navigate("login") {
                    popUpTo("welcome/{name}"){
                        inclusive = true
                    }
                }
            }) { Text("Kijelentkezés") }
        }
    }
}