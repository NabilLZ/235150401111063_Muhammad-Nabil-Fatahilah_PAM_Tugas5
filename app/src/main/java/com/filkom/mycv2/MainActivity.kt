// Pastikan package sesuai dengan proyek Anda
package com.filkom.mycv2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.filkom.mycv2.screen.DetailScreen
import com.filkom.mycv2.screen.LoginScreen
import com.filkom.mycv2.screen.RegistrationScreen
import com.filkom.mycv2.ui.theme.MyCV2Theme

// "Database" sementara untuk menyimpan data pengguna
var registeredEmail by mutableStateOf<String?>(null)
var registeredPassword by mutableStateOf<String?>(null)
var registeredNim by mutableStateOf<String?>(null)
var registeredNama by mutableStateOf<String?>(null)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyCV2Theme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "login_screen") {
        composable("login_screen") {
            LoginScreen(navController = navController)
        }
        composable("registration_screen") {
            // Pastikan nama fungsi ini cocok dengan yang ada di DaftarScreen.kt
            RegistrationScreen(navController = navController)
        }
        composable(
            route = "detail_screen/{nim}/{nama}/{email}",
            arguments = listOf(
                navArgument("nim") { type = NavType.StringType },
                navArgument("nama") { type = NavType.StringType },
                navArgument("email") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val nim = backStackEntry.arguments?.getString("nim") ?: "N/A"
            val nama = backStackEntry.arguments?.getString("nama") ?: "N/A"
            val email = backStackEntry.arguments?.getString("email") ?: "N/A"
            DetailScreen(navController = navController, nim = nim, nama = nama, email = email)
        }
    }
}