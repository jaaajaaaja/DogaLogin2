package com.example.dogalogin.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.dogalogin.ui.screens.LoginScreen
import com.example.dogalogin.ui.screens.WelcomeScreen
import com.example.dogalogin.data.UserRepository
import com.example.dogalogin.ui.screens.HabbitsScreen
import com.example.dogalogin.ui.screens.SettingsScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val context = LocalContext.current

    val user = UserRepository.loadUser(context)
    val remembered =  UserRepository.isRemembered(context)
    val startDestination =
        if(user != null && remembered) "welcome/${user.name}" else "login"

    NavHost(navController, startDestination = startDestination) {
        composable("login"){ LoginScreen(navController)}
        composable("welcome/{name}") {backStackEntry -> val name = backStackEntry.arguments?.getString("name") ?: ""
            WelcomeScreen(navController, name) }
        composable("habbits") { HabbitsScreen(navController) }
        composable("settings") { SettingsScreen(navController) }
    }
}