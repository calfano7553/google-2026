package com.example.myapp2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute


@Composable

fun navgraphics() {
    val navController = rememberNavController()
    NavHost(
        navController= navController,
        startDestination = mynavfile.LoginScreen
    ){
        composable<mynavfile.HomeScreen> {
            Homescreen(navController)

        }
        composable<mynavfile.LoginScreen>{
            Loginscreen(navController)

        }
        composable<mynavfile.WellcomeScreen> {backstackentry ->
            val data = backstackentry.toRoute<mynavfile.WellcomeScreen>()
             Wellcomescreen(data.myname,navController)


        }
        composable < mynavfile.Google>{backstackentry ->
            val data = backstackentry.toRoute<mynavfile.Google>()
            googe(data.details,navController)
        }



    }

}