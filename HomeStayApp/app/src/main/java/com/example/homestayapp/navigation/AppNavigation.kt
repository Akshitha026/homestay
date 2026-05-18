package com.example.homestayapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.homestayapp.screens.HomeScreen
import com.example.homestayapp.screens.ProfileScreen
import com.example.homestayapp.screens.MenuScreen
import com.example.homestayapp.screens.InquiryScreen
import com.example.homestayapp.screens.GuideScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            HomeScreen(navController)
        }

        composable("profile") {
            ProfileScreen()
        }

        composable("menu") {
            MenuScreen()
        }

        composable("inquiry") {
            InquiryScreen()
        }

        composable("guide") {
            GuideScreen()
        }
    }
}