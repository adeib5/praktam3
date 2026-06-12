package com.example.praktam3.ui.view

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash_screen"
    ) {
        composable("splash_screen") {
            SplashScreen(onNavigateToLogin = {
                navController.navigate("login_screen") {
                    popUpTo("splash_screen") { inclusive = true }
                }
            })
        }
        composable(
            route = "login_screen",
            enterTransition = { slideIntoContainer(AnimatedContentTransitionScope.SlideDirection.Up, tween(600)) }
        ) {
            LoginActivity(onLoginSuccess = {
                navController.navigate("game_screen") {
                    popUpTo("login_screen") { inclusive = true }
                }
            })
        }
        composable("game_screen") {
            DashboardActivity(
                onNavigateToCommunity = { game ->
                    val encodedImageUrl = URLEncoder.encode(game.imageUrl ?: "", StandardCharsets.UTF_8.toString())
                    val encodedNama = URLEncoder.encode(game.nama ?: "", StandardCharsets.UTF_8.toString())
                    val encodedGenre = URLEncoder.encode(game.genre ?: "", StandardCharsets.UTF_8.toString())
                    val encodedDeveloper = URLEncoder.encode(game.developer ?: "", StandardCharsets.UTF_8.toString())
                    val encodedDeskripsi = URLEncoder.encode(game.deskripsi ?: "", StandardCharsets.UTF_8.toString())
                    
                    navController.navigate("community_screen/$encodedNama/$encodedImageUrl/$encodedGenre/$encodedDeveloper/$encodedDeskripsi")
                }
            )
        }
        composable(
            route = "community_screen/{nama}/{imageUrl}/{genre}/{developer}/{deskripsi}",
            arguments = listOf(
                navArgument("nama") { type = NavType.StringType },
                navArgument("imageUrl") { type = NavType.StringType },
                navArgument("genre") { type = NavType.StringType },
                navArgument("developer") { type = NavType.StringType },
                navArgument("deskripsi") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val nama = URLDecoder.decode(backStackEntry.arguments?.getString("nama") ?: "", StandardCharsets.UTF_8.toString())
            val imageUrl = URLDecoder.decode(backStackEntry.arguments?.getString("imageUrl") ?: "", StandardCharsets.UTF_8.toString())
            val genre = URLDecoder.decode(backStackEntry.arguments?.getString("genre") ?: "", StandardCharsets.UTF_8.toString())
            val developer = URLDecoder.decode(backStackEntry.arguments?.getString("developer") ?: "", StandardCharsets.UTF_8.toString())
            val deskripsi = URLDecoder.decode(backStackEntry.arguments?.getString("deskripsi") ?: "", StandardCharsets.UTF_8.toString())

            CommunityScreen(
                nama = nama,
                imageUrl = imageUrl,
                genre = genre,
                developer = developer,
                deskripsi = deskripsi,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
