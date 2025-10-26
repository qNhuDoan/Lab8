package com.example.firestorelab7.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.material.TopAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.firestorelab7.Screen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun HomeScreen(navController: NavController) {
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                backgroundColor = greenColor,
                title = {
                    Text(
                        text = "GFG",
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        color = Color.White
                    )
                }
            )
        }
    ) { innerPadding ->
        Text(
            modifier = Modifier.padding(innerPadding),
            text = "Them du lieu."
        )
        FirebaseUI(LocalContext.current)
    }

    val firebaseAuth = FirebaseAuth.getInstance()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        FirebaseUI(context)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            firebaseAuth.signOut()
            navController.navigate(Screen.Signin.route) {
                popUpTo(Screen.Home.route) { inclusive = true }
            }
        }) {
            Text("Sign Out")
        }
    }
}
