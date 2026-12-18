package com.example.shoppingcartexcersise.ui.components

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun CalculateTotal(
    //subTotal: Double, deliveryPrice: Double, onResultChange: (Double) -> Unit
    onCalculate: () -> Unit
){
    Button(
        onClick = {
            onCalculate()
        }
    ) {
        Text("Laske loppusumma")
    }
}
