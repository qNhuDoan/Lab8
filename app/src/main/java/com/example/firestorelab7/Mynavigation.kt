package com.example.firestorelab7

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.firestorelab7.ui.theme.HomeScreen
import com.example.firestorelab7.ui.theme.SignUp
import com.example.firestorelab7.ui.theme.SignIn

@Composable
fun Mynavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Signin.route
    ) {
        composable(Screen.Signin.route) {
            SignIn(navController)
        }
        composable(Screen.Signup.route) {
            SignUp(navController)
        }
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }
    }
}
