package com.example.shoppingcartexcersise.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.shoppingcartexcersise.ui.components.CoffeeItem
import com.example.shoppingcartexcersise.viewModel.ShoppingCartViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(navController: NavController, modifier: Modifier,
               //coffeeCount: Int, milkCount: Int, totalPrice: Float
                cartViewModel: ShoppingCartViewModel
               ) {

    //val totalItems: Int = coffeeCount + milkCount
    //val coffeePrice: Double = coffeeCount * 5.0
    //val milkPrice: Double = milkCount * 1.5
    val coffeeCount = cartViewModel.coffeeCount
    val milkCount = cartViewModel.milkCount
    val totalPrice = cartViewModel.totalPrice
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.navigateUp()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                title = {
                    Text("Ostoskori")
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Ostoskori")
            Button(
                onClick = {
                    navController.navigate("home")
                }
            ) {
                Text("Return to home")
            }
            Button(
                onClick = {
                    navController.popBackStack()
                }
            ) {
                Text("Pop back stack")
            }
            Text("Coffee count: $coffeeCount ")
            CoffeeItem(
            price = cartViewModel.coffeePrice,
                coffeeCount = coffeeCount,
                onCoffeeCountChange = {newCount ->
                    cartViewModel.changeMilkCount(newCount)
                }
            )
            Text("Milk count: $milkCount ")
            Text("Total price: $totalPrice €")
        }
    }
}