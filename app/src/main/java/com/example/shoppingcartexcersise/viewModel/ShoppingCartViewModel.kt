package com.example.shoppingcartexcersise.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.shoppingcartexcersise.model.Product
import com.example.shoppingcartexcersise.model.ProductModel
import com.example.shoppingcartexcersise.model.ShoppingCartModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class ShoppingCartViewModel: ViewModel() {


    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
    private val productModel = ProductModel()
    var products by mutableStateOf<List<Product>>(emptyList())
        private set
    val model = ShoppingCartModel()
    var coffeeCount by mutableStateOf(0)
        private set
    var milkCount by mutableStateOf(0)
        private set
    val subTotal: Double
        get() = model.calculateSubTotal(coffeeCount, milkCount)

    //get() = coffeeCount * 5.0 +
        //        milkCount * 1.5
    var selectedDelivery by mutableStateOf("Nouto")
        private set

    val deliveryPrice: Double
        get() = model.getDeliveryPrice(selectedDelivery)

    /*get() = when (selectedDelivery){
            "Nouto" -> 0.0
            "Normaali toimitus" -> 4.9
            "Pikatoimitus" -> 9.9
            else -> 0.0
        }*/

    val coffeePrice: Double
        get() = model.coffeePrice

    val milkPrice: Double
        get() = model.milkPrice
    var totalPrice by mutableStateOf(0.0)
        private set

    fun loadProducts() {

        if(isLoading) return
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
            products = productModel.getProducts()
            }catch(e: CancellationException){
                throw e
            }catch (e: Exception){
                errorMessage = "Loading products failed"
            }finally {
                isLoading = false
            }
            //productInfo = productModel.getProducts()
        }
    }
    fun changeCoffeeCount(newCount: Int){
        //coffeeCount = newCount.coerceAtLeast(0)
        coffeeCount = model.validateCount(newCount)
    }
    fun changeMilkCount(newCount: Int){
        //milkCount = newCount.coerceAtLeast(0)
        milkCount = model.validateCount(newCount)
    }
    fun changeDelivery(option: String){
        selectedDelivery = option
    }
    fun calculateTotal(){
        //totalPrice = subTotal + deliveryPrice
        totalPrice = model.calculateTotal(
            coffeeCount,
            milkCount,
            selectedDelivery
        )
    }
    fun clearCart(){
        coffeeCount = 0
        milkCount = 0
    }
}