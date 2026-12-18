package com.example.shoppingcartexcersise.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun DeliverySelector( selectedText: String, onDeliveryChange: (String) -> Unit){
    var expanded by remember {mutableStateOf(false)}
    var selectedText by remember {mutableStateOf("Nouto")}
    val deliveryOptions = listOf("Nouto", "Normaali toimitus", "Pikatoimitus")
    Column(
    ) {
        Button(
            onClick = { expanded = true }
        ) {
            Text(selectedText)
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            deliveryOptions.forEach { option ->
                DropdownMenuItem(
                    text = {
                        Text(option)
                    },
                    onClick = {
                        onDeliveryChange(option)
                        expanded = false
                    }
                )
            }
        }
    }
}


