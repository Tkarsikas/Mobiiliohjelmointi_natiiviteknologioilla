package com.example.shoppingcartexcersise.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.shoppingcartexcersise.ui.screens.CartScreen
import com.example.shoppingcartexcersise.ui.screens.InfoScreen
import com.example.shoppingcartexcersise.ui.screens.ShoppingCartScreen

@Composable
fun ShoppingCartApp(modifier: Modifier){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ){
        composable(route = "home"){
            ShoppingCartScreen(
                navController = navController,
                modifier = modifier
            )
        }
        composable(route = "info"){
            InfoScreen(
                navController = navController,
                modifier = modifier
            )
        }
        composable(
            route = "cart/{coffeeCount}/{milkCount}/{totalPrice}",
            arguments = listOf(
                navArgument("coffeeCount"){
                    type = NavType.IntType
                },
                navArgument("milkCount"){
                    type = NavType.IntType
                },
                navArgument("totalPrice"){
                    type = NavType.FloatType
                }
            )
        ){
                backStackEntry: NavBackStackEntry ->
            val coffeeCount: Int =
                backStackEntry.arguments?.getInt("coffeeCount") ?: 0
            val milkCount: Int =
                backStackEntry.arguments?.getInt("milkCount") ?: 0
            val totalPrice: Float =
                backStackEntry.arguments?.getFloat("totalPrice") ?: 0f
            CartScreen(
                navController = navController,
                modifier = modifier,
                coffeeCount = coffeeCount,
                milkCount = milkCount,
                totalPrice = totalPrice
            )
        }
    }
}
