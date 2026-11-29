package com.example.spendwise_uionly.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavGraph(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = MyNavRoutes.WelcomeScr
    ) {
        composable<MyNavRoutes.WelcomeScr> {
            WelcomeScr(
                navController = navController,
                onGetStartedClick = {
                    navController.navigate(MyNavRoutes.Logon)
                }
            )
        }
        composable<MyNavRoutes.Logon> {
            Logon(
                navController = navController,
                onLoginClick = {
                    navController.navigate(MyNavRoutes.MyScreen)
                }
            )
        }
        composable<MyNavRoutes.MyScreen> {
            MyScreen(navController = navController)
        }
    }
}
