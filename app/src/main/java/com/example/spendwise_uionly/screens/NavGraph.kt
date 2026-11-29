package com.example.spendwise_uionly.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

object Routes {
    const val WELCOME = "welcome"
    const val LOGON = "logon"
    const val MY_SCREEN = "myscreen"
}

@Composable
fun NavGraph(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = Routes.WELCOME
    ) {
        composable(Routes.WELCOME) {
            WelcomeScr(
                navController = navController,
                onGetStartedClick = {
                    navController.navigate(Routes.LOGON)
                }
            )
        }
        composable(Routes.LOGON) {
            Logon(
                navController = navController,
                onLoginClick = {
                    navController.navigate(Routes.MY_SCREEN)
                }
            )
        }
        composable(Routes.MY_SCREEN) {
            MyScreen(navController = navController)
        }
    }
}
