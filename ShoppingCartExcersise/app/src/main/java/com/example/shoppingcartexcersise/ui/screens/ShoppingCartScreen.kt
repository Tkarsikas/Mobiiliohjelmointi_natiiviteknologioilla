package com.example.shoppingcartexcersise.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.shoppingcartexcersise.ui.components.CalculateTotal
import com.example.shoppingcartexcersise.ui.components.CoffeeItem
import com.example.shoppingcartexcersise.ui.components.DeliverySelector
import com.example.shoppingcartexcersise.ui.components.MilkItem
import com.example.shoppingcartexcersise.ui.components.ProductCard
import com.example.shoppingcartexcersise.viewModel.ShoppingCartViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingCartScreen(
    navController: NavController,
    modifier: Modifier = Modifier,
    cartViewModel: ShoppingCartViewModel
) {
    //val totalPrice = cartViewModel.totalPrice
    //var deliveryPrice by rememberSaveable { mutableDoubleStateOf(0.0) }
    //var coffeeCount by rememberSaveable { mutableIntStateOf(0) }
    //var milkCount by rememberSaveable { mutableIntStateOf(0) }
    //val subTotal = coffeeCount * 5.0 + milkCount * 1.5
    val deliveryPrice = cartViewModel.deliveryPrice
    val coffeeCount = cartViewModel.coffeeCount
    val milkCount = cartViewModel.milkCount
    val subTotal = cartViewModel.subTotal
    val totalPrice = cartViewModel.totalPrice
    var expanded by remember {mutableStateOf(false)}
    val milkPrice = cartViewModel.milkPrice
    val coffeePrice = cartViewModel.coffeePrice
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = {
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Menu,
                            contentDescription = "Open menu"
                        )
                    }
                },
                actions = {
                    IconButton(
                        onClick = { expanded = !expanded}
                    ) {
                        Icon(
                            imageVector = Icons.Filled.MoreVert,
                            contentDescription = "Open submenu"
                        )
                    }
                    DropdownMenu(
                        expanded = expanded,
                        onDismissRequest = {expanded = false}
                    ) {
                        DropdownMenuItem(
                            text = {Text("Ostoskori")},
                            onClick = {
                                expanded = false
                                navController.navigate(
                                    //"cart/$coffeeCount/$milkCount/$totalPrice"
                                    "cart"
                                )
                            }
                        )
                        DropdownMenuItem(
                            text = {
                                Text("Info")
                            },
                            onClick = {
                                expanded = false
                                navController.navigate("info")
                            }
                        )
                    }
                },
                title = {
                    Text("Ostoksilla")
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Ostoskori",
                style = MaterialTheme.typography.headlineLarge
            )
            CoffeeItem(
                price = coffeePrice,
                coffeeCount = coffeeCount,
                onCoffeeCountChange = { newCount ->
                    cartViewModel.changeCoffeeCount(newCount)
                })
            MilkItem(
                price = milkPrice,
                milkCount = milkCount,
                onMilkCountChange = { newCount ->
                    cartViewModel.changeMilkCount(newCount)
                })
            Text("Ostoskorin välisumma %.2f €".format(subTotal))

            DeliverySelector(
                selectedText = cartViewModel.selectedDelivery,
                onDeliveryChange = { option ->
                cartViewModel.changeDelivery(option)
            }
            )
            Text("Toimitus: %.2f €".format(cartViewModel.deliveryPrice))
            Button(
                onClick = {
                    cartViewModel.clearCart()
                },

                ) {
                Text("Tyhjennä ostoskori")
            }
            CalculateTotal(
                //subTotal = subTotal,
                //deliveryPrice = deliveryPrice,
                //onResultChange = { newResult ->
                 //   totalPrice = newResult
            //}
                onCalculate = {
                    cartViewModel.calculateTotal()
                }
            )
            Text(
                text = "Loppusumma: %.2f €".format(totalPrice),
                style = MaterialTheme.typography.titleLarge
            )
            Button(
                onClick = { navController.navigate(
                    //"cart/$coffeeCount/$milkCount/$totalPrice") }
                    "cart")}
                ) {
                Text("Katso ostoskoria")
            }
            Button(
                onClick = {
                    cartViewModel.loadProducts()
                },
                enabled = !cartViewModel.isLoading
            ) {
                Text("Load products")
            }

            //Text(cartViewModel.productInfo)
            Text("Products: ${cartViewModel.products.size}")

            if(cartViewModel.errorMessage != null){
                Text(
                    text = cartViewModel.errorMessage ?: "",
                    color = MaterialTheme.colorScheme.error
                )
            }

            if(cartViewModel.isLoading ) {
                CircularProgressIndicator()
            }else if (cartViewModel.products.isEmpty()){
                Text("No results")
            }
            else {

                PullToRefreshBox(
                    isRefreshing = cartViewModel.isLoading,
                    onRefresh = {
                        cartViewModel.loadProducts()
                    },
                    modifier = Modifier.weight(1f, fill = false)
                ) {

                    /*cartViewModel.products.forEach { product ->
                Text("${product.title}: ${product.price}")
            }*/
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(cartViewModel.products) { product ->
                            ProductCard(product = product)
                            //Text("${product.title}: ${product.price}")
                        }
                    }
                }
            }
        }
    }
}
