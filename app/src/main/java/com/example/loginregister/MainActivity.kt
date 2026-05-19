package com.example.loginregister

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.loginregister.ui.theme.LoginregisterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginregisterTheme {

                var currentScreen by remember { mutableStateOf("login") }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        when (currentScreen) {
                            "login" -> LoginScreen(
                                onNavigateToRegister = { currentScreen = "register" },
                                onLoginSuccess = { 

                                }
                            )
                            "register" -> RegisterScreen(
                                onNavigateToLogin = { currentScreen = "login" },
                                onRegisterSuccess = { 

                                    currentScreen = "login" 
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
