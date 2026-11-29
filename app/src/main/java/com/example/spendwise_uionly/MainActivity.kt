package com.example.spendwise_uionly

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.spendwise_uionly.screens.NavGraph
import com.example.spendwise_uionly.ui.theme.SpendWiseUIOnlyTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SpendWiseUIOnlyTheme {
                NavGraph()
            }
        }
    }
}
