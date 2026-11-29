package com.example.spendwise_uionly.screens

import kotlinx.serialization.Serializable

@Serializable
sealed interface MyNavRoutes{
    @Serializable
    data object WelcomeScr:MyNavRoutes
    @Serializable
    data object Logon:MyNavRoutes
    @Serializable
    data object MyScreen: MyNavRoutes
}