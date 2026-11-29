package com.example.spendwise_uionly.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController


@Composable
fun MyScreen(navController: NavHostController) {
    Scaffold(
        modifier = Modifier,
        topBar = { AppTopBar() },
        bottomBar = { AppBottomBar() },
        floatingActionButton = { FAB() }
    ) { innerPadding ->
        loginsc(modifier = Modifier.padding(innerPadding))
    }
}
