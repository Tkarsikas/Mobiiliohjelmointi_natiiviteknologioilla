package com.example.shoppingcartexcersise.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class ShoppingCardViewModel: ViewModel() {
    var coffeeCount by mutableStateOf(0)
        private set
    var milkCount by mutableStateOf(0)
        private set

    var deliveryPrice by mutableStateOf(0.0)
        private set

    var totalPrice by mutableStateOf(0f)
        private set
    fun changeCoffeeCount(newCount: Int){
        coffeeCount = newCount.coerceAtLeast(0)
    }
    fun changeMilkCount(newCount: Int){
        milkCount = newCount.coerceAtLeast(0)
    }

    fun changeDeliveryPrice(newPrice: Double){
        deliveryPrice = newPrice.coerceAtLeast(0.0)
    }
    fun changeTotalPrice(newPrice: Float){
        totalPrice = newPrice.coerceAtLeast(0f)
    }
    fun clearCart(){
        coffeeCount = 0
        milkCount = 0
    }
}