package com.example.shoppingcartexcersise.model

import kotlinx.coroutines.delay

class ProductModel {

    suspend fun getProducts(): List<Product> {
           return RetroFitClient.api.getProducts()
        //delay(3000)
        //return listOf(
            //Product(1, "Coffee", 3.50),
            //Product(2, "Milk", 1.80)
        //)
    }
}