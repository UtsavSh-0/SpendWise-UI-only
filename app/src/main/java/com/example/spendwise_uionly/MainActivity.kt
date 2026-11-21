package com.example.spendwise_uionly

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.spendwise_uionly.screens.MyScreen
import com.example.spendwise_uionly.screens.Logon
import com.example.spendwise_uionly.screens.WelcomeScr
import com.example.spendwise_uionly.ui.theme.SpendWiseUIOnlyTheme

enum class Screen {
    WELCOME,
    LOGIN,
    HOME
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpendWiseUIOnlyTheme {
                var currentScreen by remember { mutableStateOf(Screen.WELCOME) }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        when (currentScreen) {
                            Screen.WELCOME -> WelcomeScr(
                                onGetStartedClick = { currentScreen = Screen.LOGIN }
                            )
                            Screen.LOGIN -> Logon(
                                onLoginClick = { currentScreen = Screen.HOME }
                            )
                            Screen.HOME -> MyScreen()
                        }
                    }
                }
            }
        }
    }
}

