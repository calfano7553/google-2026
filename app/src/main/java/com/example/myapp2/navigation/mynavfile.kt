package com.example.myapp2.navigation

import androidx.navigation.NavHostController
import kotlinx.serialization.Serializable

@Serializable
sealed class mynavfile {
    @Serializable
    object LoginScreen : mynavfile()
    @Serializable
    object HomeScreen : mynavfile()
    @Serializable
    data class WellcomeScreen(var myname: String )
    @Serializable
    data class Google(var details: String)
}

